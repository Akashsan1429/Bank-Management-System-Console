public class Account {
    private int id;
    private  int AccountNumber;
    private  String Name;
    private  double Balance;

    public Account(int id, String name, int AccountNumber) {
        this.id = id;
        this.Name = name;
        this.AccountNumber = AccountNumber;
        this.Balance = 0;
    }

    public int getId() {
        return id;
    }

    public double getBalance() {
        return Balance;
    }

    public String getName() {
        return Name;
    }

    public int getAccountNumber() {
        return AccountNumber;
    }

    public void setBalance(double balance) {
        Balance = balance;
    }
}
