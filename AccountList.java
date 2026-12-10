// Team members: (1) mariam mohamed - 2505092 (2) karim darwish - 2405351 (3) abdulrahman ali - 2505051 (4) nour el din - 2505314 (5) omar mohamed - 2505325 (6) fares mohamed - 2405313 (7) yasen ahmed - 2505294
/** Singly linked list implementation for bank accounts. */
public class AccountList {
    private AccountNode head;
    private int size;
    private int nextAccountNo = Config.FIRST_ACCOUNT_NO;

    public int openAccount(String name) {
        if (name == null || name.trim().isEmpty()) return -1;
        Account account = new Account(nextAccountNo++, name.trim());
        AccountNode node = new AccountNode(account);
        if (head == null) head = node;
        else {
            AccountNode current = head;
            while (current.next != null) current = current.next;
            current.next = node;
        }
        size++;
        return account.getAccountNo();
    }

    public Account find(int accountNo) {
        for (AccountNode current = head; current != null; current = current.next)
            if (current.data.getAccountNo() == accountNo) return current.data;
        return null;
    }

    public String closeAccount(int accountNo, TellerQueue queue, UndoStack stack) {
        AccountNode previous = null;
        AccountNode current = head;
        while (current != null && current.data.getAccountNo() != accountNo) {
            previous = current;
            current = current.next;
        }
        if (current == null) return "Account not found";
        if (current.data.getBalance() != 0) return "Balance is not zero";
        if (queue.contains(accountNo)) return "Customer is waiting in the line";
        if (stack.contains(accountNo)) return "Account has a transaction that can be undone";
        if (previous == null) head = current.next;
        else previous.next = current.next;
        size--;
        return "SUCCESS";
    }

    public long getTotalMoney() {
        long total = 0;
        for (AccountNode current = head; current != null; current = current.next)
            total += current.data.getBalance();
        return total;
    }

    public int count() { return size; }

    /** Returns a snapshot array for tables and reports; storage remains a linked list. */
    public Account[] toArray() {
        Account[] result = new Account[size];
        int index = 0;
        for (AccountNode current = head; current != null; current = current.next)
            result[index++] = current.data;
        return result;
    }

    public String toDisplayString() {
        if (head == null) return "No accounts.";
        StringBuilder result = new StringBuilder("Account No | Holder Name | Balance\n");
        for (AccountNode current = head; current != null; current = current.next) {
            Account account = current.data;
            result.append(account.getAccountNo()).append(" | ").append(account.getHolderName())
                    .append(" | ").append(account.getBalance()).append('\n');
        }
        return result.toString();
    }
    public void display() { System.out.println(toDisplayString()); }
}
