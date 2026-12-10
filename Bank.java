// Team members: (1) mariam mohamed - 2505092 (2) karim darwish - 2405351 (3) abdulrahman ali - 2505051 (4) nour el din - 2505314 (5) omar mohamed - 2505325 (6) fares mohamed - 2405313 (7) yasen ahmed - 2505294
/** Business logic shared by the console program and the optional GUI. */
public class Bank {
    public final AccountList accounts = new AccountList();
    public final TellerQueue line = new TellerQueue();
    public final UndoStack undoStack = new UndoStack();
    public final TransactionLog log = new TransactionLog();

    public String openAccount(String name) {
        if (name == null || name.trim().isEmpty()) return "Name cannot be empty";
        String trimmedName = name.trim();
        if (!trimmedName.matches("\\p{L}[\\p{L}\\p{M} .'-]*")) return "Invalid name";
        int accountNo = accounts.openAccount(trimmedName);
        return "Account opened successfully. Account number: " + accountNo;
    }
    public String closeAccount(int accountNo) {
        String result = accounts.closeAccount(accountNo, line, undoStack);
        return "SUCCESS".equals(result) ? "Account " + accountNo + " closed successfully" : result;
    }
    public String joinLine(int accountNo, int type, int amount) {
        if (accounts.find(accountNo) == null) return "Account not found";
        if (amount <= 0) return "Amount must be a positive whole number";
        if (type != Request.DEPOSIT && type != Request.WITHDRAW) return "Invalid request type";
        if (line.isFull()) return "Line is full. Please come back later.";
        line.enqueue(new Request(accountNo, type, amount));
        return "Request added successfully. Position in line: " + line.count();
    }
    public String checkBalance(int accountNo) {
        Account account = accounts.find(accountNo);
        if (account == null) return "Account not found";
        return "Account: " + account.getAccountNo() + " | Holder: " + account.getHolderName()
                + " | Balance: " + account.getBalance();
    }

    public String serveNext() {
        if (line.isEmpty()) return "No customers waiting";
        Request request = line.peek();
        String requestSummary = "Account " + request.getAccountNo() + " | " + request.typeName()
                + " | Amount: " + request.getAmount() + " - ";
        if (undoStack.isFull()) return requestSummary + "Undo history is full; request remains waiting";
        if (log.isFull()) return requestSummary + "Transaction log is full; request remains waiting";
        Account account = accounts.find(request.getAccountNo());
        if (account == null) {
            line.dequeue();
            return requestSummary + "Account not found. Invalid request removed from the line";
        }
        if (request.getType() == Request.WITHDRAW && request.getAmount() > account.getBalance()) {
            line.dequeue();
            return requestSummary + "Insufficient balance";
        }
        if (request.getType() == Request.DEPOSIT
                && request.getAmount() > Integer.MAX_VALUE - account.getBalance()) {
            line.dequeue();
            return requestSummary + "Amount exceeds the maximum supported balance";
        }

        Transaction transaction = log.add(request.getAccountNo(), request.getType(), request.getAmount());
        if (transaction == null) return "Transaction log is full";
        int balance = account.getBalance();
        int updatedBalance = request.getType() == Request.DEPOSIT
                ? balance + request.getAmount() : balance - request.getAmount();
        account.setBalance(updatedBalance);
        if (!undoStack.push(transaction)) {
            account.setBalance(balance);
            log.markReversed(transaction.getTransactionNo());
            return "Undo history is full";
        }
        line.dequeue();
        return "Transaction completed successfully | Transaction number: "
                + transaction.getTransactionNo() + " | Account: " + account.getAccountNo()
                + " | Type: " + request.typeName() + " | Amount: " + request.getAmount()
                + " | New balance: " + account.getBalance();
    }

    public String undo() {
        Transaction transaction = undoStack.peek();
        if (transaction == null) return "Nothing to undo";
        Account account = accounts.find(transaction.getAccountNo());
        if (account == null) return "Cannot undo: account not found";
        int restored = transaction.getType() == Request.DEPOSIT
                ? account.getBalance() - transaction.getAmount()
                : account.getBalance() + transaction.getAmount();
        if (restored < 0) return "Cannot undo: invalid account balance";
        undoStack.pop();
        account.setBalance(restored);
        log.markReversed(transaction.getTransactionNo());
        return "Transaction undone successfully | Transaction: " + transaction.getTransactionNo()
                + " | Account: " + account.getAccountNo() + " | Type: " + transaction.typeName()
                + " | Amount: " + transaction.getAmount() + " | New balance: " + restored;
    }

    public String dashboard() {
        StringBuilder text = new StringBuilder("========== BANK DASHBOARD ==========\n");
        text.append("Accounts: ").append(accounts.count()).append('\n');
        text.append("Total money: ").append(accounts.getTotalMoney()).append('\n');
        text.append("Customers waiting: ").append(line.count()).append('\n');
        Request first = line.peek();
        text.append("Front customer: ").append(first == null ? "None" : "Account "
                + first.getAccountNo() + " | " + first.typeName() + " | Amount: " + first.getAmount()).append('\n');
        Transaction latest = undoStack.peek();
        text.append("Undo history size: ").append(undoStack.count()).append('\n');
        text.append("Top undo transaction: ").append(latest == null ? "None" : latest).append('\n');
        text.append("Transactions: ").append(log.count()).append('\n');
        text.append("Reversed transactions: ").append(log.getReversedCount()).append('\n');
        return text.append("====================================").toString();
    }
}
