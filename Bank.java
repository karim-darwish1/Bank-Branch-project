// Team members: (1) Name - ID  (2) Name - ID  (3) Name - ID  (4) Name - ID  (5) Name - ID  (6) Name - ID  (7) Name - ID

/**
 * Member 5: business logic that connects all modules.
 * IMPORTANT: methods RETURN messages (String) and never print or read input,
 * so both Main (console, member 6) and BankGUI (member 7) can use them.
 */
public class Bank {
    public AccountList accounts = new AccountList();
    public TellerQueue line = new TellerQueue();
    public UndoStack undoStack = new UndoStack();
    public TransactionLog log = new TransactionLog();

    /** Admin: open account. Returns a message containing the new account number. */
    public String openAccount(String name) {
        // TODO: validate name not empty, call accounts.openAccount
        return "";
    }

    /** Admin: close account. Returns success or the rejection reason. */
    public String closeAccount(int accountNo) {
        // TODO: accounts.closeAccount(accountNo, line, undoStack)
        return "";
    }

    /** Customer: join the line. Checks: account exists, line not full, amount > 0. */
    public String joinLine(int accountNo, int type, int amount) {
        // TODO: return "Line is full" / "Account not found" / success + position
        return "";
    }

    /** Customer: balance of an account, or error message. */
    public String checkBalance(int accountNo) {
        // TODO
        return "";
    }

    /**
     * Admin: serve next customer. Suggested order:
     * 1) line empty            -> "No customers waiting"
     * 2) undo stack full       -> "Undo history is full" (keep customer: use peek)
     * 3) withdraw > balance    -> "Insufficient balance" (no transaction number)
     * 4) update balance, log.add(...), undoStack.push(...), return receipt text
     * Also handle: account closed while waiting (cannot happen if close rules are right).
     */
    public String serveNext() {
        // TODO
        return "";
    }

    /** Admin: undo last transaction (pop, reverse balance, log.markReversed). */
    public String undo() {
        // TODO
        return "";
    }

    /** Admin: dashboard text (accounts + total money, queue + front, undo + top, log + reversed). */
    public String dashboard() {
        // TODO
        return "";
    }
}
