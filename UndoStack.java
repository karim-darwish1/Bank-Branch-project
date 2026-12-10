// Team members: (1) mariam mohamed - 2505092 (2) karim darwish - 2405351 (3) abdulrahman ali - 2505051 (4) nour el din - 2505314 (5) omar mohamed - 2505325 (6) fares mohamed - 2405313 (7) yasen ahmed - 2505294
/** Array-based LIFO history of transactions that may be undone. */
public class UndoStack {
    private final Transaction[] items = new Transaction[Config.UNDO_CAPACITY];
    private int top = -1;
    public boolean isFull() { return top == items.length - 1; }
    public boolean isEmpty() { return top == -1; }
    public boolean push(Transaction transaction) {
        if (transaction == null || isFull()) return false;
        items[++top] = transaction;
        return true;
    }
    public Transaction pop() {
        if (isEmpty()) return null;
        Transaction result = items[top];
        items[top--] = null;
        return result;
    }
    public Transaction peek() { return isEmpty() ? null : items[top]; }
    public boolean contains(int accountNo) {
        for (int i = 0; i <= top; i++)
            if (items[i].getAccountNo() == accountNo) return true;
        return false;
    }
    public int count() { return top + 1; }
    public void display() {
        if (isEmpty()) { System.out.println("Undo history is empty."); return; }
        for (int i = top; i >= 0; i--) System.out.println(items[i]);
    }
}
