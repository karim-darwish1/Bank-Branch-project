// Team members: (1) Name - ID  (2) Name - ID  (3) Name - ID  (4) Name - ID  (5) Name - ID  (6) Name - ID  (7) Name - ID

public class Account {
    private int accountNo;
    private String holderName;
    private int balance;

    public Account(int accountNo, String holderName) {
        this.accountNo = accountNo;
        this.holderName = holderName;
        this.balance = 0;
    }

    public int getAccountNo() { return accountNo; }
    public String getHolderName() { return holderName; }
    public int getBalance() { return balance; }
    public void setBalance(int balance) { this.balance = balance; }
}
