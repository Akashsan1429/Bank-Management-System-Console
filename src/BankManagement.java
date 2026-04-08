import java.util.ArrayList;
import java.util.List;

public class BankManagement {
    private List<Account> accounts = new ArrayList<>();
    private List<Transactions> transactions = new ArrayList<>();

    public BankManagement() {

    }
    public void createAccount(int accountNumber, String Name) {
        for (Account a : accounts) {
            if (a.getAccountNumber() == accountNumber) {
                System.out.println(a.getAccountNumber() + " already exists");
                return;
            }
        }
        Account a = new Account(
                accounts.size() + 1,
                Name,
                accountNumber
        );
        accounts.add(a);
        System.out.println(a.getAccountNumber() + " has been created");
    }

    public void deposit(int accountNumber, double amount) {
        if (amount <= 0) {
            System.out.println("Amount must be greater than 0.");
            return;
        }
        boolean isAccounted = false;
        for (Account a : accounts) {
            if (a.getAccountNumber() == accountNumber) {
                a.setBalance(a.getBalance() + amount);
                Transactions t = new Transactions(
                        transactions.size() + 1,
                        List.of(a),
                        amount,
                        "Deposit"
                );
                System.out.println(amount + " has been deposited");
                transactions.add(t);
                isAccounted = true;
                return;
            }
        }
        if (!isAccounted) {
            System.out.println("Account does not exist.");
        }
    }

    public void withdraw(int accountNumber, double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount.");
        }
        boolean isAccounted = false;
        for (Account a : accounts) {
            if (a.getAccountNumber() == accountNumber) {
                double balance =  a.getBalance();
                if (balance < amount) {
                    System.out.println("Insufficient funds.");
                    return;
                }
                Transactions t = new Transactions(
                        transactions.size() + 1,
                        List.of(a),
                        amount,
                        "Withdraw"
                );
                System.out.println(amount + " has been withdrawn");
                transactions.add(t);
                a.setBalance(a.getBalance() - amount);
                isAccounted = true;

            }
        }
        if (!isAccounted) {
            System.out.println("Account does not exist.");
        }
    }

    public void checkBalance(int accountNumber) {
        for (Account a : accounts) {
            if (a.getAccountNumber() == accountNumber) {
                double balance = a.getBalance();
                System.out.println("Current balance is " + balance);
            }
        }
    }

    public void viewTransactions(int  accountNumber) {
        for (Transactions t : transactions) {
            if (t.getAccountNumber() == accountNumber) {
                System.out.println(t.getAccountNumber() + "\t\t" + t.getAmount() + "\t\t" + t.getType());
            }
        }
    }
}
