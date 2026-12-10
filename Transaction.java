// Team members: (1) mariam mohamed - 2505092 (2) karim darwish - 2405351 (3) abdulrahman ali - 2505051 (4) nour el din - 2505314 (5) omar mohamed - 2505325 (6) fares mohamed - 2405313 (7) yasen ahmed - 2505294
public class Transaction {
    public static final String COMPLETED = "Completed";
    public static final String REVERSED = "Reversed";
    private final int transactionNo;
    private final int accountNo;
    private final int type;
    private final int amount;
    private String status = COMPLETED;

    public Transaction(int transactionNo, int accountNo, int type, int amount) {
        this.transactionNo = transactionNo;
        this.accountNo = accountNo;
        this.type = type;
        this.amount = amount;
    }
    public int getTransactionNo() { return transactionNo; }
    public int getAccountNo() { return accountNo; }
    public int getType() { return type; }
    public int getAmount() { return amount; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String typeName() { return type == Request.DEPOSIT ? "Deposit" : "Withdraw"; }
    @Override public String toString() {
        return "#" + transactionNo + " | Account " + accountNo + " | " + typeName()
                + " " + amount + " | " + status;
    }
}
