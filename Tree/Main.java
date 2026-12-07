import java.util.Scanner;

public class Main {
    public static HeapTree buatHeapAwal() {
        int[] data = {50, 30, 40, 10, 20, 35, 45, 5, 15, 25};
        HeapTree ht = new HeapTree(20);
        for (int i = 0; i < data.length; i++) {
            ht.insert(data[i]);
        }
        return ht;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        PreOrder pre = new PreOrder();
        PostOrder post = new PostOrder();
        InOrder in = new InOrder();
        LevelOrder level = new LevelOrder();
        HeapTree heap = buatHeapAwal();

        int pilihan = -1;
        while (pilihan != 0) {
            System.out.println("\n=== MENU TREE & HEAP TRAVERSAL ===");
            System.out.println("1. PreOrder (Alfabet A-Z)");
            System.out.println("2. PostOrder (Alfabet A-Z)");
            System.out.println("3. InOrder (Alfabet A-Z)");
            System.out.println("4. LevelOrder (Alfabet A-Z)");
            System.out.println("5. Heap PreOrder");
            System.out.println("6. Heap PostOrder");
            System.out.println("7. Heap InOrder");
            System.out.println("8. Heap LevelOrder");
            System.out.println("9. Insert ke Heap");
            System.out.println("10. Extract Max dari Heap");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();

            if (pilihan == 1) {
                System.out.print("PreOrder (alfabet)   : ");
                pre.preOrder();
            } else if (pilihan == 2) {
                System.out.print("PostOrder (alfabet)  : ");
                post.postOrder();
            } else if (pilihan == 3) {
                System.out.print("InOrder (alfabet)    : ");
                in.inOrder();
            } else if (pilihan == 4) {
                System.out.print("LevelOrder (alfabet) : ");
                level.levelOrder();
            } else if (pilihan == 5) {
                System.out.print("Heap PreOrder        : ");
                heap.preOrder(0);
                System.out.println();
            } else if (pilihan == 6) {
                System.out.print("Heap PostOrder       : ");
                heap.postOrder(0);
                System.out.println();
            } else if (pilihan == 7) {
                System.out.print("Heap InOrder         : ");
                heap.inOrder(0);
                System.out.println();
            } else if (pilihan == 8) {
                System.out.print("Heap LevelOrder      : ");
                heap.levelOrder();
                System.out.println();
            } else if (pilihan == 9) {
                System.out.print("Masukkan angka baru: ");
                int angka = input.nextInt();
                heap.insert(angka);
                System.out.println("Berhasil ditambahkan.");
            } else if (pilihan == 10) {
                int maks = heap.extractMax();
                if (maks == -1) {
                    System.out.println("Heap kosong.");
                } else {
                    System.out.println("Nilai maksimum dikeluarkan: " + maks);
                }
            } else if (pilihan == 0) {
                System.out.println("Program selesai.");
            } else {
                System.out.println("Pilihan tidak valid.");
            }
        }
        input.close();
    }
}
