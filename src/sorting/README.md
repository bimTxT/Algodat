# Package `sorting`

Kumpulan 6 algoritma pengurutan (*ascending*) pada `linkedlist.SinglyLinkedList` yang mengimplementasikan kontrak `Sorter`.

## Daftar Kelas

| Kelas | Alias Lama | Best | Average | Worst | Ruang |
|---|---|---|---|---|---|
| `Sorter` | — | — | — | — | Kontrak `void sort()` |
| `BubbleSort` | `bubbleSort()` | $O(n)$ | $O(n^2)$ | $O(n^2)$ | $O(1)$ |
| `SelectionSort` | `selectionSort()` | $O(n^2)$ | $O(n^2)$ | $O(n^2)$ | $O(1)$ |
| `InsertionSort` | `insertionSort()` | $O(n^2)$ | $O(n^2)$ | $O(n^2)$ | $O(n)$ |
| `ShellSort` | `shellSort()` | $O(n \log n)$ | $\approx O(n^{1.5})$ | $O(n^2)$ | $O(n)$ |
| `MergeSort` | — | $O(n \log n)$ | $O(n \log n)$ | $O(n \log n)$ | $O(n)$ |
| `QuickSort` | — | $O(n \log n)$ | $O(n \log n)$ | $O(n^2)$ | $O(\log n)$–$O(n)$ |

Seluruh kelas mendukung konstruktor `(SinglyLinkedList list)` (default `verbose = false`) serta `(SinglyLinkedList list, boolean verbose)` dan aman terhadap list `null`, kosong, atau 1 elemen.

## Contoh Penggunaan

```java
import linkedlist.SinglyLinkedList;
import sorting.QuickSort;
import sorting.Sorter;

SinglyLinkedList list = new SinglyLinkedList();
list.fromArray(new int[]{40, 10, 30, 20});

Sorter sorter = new QuickSort(list); // verbose = false
sorter.sort();
list.display(); // 10 -> 20 -> 30 -> 40 -> null
```
