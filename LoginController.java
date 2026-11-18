import javafx.stage.Stage;

public class LoginController {
    private LoginView view;
    private Customer customerModel;
    private Stage stage;

    public LoginController(LoginView view, Customer customerModel, Stage stage) {
        this.view = view;
        this.customerModel = customerModel;
        this.stage = stage;

        // Attach event handler to the login button safely
        if (this.view.getLoginButton() != null) {
            this.view.getLoginButton().setOnAction(e -> handleLogin());
        }
    }

    private void handleLogin() {
        String username = view.getEmailInput();
        String password = view.getPasswordInput();

        System.out.println("Login button clicked for user: " + username);

        if (username == null || username.trim().isEmpty() || password == null || password.trim().isEmpty()) {
            view.showErrorMessage("Please fill in all fields.");
            return;
        }

        // Validate credentials against the SQLite database
        boolean isAuthenticated = Database.loginUser(username.trim(), password.trim());
        System.out.println("Database authentication result: " + isAuthenticated);

        if (isAuthenticated) {
            view.showErrorMessage(""); // Clear error message
            
            // Transition to the Account Dashboard View
            AccountView accountView = new AccountView(stage);
            new AccountController(accountView, customerModel);
            stage.setScene(accountView.createScene());
            stage.setTitle("Banking System - Dashboard");
        } else {
            view.showErrorMessage("Invalid username or password.");
        }
    }
}