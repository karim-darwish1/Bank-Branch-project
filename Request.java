public class Request {

    public int accountNo;
    public String type;
    public double amount;

    public Request(int accountNo, String type, double amount) {
        this.accountNo = accountNo;
        this.type = type;
        this.amount = amount;
    }
}