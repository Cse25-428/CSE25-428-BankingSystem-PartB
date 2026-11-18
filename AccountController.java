import javafx.scene.control.ListView;

public class AccountController {
    private AccountView view;
    private Customer customer;

    public AccountController(AccountView view, Customer customer) {
        this.view = view;
        this.customer = customer;

        populateAccountList();

        // Update transaction history whenever an account is clicked
        this.view.getAccountListView().getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                populateTransactionHistory(getSelectedAccount(newVal));
            }
        });

        this.view.getDepositButton().setOnAction(e -> handleDeposit());
        this.view.getWithdrawButton().setOnAction(e -> handleWithdraw());
        this.view.getInterestButton().setOnAction(e -> handleInterest());
    }

    private void populateAccountList() {
        ListView<String> listView = view.getAccountListView();
        int selectedIndex = listView.getSelectionModel().getSelectedIndex();
        listView.getItems().clear();

        for (Account acc : customer.getAccounts()) {
            String accType = acc.getClass().getSimpleName();
            String info = accType + " | Acc No: " + acc.getAccountNumber() + " | Balance: BWP " + String.format("%.2f", acc.getBalance());
            listView.getItems().add(info);
        }

        if (selectedIndex >= 0 && selectedIndex < listView.getItems().size()) {
            listView.getSelectionModel().select(selectedIndex);
        }
    }

    private void populateTransactionHistory(Account account) {
        ListView<String> historyList = view.getHistoryListView();
        historyList.getItems().clear();
        if (account != null) {
            for (Transaction t : account.getTransactionHistory()) {
                historyList.getItems().add(t.toString());
            }
        }
    }

    private void handleDeposit() {
        String selectedItem = view.getAccountListView().getSelectionModel().getSelectedItem();
        if (selectedItem == null) {
            view.setMessage("Please select an account from the list.");
            return;
        }

        try {
            double amount = Double.parseDouble(view.getAmountInput());
            Account account = getSelectedAccount(selectedItem);

            if (account != null) {
                account.deposit(amount);
                view.setMessage("Deposit successful! New balance: BWP " + String.format("%.2f", account.getBalance()));
                populateAccountList();
                populateTransactionHistory(account);
            }
        } catch (NumberFormatException e) {
            view.setMessage("Please enter a valid numeric amount.");
        } catch (IllegalArgumentException e) {
            view.setMessage(e.getMessage());
        }
    }

    private void handleWithdraw() {
        String selectedItem = view.getAccountListView().getSelectionModel().getSelectedItem();
        if (selectedItem == null) {
            view.setMessage("Please select an account from the list.");
            return;
        }

        try {
            double amount = Double.parseDouble(view.getAmountInput());
            Account account = getSelectedAccount(selectedItem);

            if (account != null) {
                if (account instanceof Withdrawable) {
                    ((Withdrawable) account).withdraw(amount);
                    view.setMessage("Withdrawal successful! New balance: BWP " + String.format("%.2f", account.getBalance()));
                    populateAccountList();
                    populateTransactionHistory(account);
                } else {
                    view.setMessage("Withdrawals are not allowed on Savings Accounts.");
                }
            }
        } catch (NumberFormatException e) {
            view.setMessage("Please enter a valid numeric amount.");
        } catch (IllegalArgumentException e) {
            view.setMessage(e.getMessage());
        }
    }

    private void handleInterest() {
        String selectedItem = view.getAccountListView().getSelectionModel().getSelectedItem();
        if (selectedItem == null) {
            view.setMessage("Please select an account from the list.");
            return;
        }

        Account account = getSelectedAccount(selectedItem);
        if (account != null) {
            if (account instanceof InterestBearing) {
                double interest = ((InterestBearing) account).calculateMonthlyInterest();
                account.deposit(interest, "Monthly Interest");
                view.setMessage("Applied interest of BWP " + String.format("%.2f", interest));
                populateAccountList();
                populateTransactionHistory(account);
            } else {
                view.setMessage("This account type does not earn interest.");
            }
        }
    }

    private Account getSelectedAccount(String selectedItemString) {
        for (Account acc : customer.getAccounts()) {
            if (selectedItemString.contains(acc.getAccountNumber())) {
                return acc;
            }
        }
        return null;
    }
}