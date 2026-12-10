// Team members: (1) mariam mohamed - 2505092 (2) karim darwish - 2405351 (3) abdulrahman ali - 2505051 (4) nour el din - 2505314 (5) omar mohamed - 2505325 (6) fares mohamed - 2405313 (7) yasen ahmed - 2505294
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
