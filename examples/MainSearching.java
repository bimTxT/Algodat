import java.util.Arrays;
import linkedlist.SinglyLinkedList;
import searching.BinarySearch;
import searching.LinearSearch;

/**
 * Demo penggunaan package {@code searching}.
 */
public class MainSearching {
    public static void main(String[] args) {
        System.out.println("=== OUTPUT DEMO SEARCHING ===");

        int[] acak = {38, 12, 91, 5, 56, 23, 2, 72, 8, 16};
        int[] terurut = {2, 5, 8, 12, 16, 23, 38, 56, 72, 91};
        SinglyLinkedList listTerurut = new SinglyLinkedList();
        listTerurut.fromArray(terurut);

        LinearSearch linear = new LinearSearch();
        BinarySearch binary = new BinarySearch();

        System.out.println("\nData Acak    : " + Arrays.toString(acak));
        System.out.println("LinearSearch(23) di array acak   : indeks " + linear.search(acak, 23));
        System.out.println("LinearSearch(99) di array acak   : indeks " + linear.search(acak, 99));

        System.out.println("\nData Terurut : " + Arrays.toString(terurut));
        System.out.println("BinarySearch Iteratif (23)       : indeks " + binary.search(terurut, 23));
        System.out.println("BinarySearch Rekursif (91)       : indeks " + binary.searchRecursive(terurut, 91));
        System.out.println("BinarySearch Target Hilang (40)  : indeks " + binary.search(terurut, 40));

        System.out.print("\nSinglyLinkedList Terurut         : ");
        listTerurut.display();
        System.out.println("LinearSearch(16) di list         : indeks " + linear.search(listTerurut, 16));
        System.out.println("BinarySearch(56) di list         : indeks " + binary.search(listTerurut, 56));
    }
}
