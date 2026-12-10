// Team members: (1) Name - ID  (2) Name - ID  (3) Name - ID  (4) Name - ID  (5) Name - ID  (6) Name - ID  (7) Name - ID
public class Request {
    public static final int DEPOSIT = 1;
    public static final int WITHDRAW = 2;
    private final int accountNo;
    private final int type;
    private final int amount;

    public Request(int accountNo, int type, int amount) {
        this.accountNo = accountNo;
        this.type = type;
        this.amount = amount;
    }
    public int getAccountNo() { return accountNo; }
    public int getType() { return type; }
    public int getAmount() { return amount; }
    public String typeName() { return type == DEPOSIT ? "Deposit" : "Withdraw"; }
}
