import queue.MyQueue;

/**
 * Demo penggunaan package {@code queue}.
 */
public class MainQueue {
    public static void main(String[] args) {
        System.out.println("=== OUTPUT DEMO QUEUE ===");

        System.out.println("\n1. Queue Integer (FIFO):");
        MyQueue<Integer> angka = new MyQueue<>();
        System.out.println("Queue awal kosong?  : " + angka.isEmpty());
        angka.enqueue(10);
        angka.enqueue(20);
        angka.addData(30);
        angka.printQueue();
        System.out.println("Ukuran queue        : " + angka.size());
        System.out.println("Peek / Front        : " + angka.peek());
        System.out.println("Dequeue             : " + angka.dequeue());
        System.out.println("RemoveData (alias)  : " + angka.removeData());
        System.out.print("Sisa queue          : ");
        angka.printQueue();

        System.out.println("\n2. Queue Generik String:");
        MyQueue<String> antrean = new MyQueue<>();
        antrean.enqueue("Andi");
        antrean.enqueue("Budi");
        antrean.enqueue("Citra");
        antrean.printQueue();
        System.out.println("Dilayani pertama    : " + antrean.dequeue());
        System.out.println("Berikutnya (front)  : " + antrean.getFront() + " (size=" + antrean.size() + ")");
        System.out.print("Kondisi akhir queue : ");
        antrean.printQueue();
    }
}
