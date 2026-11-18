import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LoginView {
    private Stage stage;
    private TextField emailField;
    private PasswordField passwordField;
    private Button loginButton;
    private Label errorLabel;

    public LoginView(Stage stage) {
        this.stage = stage;
        
        // Initialize UI components right away in the constructor so they are never null
        emailField = new TextField();
        emailField.setPromptText("Enter Username (e.g. testuser)");

        passwordField = new PasswordField();
        passwordField.setPromptText("Enter Password (e.g. password123)");

        loginButton = new Button("Login");

        errorLabel = new Label();
        errorLabel.setStyle("-fx-text-fill: red;");
    }

    public Scene createScene() {
        VBox root = new VBox(12);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(20));

        Label titleLabel = new Label("Banking System Login");
        titleLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        root.getChildren().addAll(titleLabel, emailField, passwordField, loginButton, errorLabel);

        return new Scene(root, 350, 250);
    }

    public String getEmailInput() {
        return emailField.getText();
    }

    public String getPasswordInput() {
        return passwordField.getText();
    }

    public Button getLoginButton() {
        return loginButton;
    }

    public void showErrorMessage(String message) {
        errorLabel.setText(message);
    }
}