import linkedlist.SinglyLinkedList;
import sorting.BubbleSort;
import sorting.InsertionSort;
import sorting.MergeSort;
import sorting.QuickSort;
import sorting.SelectionSort;
import sorting.ShellSort;
import sorting.Sorter;

/**
 * Demo penggunaan seluruh 6 algoritma pada package {@code sorting}.
 */
public class MainSorting {
    private static final int[] DATA_AWAL = {42, 17, 8, 99, 23, 5, 64, 17, 31};

    private static SinglyLinkedList buatDataAwal() {
        SinglyLinkedList list = new SinglyLinkedList();
        list.fromArray(DATA_AWAL);
        return list;
    }

    private static void jalankanDemo(String nama, SinglyLinkedList list, Sorter sorter) {
        System.out.print(String.format("%-14s : ", nama));
        sorter.sort();
        list.display();
    }

    public static void main(String[] args) {
        System.out.println("=== OUTPUT DEMO SORTING ===");

        SinglyLinkedList awal = buatDataAwal();
        System.out.print("\nData Awal      : ");
        awal.display();
        System.out.println();

        SinglyLinkedList lBubble = buatDataAwal();
        jalankanDemo("BubbleSort", lBubble, new BubbleSort(lBubble));

        SinglyLinkedList lSelection = buatDataAwal();
        jalankanDemo("SelectionSort", lSelection, new SelectionSort(lSelection));

        SinglyLinkedList lInsertion = buatDataAwal();
        jalankanDemo("InsertionSort", lInsertion, new InsertionSort(lInsertion));

        SinglyLinkedList lShell = buatDataAwal();
        jalankanDemo("ShellSort", lShell, new ShellSort(lShell));

        SinglyLinkedList lMerge = buatDataAwal();
        jalankanDemo("MergeSort", lMerge, new MergeSort(lMerge));

        SinglyLinkedList lQuick = buatDataAwal();
        jalankanDemo("QuickSort", lQuick, new QuickSort(lQuick));
    }
}
