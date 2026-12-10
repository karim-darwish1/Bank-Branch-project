// Team members: (1) mariam mohamed - 2505092 (2) karim darwish - 2405351 (3) abdulrahman ali - 2505051 (4) nour el din - 2505314 (5) omar mohamed - 2505325 (6) fares mohamed - 2405313 (7) yasen ahmed - 2505294
/** Fixed-size array of transactions, kept in increasing transaction-number order. */
public class TransactionLog {
    private final Transaction[] items = new Transaction[Config.LOG_CAPACITY];
    private int size;
    private int nextTransactionNo = Config.FIRST_TRANSACTION_NO;
    private int lastComparisons;
    public boolean isFull() { return size == items.length; }

    public Transaction add(int accountNo, int type, int amount) {
        if (isFull()) return null;
        Transaction transaction = new Transaction(nextTransactionNo++, accountNo, type, amount);
        items[size++] = transaction;
        return transaction;
    }
    public boolean markReversed(int transactionNo) {
        Transaction transaction = searchByTransactionNo(transactionNo);
        if (transaction == null) return false;
        transaction.setStatus(Transaction.REVERSED);
        return true;
    }
    public Transaction[] searchByAccount(int accountNo) {
        int matches = 0;
        for (int i = 0; i < size; i++) if (items[i].getAccountNo() == accountNo) matches++;
        Transaction[] results = new Transaction[matches];
        int index = 0;
        for (int i = 0; i < size; i++)
            if (items[i].getAccountNo() == accountNo) results[index++] = items[i];
        return results;
    }
    public Transaction searchByTransactionNo(int transactionNo) {
        lastComparisons = 0;
        int low = 0, high = size - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            lastComparisons++;
            int value = items[mid].getTransactionNo();
            if (value == transactionNo) return items[mid];
            if (value < transactionNo) low = mid + 1;
            else high = mid - 1;
        }
        return null;
    }
    public int getLastComparisons() { return lastComparisons; }
    public int getReversedCount() {
        int count = 0;
        for (int i = 0; i < size; i++)
            if (Transaction.REVERSED.equals(items[i].getStatus())) count++;
        return count;
    }
    public int count() { return size; }
    public Transaction[] toArray() {
        Transaction[] result = new Transaction[size];
        for (int i = 0; i < size; i++) result[i] = items[i];
        return result;
    }
    public void display() {
        if (size == 0) { System.out.println("No transactions."); return; }
        for (int i = 0; i < size; i++) System.out.println(items[i]);
    }
}
