// Team members: (1) mariam mohamed - 2505092 (2) karim darwish - 2405351 (3) abdulrahman ali - 2505051 (4) nour el din - 2505314 (5) omar mohamed - 2505325 (6) fares mohamed - 2405313 (7) yasen ahmed - 2505294
/** Fixed-capacity circular queue for teller requests. */
public class TellerQueue {
    private final Request[] items = new Request[Config.QUEUE_CAPACITY];
    private int front;
    private int rear = -1;
    private int size;

    public boolean isFull() { return size == items.length; }
    public boolean isEmpty() { return size == 0; }

    public boolean enqueue(Request request) {
        if (request == null || isFull()) return false;
        rear = (rear + 1) % items.length;
        items[rear] = request;
        size++;
        return true;
    }

    public Request dequeue() {
        if (isEmpty()) return null;
        Request request = items[front];
        items[front] = null;
        front = (front + 1) % items.length;
        size--;
        if (isEmpty()) { front = 0; rear = -1; }
        return request;
    }

    public Request peek() { return isEmpty() ? null : items[front]; }

    public boolean contains(int accountNo) {
        for (int i = 0; i < size; i++)
            if (items[(front + i) % items.length].getAccountNo() == accountNo) return true;
        return false;
    }

    public int count() { return size; }

    /** Returns the waiting requests in FIFO order for the user interface. */
    public Request[] toArray() {
        Request[] result = new Request[size];
        for (int i = 0; i < size; i++)
            result[i] = items[(front + i) % items.length];
        return result;
    }

    public void display() {
        if (isEmpty()) { System.out.println("No customers waiting."); return; }
        for (int i = 0; i < size; i++) {
            Request r = items[(front + i) % items.length];
            System.out.println("Account " + r.getAccountNo() + " | " + r.typeName()
                    + " | Amount: " + r.getAmount());
        }
    }
}

