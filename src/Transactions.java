import java.util.List;

public class Transactions {
    private int id;
    private List<Account> accounts;
    private double amount;
    private String type;
    public Transactions(int id, List<Account> accounts, double amount, String type) {
        this.id = id;
        this.accounts = accounts;
        this.amount = amount;
        this.type = type;
    }
    public int getId() {
        return id;
    }

    public List<Account> getAccounts() {
        return accounts;
    }

    public double getAmount() {
        return amount;
    }

    public String getType() {
        return type;
    }
    public double getAccountNumber() {
        return accounts.get(0).getAccountNumber();
    }
}
