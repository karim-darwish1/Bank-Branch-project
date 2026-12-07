// Team members: (1) Name - ID  (2) Name - ID  (3) Name - ID  (4) Name - ID  (5) Name - ID  (6) Name - ID  (7) Name - ID

/** Member 2: circular queue (array based) for the teller line. */
public class TellerQueue {
    private Request[] items = new Request[Config.QUEUE_CAPACITY];
    private int front = 0;
    private int rear = -1;
    private int size = 0;

    public boolean isFull() { return size == Config.QUEUE_CAPACITY; }
    public boolean isEmpty() { return size == 0; }

    /** Returns false if the line is full. */
    public boolean enqueue(Request r) {
        // TODO: rear = (rear + 1) % capacity
        return false;
    }

    /** Removes and returns the first request, or null if empty. */
    public Request dequeue() {
        // TODO: front = (front + 1) % capacity
        return null;
    }

    /** Returns the first request without removing it, or null if empty. */
    public Request peek() {
        // TODO
        return null;
    }

    /** True if this account has a request waiting in the line. */
    public boolean contains(int accountNo) {
        // TODO: loop size times starting from front (with wrap-around)
        return false;
    }

    public int count() { return size; }

    public void display() {
        // TODO: print only the real elements, from front, size times
    }
}
