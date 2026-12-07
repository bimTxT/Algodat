public class MyQueue {
    private QueueNode front;
    private QueueNode rear;

    public MyQueue() {
        this.front = null;
        this.rear = null;
    }

    public boolean isEmpty() {
        return this.front == null;
    }

    public void enqueue(BinaryNode item) {
        QueueNode baru = new QueueNode(item);
        if (isEmpty()) {
            this.front = baru;
            this.rear = baru;
        } else {
            this.rear.setNext(baru);
            this.rear = baru;
        }
    }

    public BinaryNode dequeue() {
        if (isEmpty()) {
            return null;
        }
        BinaryNode hasil = this.front.getData();
        this.front = this.front.getNext();
        if (this.front == null) {
            this.rear = null;
        }
        return hasil;
    }
}
