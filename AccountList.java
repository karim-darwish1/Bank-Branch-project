

// Team members: (1) Omar Mohamed Mansour - 2505325  (2) Name - ID  (3) Name - ID  (4) Name - ID  (5) Name - ID  (6) Name - ID  (7) Name - ID

public class AccountList {
    private AccountNode head;
    private AccountNode tail;
    private int size;
    private int nextAccountNo = Config.FIRST_ACCOUNT_NO;

    public int openAccount(String name) {
        Account acc = new Account(nextAccountNo, name);
        AccountNode node = new AccountNode(acc);

        if (head == null) {
            head = node;
            tail = node;
        } else {
            // tail gives direct access to the last node, so no loop is needed
            tail.next = node;
            tail = node;
        }
        size++;
        // returns the current number first, then increases it, so a number is never reused
        return nextAccountNo++;
    }

    public Account find(int accountNo) {
        AccountNode current = head;
        while (current != null) {
            if (current.data.getAccountNo() == accountNo) {
                return current.data;
            }
            current = current.next;
        }
        return null;
    }

    public String closeAccount(int accountNo, TellerQueue queue, UndoStack stack) {
        Account acc = find(accountNo);
        if (acc == null) return "Account not found";
        if (acc.getBalance() != 0) return "Balance is not zero";
        if (queue.contains(accountNo)) return "Customer is waiting in the line";
        if (stack.contains(accountNo)) return "Account has a transaction that can be undone";

        if (head.data.getAccountNo() == accountNo) {
            // deleting the head: move head forward
            head = head.next;
            // if that was the only node, the list is now empty so tail must be null too
            if (head == null) {
                tail = null;
            }
        } else {
            // stop at the node BEFORE the one we want to delete
            AccountNode prev = head;
            while (prev.next.data.getAccountNo() != accountNo) {
                prev = prev.next;
            }
            // deleting the last node: the previous node becomes the new tail
            if (prev.next == tail) {
                tail = prev;
            }
            prev.next = prev.next.next;
        }
        size--;
        return "SUCCESS";
    }

    public int getTotalMoney() {
        int total = 0;
        AccountNode current = head;
        while (current != null) {
            total += current.data.getBalance();
            current = current.next;
        }
        return total;
    }

    public int count() {
        return size;
    }

    public void display() {
        if (head == null) {
            System.out.println("No accounts.");
            return;
        }
        AccountNode current = head;
        while (current != null) {
            Account a = current.data;
            System.out.println("Account " + a.getAccountNo() + " | " + a.getHolderName() + " | Balance: " + a.getBalance());
            current = current.next;
        }
    }
}
