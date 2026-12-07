public class QueueNode {
    private BinaryNode data;
    private QueueNode next;

    public QueueNode(BinaryNode data) {
        this.data = data;
        this.next = null;
    }

    public BinaryNode getData() {
        return this.data;
    }

    public QueueNode getNext() {
        return this.next;
    }

    public void setNext(QueueNode next) {
        this.next = next;
    }
}
