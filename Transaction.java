// Team members: (1) Name - ID  (2) Name - ID  (3) Name - ID  (4) Name - ID  (5) Name - ID  (6) Name - ID  (7) Name - ID

public class Transaction {
    public static final String COMPLETED = "Completed";
    public static final String REVERSED = "Reversed";

    private int transactionNo;
    private int accountNo;
    private int type;   // Request.DEPOSIT or Request.WITHDRAW
    private int amount;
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

    @Override
    public String toString() {
        return "#" + transactionNo + " | Account " + accountNo + " | "
                + typeName() + " " + amount + " | " + status;
    }
}
