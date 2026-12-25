import java.util.Arrays;
import java.util.Random;
import java.util.function.Function;
import linkedlist.SinglyLinkedList;
import searching.BinarySearch;
import searching.LinearSearch;
import sorting.BubbleSort;
import sorting.InsertionSort;
import sorting.MergeSort;
import sorting.QuickSort;
import sorting.SelectionSort;
import sorting.ShellSort;
import sorting.Sorter;

/**
 * Performance benchmark suite measuring average execution time (in milliseconds)
 * across all 6 sorting algorithms and Linear vs Binary Search using System.nanoTime().
 */
public class BenchmarkRunner {
    private static final long SEED = 42L;
    private static final int[] SORT_SIZES = {100, 1000, 3000};
    private static final int SORT_TRIALS = 5;
    private static final int SEARCH_SIZE = 10000;
    private static final int SEARCH_QUERIES = 1000;
    private static final int SEARCH_TRIALS = 5;

    private static int[] generateRandomArray(int n, long seed) {
        Random rng = new Random(seed);
        int[] data = new int[n];
        for (int i = 0; i < n; i++) {
            data[i] = rng.nextInt(n * 10);
        }
        return data;
    }

    private static double benchmarkSort(Function<SinglyLinkedList, Sorter> factory, int[] baseData, int trials) {
        // Warm-up run
        SinglyLinkedList warm = new SinglyLinkedList();
        warm.fromArray(baseData);
        factory.apply(warm).sort();

        long totalNanos = 0L;
        for (int t = 0; t < trials; t++) {
            SinglyLinkedList list = new SinglyLinkedList();
            list.fromArray(baseData);
            Sorter sorter = factory.apply(list);

            long start = System.nanoTime();
            sorter.sort();
            long end = System.nanoTime();

            totalNanos += (end - start);
        }
        return (totalNanos / (double) trials) / 1_000_000.0;
    }

    private static void runSortingBenchmarks() {
        System.out.println("=================================================================");
        System.out.println("  SORTING BENCHMARK (Random seed = 42, avg of " + SORT_TRIALS + " runs, ms)");
        System.out.println("=================================================================");
        System.out.printf("%-16s | %12s | %12s | %12s%n", "Algorithm", "N = 100", "N = 1000", "N = 3000");
        System.out.println("-----------------+--------------+--------------+--------------");

        String[] names = {
            "BubbleSort", "SelectionSort", "InsertionSort",
            "ShellSort", "MergeSort", "QuickSort"
        };
        @SuppressWarnings("unchecked")
        Function<SinglyLinkedList, Sorter>[] factories = new Function[] {
            (Function<SinglyLinkedList, Sorter>) BubbleSort::new,
            (Function<SinglyLinkedList, Sorter>) SelectionSort::new,
            (Function<SinglyLinkedList, Sorter>) InsertionSort::new,
            (Function<SinglyLinkedList, Sorter>) ShellSort::new,
            (Function<SinglyLinkedList, Sorter>) MergeSort::new,
            (Function<SinglyLinkedList, Sorter>) QuickSort::new
        };

        int[][] datasets = new int[SORT_SIZES.length][];
        for (int s = 0; s < SORT_SIZES.length; s++) {
            datasets[s] = generateRandomArray(SORT_SIZES[s], SEED);
        }

        for (int i = 0; i < names.length; i++) {
            double[] times = new double[SORT_SIZES.length];
            for (int s = 0; s < SORT_SIZES.length; s++) {
                times[s] = benchmarkSort(factories[i], datasets[s], SORT_TRIALS);
            }
            System.out.printf("%-16s | %9.4f ms | %9.4f ms | %9.4f ms%n",
                    names[i], times[0], times[1], times[2]);
        }
    }

    private static void runSearchingBenchmarks() {
        System.out.println();
        System.out.println("=================================================================");
        System.out.println("  SEARCHING BENCHMARK (N = " + SEARCH_SIZE + " sorted, " + SEARCH_QUERIES + " queries, avg of " + SEARCH_TRIALS + " runs)");
        System.out.println("=================================================================");

        int[] sorted = generateRandomArray(SEARCH_SIZE, SEED);
        Arrays.sort(sorted);

        Random rng = new Random(SEED);
        int[] targets = new int[SEARCH_QUERIES];
        for (int i = 0; i < SEARCH_QUERIES; i++) {
            if (i % 5 == 0) {
                targets[i] = -1; // 20% miss queries
            } else {
                targets[i] = sorted[rng.nextInt(SEARCH_SIZE)]; // 80% hit queries
            }
        }

        LinearSearch linear = new LinearSearch();
        BinarySearch binary = new BinarySearch();

        // Warm-up
        int sink = 0;
        for (int target : targets) {
            sink += linear.search(sorted, target);
            sink += binary.search(sorted, target);
            sink += binary.searchRecursive(sorted, target);
        }

        long linearNanos = 0L;
        long binaryIterNanos = 0L;
        long binaryRecNanos = 0L;

        for (int t = 0; t < SEARCH_TRIALS; t++) {
            long start = System.nanoTime();
            for (int target : targets) {
                sink += linear.search(sorted, target);
            }
            linearNanos += (System.nanoTime() - start);

            start = System.nanoTime();
            for (int target : targets) {
                sink += binary.search(sorted, target);
            }
            binaryIterNanos += (System.nanoTime() - start);

            start = System.nanoTime();
            for (int target : targets) {
                sink += binary.searchRecursive(sorted, target);
            }
            binaryRecNanos += (System.nanoTime() - start);
        }

        double linearMs = (linearNanos / (double) SEARCH_TRIALS) / 1_000_000.0;
        double binaryIterMs = (binaryIterNanos / (double) SEARCH_TRIALS) / 1_000_000.0;
        double binaryRecMs = (binaryRecNanos / (double) SEARCH_TRIALS) / 1_000_000.0;

        System.out.printf("%-26s | %10.4f ms (total 1000 queries)%n", "LinearSearch", linearMs);
        System.out.printf("%-26s | %10.4f ms (total 1000 queries)%n", "BinarySearch (Iterative)", binaryIterMs);
        System.out.printf("%-26s | %10.4f ms (total 1000 queries)%n", "BinarySearch (Recursive)", binaryRecMs);
        System.out.printf("Speedup (Binary Iter vs Linear): %.2fx%n", linearMs / binaryIterMs);
        if (sink == Integer.MIN_VALUE) {
            System.out.println(sink); // prevent dead-code elimination
        }
    }

    public static void main(String[] args) {
        System.out.println("Java Version: " + System.getProperty("java.version"));
        System.out.println();
        runSortingBenchmarks();
        runSearchingBenchmarks();
    }
}
