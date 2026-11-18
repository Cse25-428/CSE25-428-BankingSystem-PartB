import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class AccountView {
    private Stage stage;
    private ListView<String> accountListView;
    private ListView<String> historyListView;
    private TextField amountField;
    private Button depositButton;
    private Button withdrawButton;
    private Button interestButton;
    private Label messageLabel;

    public AccountView(Stage stage) {
        this.stage = stage;

        accountListView = new ListView<>();
        accountListView.setPrefHeight(110);

        historyListView = new ListView<>();
        historyListView.setPrefHeight(110);

        amountField = new TextField();
        amountField.setPromptText("Enter amount (e.g. 100.0)");

        depositButton = new Button("Deposit");
        withdrawButton = new Button("Withdraw");
        interestButton = new Button("Apply Monthly Interest");

        messageLabel = new Label();
        messageLabel.setStyle("-fx-text-fill: blue;");
    }

    public Scene createScene() {
        VBox root = new VBox(10);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(15));

        Label titleLabel = new Label("Account Dashboard");
        titleLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        Label accountsLabel = new Label("Your Accounts (Select an account):");
        Label historyLabel = new Label("Transaction History:");

        HBox buttonBox = new HBox(10, depositButton, withdrawButton, interestButton);
        buttonBox.setAlignment(Pos.CENTER);

        root.getChildren().addAll(
            titleLabel,
            accountsLabel,
            accountListView,
            amountField,
            buttonBox,
            messageLabel,
            historyLabel,
            historyListView
        );

        return new Scene(root, 500, 500);
    }

    public ListView<String> getAccountListView() { return accountListView; }
    public ListView<String> getHistoryListView() { return historyListView; }
    public String getAmountInput() { return amountField.getText(); }
    public Button getDepositButton() { return depositButton; }
    public Button getWithdrawButton() { return withdrawButton; }
    public Button getInterestButton() { return interestButton; }
    public void setMessage(String message) { messageLabel.setText(message); }
}