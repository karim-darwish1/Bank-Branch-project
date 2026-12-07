// Team members: (1) Name - ID  (2) Name - ID  (3) Name - ID  (4) Name - ID  (5) Name - ID  (6) Name - ID  (7) Name - ID

/** Member 4: array transaction log + searching algorithms. */
public class TransactionLog {
    private Transaction[] items = new Transaction[Config.LOG_CAPACITY];
    private int size = 0;
    private int nextTransactionNo = Config.FIRST_TRANSACTION_NO;
    private int lastComparisons = 0; // filled by searchByTransactionNo

    public boolean isFull() { return size == Config.LOG_CAPACITY; }

    /**
     * Creates a transaction with the next number, appends it at the end
     * (array stays sorted by number) and returns it. Call only on success.
     * Returns null if the log is full.
     */
    public Transaction add(int accountNo, int type, int amount) {
        // TODO
        return null;
    }

    /** Sets status to Reversed. The transaction stays in the log. */
    public boolean markReversed(int transactionNo) {
        // TODO
        return false;
    }

    /** Linear search. Returns all transactions of the account (may be empty). */
    public Transaction[] searchByAccount(int accountNo) {
        // TODO
        return new Transaction[0];
    }

    /** Binary search. Returns null if not found. Sets lastComparisons. */
    public Transaction searchByTransactionNo(int transactionNo) {
        // TODO: low / high / mid, count every comparison
        return null;
    }

    public int getLastComparisons() { return lastComparisons; }

    public int getReversedCount() {
        // TODO
        return 0;
    }

    public int count() { return size; }

    public void display() {
        // TODO
    }
}
