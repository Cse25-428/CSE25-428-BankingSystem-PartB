import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {
        Database.initializeDatabase();

        LoginView loginView = new LoginView(stage);
        Customer dummyCustomer = new Customer(1, "Test", "User", "test@email.com");

        // Add all three account types from your Class Diagram
        dummyCustomer.addAccount(new SavingsAccount("SAV1001", 2500.00));
        dummyCustomer.addAccount(new InvestmentAccount("INV2001", 1000.00));
        dummyCustomer.addAccount(new ChequeAccount("CHQ3001", 3200.00, "Botswana Accountancy College", "Gaborone"));

        new LoginController(loginView, dummyCustomer, stage);

        stage.setScene(loginView.createScene());
        stage.setTitle("Banking System - Login");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}