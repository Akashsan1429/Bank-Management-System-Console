public class Main {
    public static void main(String[] args) {
        BankManagement bankManagement = new BankManagement();
        bankManagement.createAccount(1232325, "Akash M");
        bankManagement.deposit(1232325, 1562);
        bankManagement.withdraw(1232325, 152);
        bankManagement.viewTransactions(1232325);
        bankManagement.checkBalance(1232325);
    }
}