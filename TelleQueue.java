public class TellerQueue {

    private Request[] queue;
    private int front;
    private int rear;
    private int size;
    private final int capacity = 3;

    public TellerQueue() {
        queue = new Request[capacity];
        front = 0;
        rear = -1;
        size = 0;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == capacity;
    }

    public boolean enqueue(Request request) {

        if (isFull()) {
            return false;
        }

        rear = (rear + 1) % capacity;
        queue[rear] = request;
        size++;

        return true;
    }

    public Request dequeue() {

        if (isEmpty()) {
            return null;
        }

        Request removedRequest = queue[front];

        queue[front] = null;
        front = (front + 1) % capacity;
        size--;

        if (isEmpty()) {
            front = 0;
            rear = -1;
        }

        return removedRequest;
    }

    public Request peek() {

        if (isEmpty()) {
            return null;
        }

        return queue[front];
    }

    public boolean contains(int accountNo) {

        for (int i = 0; i < size; i++) {

            int index = (front + i) % capacity;

            if (queue[index].accountNo == accountNo) {
                return true;
            }
        }

        return false;
    }

    public int count() {
        return size;
    }

    public void display() {

        if (isEmpty()) {
            System.out.println("Queue is empty.");
            return;
        }

        System.out.println("Teller Queue:");

        for (int i = 0; i < size; i++) {

            int index = (front + i) % capacity;

            System.out.println(
                "Account No: " + queue[index].accountNo
                + ", Type: " + queue[index].type
                + ", Amount: " + queue[index].amount
            );
        }
    }
}