// Team members: (1) Name - ID  (2) Name - ID  (3) Name - ID  (4) Name - ID  (5) Name - ID  (6) Name - ID  (7) Name - ID
public class Account {
    private final int accountNo;
    private final String holderName;
    private int balance;

    public Account(int accountNo, String holderName) {
        this.accountNo = accountNo;
        this.holderName = holderName;
        this.balance = 0;
    }

    public int getAccountNo() { return accountNo; }
    public String getHolderName() { return holderName; }
    public int getBalance() { return balance; }
    public void setBalance(int balance) {
        if (balance < 0) throw new IllegalArgumentException("Balance cannot be negative");
        this.balance = balance;
    }
}
