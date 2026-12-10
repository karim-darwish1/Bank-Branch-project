// Team members: (1) mariam mohamed - 2505092 (2) karim darwish - 2405351 (3) abdulrahman ali - 2505051 (4) nour el din - 2505314 (5) omar mohamed - 2505325 (6) fares mohamed - 2405313 (7) yasen ahmed - 2505294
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
