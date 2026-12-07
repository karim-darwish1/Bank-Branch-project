// Team members: (1) Name - ID  (2) Name - ID  (3) Name - ID  (4) Name - ID  (5) Name - ID  (6) Name - ID  (7) Name - ID

/** Member 1: singly linked list of accounts (built from scratch). */
public class AccountList {
    private AccountNode head;
    private int size;
    private int nextAccountNo = Config.FIRST_ACCOUNT_NO; // never reused

    /** Creates an account with balance 0 and returns its new number. */
    public int openAccount(String name) {
        // TODO: create Account, add to the list, nextAccountNo++
        return -1;
    }

    /** Linear search. Returns null if not found. */
    public Account find(int accountNo) {
        // TODO
        return null;
    }

    /**
     * Checks in order: found? balance 0? waiting in queue? in undo stack?
     * Returns "SUCCESS" if closed, otherwise the reason message:
     * "Account not found", "Balance is not zero",
     * "Customer is waiting in the line",
     * "Account has a transaction that can be undone".
     */
    public String closeAccount(int accountNo, TellerQueue queue, UndoStack stack) {
        // TODO
        return "";
    }

    public int getTotalMoney() {
        // TODO
        return 0;
    }

    public int count() {
        // TODO
        return 0;
    }

    public void display() {
        // TODO: print number, holder name, balance of every account
    }
}
