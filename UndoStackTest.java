public class UndoStackTest {
    static int fails = 0;
    static void check(String name, boolean ok) { System.out.println((ok ? "PASS " : "FAIL ") + name); if (!ok) fails++; }
    public static void main(String[] a) {
        UndoStack s = new UndoStack();
        check("empty", s.isEmpty() && s.count() == 0 && s.pop() == null && s.peek() == null);
        s.display();
        s.push(new Transaction(1001, 5001, Request.DEPOSIT, 100));
        s.push(new Transaction(1002, 5002, Request.WITHDRAW, 50));
        check("count 2", s.count() == 2);
        check("peek newest", s.peek().getTransactionNo() == 1002 && s.count() == 2);
        check("contains", s.contains(5001) && s.contains(5002) && !s.contains(5003));
        s.display();
        check("pop LIFO", s.pop().getTransactionNo() == 1002);
        check("contains after pop", s.contains(5001) && !s.contains(5002));
        s.pop();
        check("empty again", s.isEmpty() && s.pop() == null);
        for (int i = 0; i < Config.UNDO_CAPACITY; i++) s.push(new Transaction(2000 + i, 5001, 1, 10));
        check("full", s.isFull() && s.count() == Config.UNDO_CAPACITY);
        check("push on full false", !s.push(new Transaction(9999, 5001, 1, 10)) && s.count() == Config.UNDO_CAPACITY);
        check("top still newest", s.peek().getTransactionNo() == 2000 + Config.UNDO_CAPACITY - 1);
        Transaction t = s.peek(); t.setStatus(Transaction.REVERSED);
        check("shared object status", s.peek().getStatus().equals("Reversed"));
        s.pop();
        check("push after pop works", s.push(new Transaction(3000, 5009, 2, 5)));
        System.out.println(fails == 0 ? "ALL OK" : fails + " FAILED");
    }
}
