// Team members: (1) Name - ID  (2) Name - ID  (3) Name - ID  (4) Name - ID  (5) Name - ID  (6) Name - ID  (7) Name - ID

/** Member 3: array based stack for the undo history. */
public class UndoStack {
    private Transaction[] items = new Transaction[Config.UNDO_CAPACITY];
    private int top = -1;

    public boolean isFull() { return top == Config.UNDO_CAPACITY - 1; }
    public boolean isEmpty() { return top == -1; }

    /** Returns false if the stack is full. */
    public boolean push(Transaction t) {
        // TODO
        return false;
    }

    /** Removes and returns the most recent transaction, or null if empty. */
    public Transaction pop() {
        // TODO
        return null;
    }

    /** Returns the most recent transaction without removing it, or null. */
    public Transaction peek() {
        // TODO
        return null;
    }

    /** True if any transaction in the stack belongs to this account. */
    public boolean contains(int accountNo) {
        // TODO
        return false;
    }

    public int count() { return top + 1; }

    public void display() {
        // TODO: print from newest to oldest
    }
}
