 OOAD Banking System

Student: Andy Kwame Bimpong
Student ID: CSE25-428

 How to run
1. Open in GitHub Codespaces or any IDE with JavaFX + SQLite JDBC on the classpath.
2. Run `Main.java`.
3. Login with:
   - Username: `testuser`
   - Password: `password123`

 Implemented
- OOP core model:** abstraction (`Account`), inheritance (`SavingsAccount`, `InvestmentAccount`, `ChequeAccount`), interfaces (`InterestBearing`, `Withdrawable`), polymorphism, method overloading (`deposit(double)` / `deposit(double, String)`), encapsulation.
- Business rules: Savings has no withdrawals; Investment requires BWP 500 opening deposit and earns 5% monthly; Cheque stores employer info and earns no interest; Savings earns 0.05% monthly.
- JavaFX GUI: `LoginView`, `AccountView` (boundary classes only, no business logic).
- Controllers: `LoginController`, `AccountController` mediate between views and model.
- Database (SQLite): user authentication (login/register), plus tables for customers, accounts and transactions with seeded sample records.

 Partially implemented / known gaps
- Full DAO layer (`CustomerDAO`, `AccountDAO`, `TransactionDAO`) is not yet wired into the controllers — accounts are still loaded from in-memory seed data in `Main`.
- Registration and "Open Account" screens are not built yet.

Sample data
`Database.initializeDatabase()` seeds 3 customers, 7 accounts and 6 transactions, plus the default login user.

 Demo flow
Login → select account → deposit → withdraw (Savings blocked by design) → apply monthly interest → view transaction history.
