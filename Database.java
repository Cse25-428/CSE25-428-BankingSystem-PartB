import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Database {
    private static final String URL = "jdbc:sqlite:project.db";

    // Get a connection to the database
    public static Connection connect() {
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(URL);
        } catch (SQLException e) {
            System.out.println("Database connection error: " + e.getMessage());
        }
        return conn;
    }

    // Initialize your tables and seed a default test user
    public static void initializeDatabase() {
        String createUsersTable = "CREATE TABLE IF NOT EXISTS users (" +
                                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                                "username TEXT NOT NULL UNIQUE, " +
                                "password TEXT NOT NULL);";

        try (Connection conn = connect();
             Statement stmt = conn.createStatement()) {
            stmt.execute(createUsersTable);
            System.out.println("Database and tables initialized successfully.");
            
            // Automatically insert a default test user if they don't exist yet
            insertDefaultUser(conn);

            // Create the core banking tables and seed sample data
            createCoreTables(conn);
            insertSampleData(conn);
            
        } catch (SQLException e) {
            System.out.println("Table creation error: " + e.getMessage());
        }
    }

    // Helper method to insert the default user safely
    private static void insertDefaultUser(Connection conn) {
        String sql = "INSERT OR IGNORE INTO users(username, password) VALUES(?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, "testuser");
            pstmt.setString(2, "password123");
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Default user insertion error: " + e.getMessage());
        }
    }

    // Create customers, accounts and transactions tables
    private static void createCoreTables(Connection conn) {
        try (Statement stmt = conn.createStatement()) {
            stmt.execute("CREATE TABLE IF NOT EXISTS customers (" +
                    "customer_id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "name TEXT NOT NULL, " +
                    "email TEXT NOT NULL UNIQUE, " +
                    "password TEXT NOT NULL);");
            stmt.execute("CREATE TABLE IF NOT EXISTS accounts (" +
                    "account_number TEXT PRIMARY KEY, " +
                    "account_type TEXT NOT NULL, " +
                    "balance REAL NOT NULL, " +
                    "customer_id INTEGER);");
            stmt.execute("CREATE TABLE IF NOT EXISTS transactions (" +
                    "transaction_id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "account_number TEXT NOT NULL, " +
                    "transaction_type TEXT NOT NULL, " +
                    "amount REAL NOT NULL, " +
                    "date TEXT NOT NULL);");
        } catch (SQLException e) {
            System.out.println("Core table creation error: " + e.getMessage());
        }
    }

    // Seed sample records for demonstration
    private static void insertSampleData(Connection conn) {
        try (Statement stmt = conn.createStatement()) {
            stmt.execute("INSERT OR IGNORE INTO customers(name,email,password) VALUES('Test User','testuser','password123')");
            stmt.execute("INSERT OR IGNORE INTO customers(name,email,password) VALUES('Alice Smith','alice@example.com','pass123')");
            stmt.execute("INSERT OR IGNORE INTO customers(name,email,password) VALUES('Bob Jones','bob@example.com','pass456')");

            stmt.execute("INSERT OR IGNORE INTO accounts VALUES('SAV1001','Savings',2500.00,1)");
            stmt.execute("INSERT OR IGNORE INTO accounts VALUES('INV2001','Investment',1000.00,1)");
            stmt.execute("INSERT OR IGNORE INTO accounts VALUES('CHQ3001','Cheque',3200.00,1)");
            stmt.execute("INSERT OR IGNORE INTO accounts VALUES('SAV1002','Savings',4500.00,2)");
            stmt.execute("INSERT OR IGNORE INTO accounts VALUES('INV2002','Investment',2000.00,2)");
            stmt.execute("INSERT OR IGNORE INTO accounts VALUES('CHQ3002','Cheque',5000.00,3)");
            stmt.execute("INSERT OR IGNORE INTO accounts VALUES('SAV1003','Savings',1500.00,3)");

            stmt.execute("INSERT OR IGNORE INTO transactions(account_number,transaction_type,amount,date) VALUES('SAV1001','Opening Deposit',2500.00,'2026-01-15')");
            stmt.execute("INSERT OR IGNORE INTO transactions(account_number,transaction_type,amount,date) VALUES('INV2001','Opening Deposit',1000.00,'2026-01-15')");
            stmt.execute("INSERT OR IGNORE INTO transactions(account_number,transaction_type,amount,date) VALUES('CHQ3001','Opening Deposit',3200.00,'2026-01-15')");
            stmt.execute("INSERT OR IGNORE INTO transactions(account_number,transaction_type,amount,date) VALUES('SAV1001','Deposit',500.00,'2026-02-01')");
            stmt.execute("INSERT OR IGNORE INTO transactions(account_number,transaction_type,amount,date) VALUES('CHQ3001','Withdrawal',200.00,'2026-02-05')");
            stmt.execute("INSERT OR IGNORE INTO transactions(account_number,transaction_type,amount,date) VALUES('INV2001','Monthly Interest',50.00,'2026-02-28')");
        } catch (SQLException e) {
            System.out.println("Sample data insertion error: " + e.getMessage());
        }
    }

    // Register a new user
    public static boolean registerUser(String username, String password) {
        String sql = "INSERT INTO users(username, password) VALUES(?, ?)";

        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Registration error: " + e.getMessage());
            return false;
        }
    }

    // Verify login credentials
    public static boolean loginUser(String username, String password) {
        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";

        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            
            ResultSet rs = pstmt.executeQuery();
            return rs.next(); // returns true if a matching user is found
        } catch (SQLException e) {
            System.out.println("Login error: " + e.getMessage());
            return false;
        }
    }
}
