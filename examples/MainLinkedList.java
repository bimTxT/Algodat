import linkedlist.Entity;
import linkedlist.SinglyLinkedList;

/**
 * Demo penggunaan package {@code linkedlist}.
 */
public class MainLinkedList {
    public static void main(String[] args) {
        System.out.println("=== OUTPUT DEMO LINKED LIST ===");
        SinglyLinkedList list = new SinglyLinkedList();

        System.out.println("\n1. Data awal (kosong?): " + list.kosong());
        list.display();

        System.out.println("\n2. Insert Tail (10, 20, 30):");
        list.insertTail(new Entity(10));
        list.insertTail(new Entity(20));
        list.insertTail(new Entity(30));
        list.display();

        System.out.println("\n3. Insert Head (5) & Insert Index 2 (15):");
        list.insertHead(new Entity(5));
        list.insertIndex(2, new Entity(15));
        list.display();

        System.out.println("\n4. Akses get(2) & Search nilai 20:");
        System.out.println("Elemen indeks ke-2 : " + list.get(2));
        System.out.println("Posisi nilai 20    : indeks " + list.search(new Entity(20)));
        System.out.println("Posisi nilai 99    : indeks " + list.search(99));

        System.out.println("\n5. Delete Head, Delete Tail, & Delete Index 1:");
        list.deleteHead();
        list.deleteTail();
        list.deleteIndex(1);
        System.out.print("Hasil akhir list   : ");
        list.display();
        System.out.println("Ukuran akhir list  : " + list.ukuran());
    }
}
