// Team members: (1) Name - ID  (2) Name - ID  (3) Name - ID  (4) Name - ID  (5) Name - ID  (6) Name - ID  (7) Name - ID

/** Member 3: array based stack for the undo history. */
public class UndoStack {
    private Transaction[] items = new Transaction[Config.UNDO_CAPACITY];
    private int top = -1;

    public boolean isFull() { return top == Config.UNDO_CAPACITY - 1; }
    public boolean isEmpty() { return top == -1; }

    /** Returns false if the stack is full. */
    public boolean push(Transaction t) {
        if (t == null || isFull()) return false;
        items[++top] = t;
        return true;
    }

    /** Removes and returns the most recent transaction, or null if empty. */
    public Transaction pop() {
        if (isEmpty()) return null;
        Transaction t = items[top];
        items[top--] = null; // clear the slot
        return t;
    }

    /** Returns the most recent transaction without removing it, or null. */
    public Transaction peek() {
        if (isEmpty()) return null;
        return items[top];
    }

    /** True if any transaction in the stack belongs to this account. */
    public boolean contains(int accountNo) {
        for (int i = 0; i <= top; i++) {
            if (items[i].getAccountNo() == accountNo) return true;
        }
        return false;
    }

    public int count() { return top + 1; }

    public void display() {
        if (isEmpty()) {
            System.out.println("Undo history is empty.");
            return;
        }
        System.out.println("Undo history (newest -> oldest):");
        for (int i = top; i >= 0; i--) {
            System.out.println("  " + items[i]);
        }
    }
}
