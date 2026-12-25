# Package `searching`

Implementasi algoritma pencarian untuk array `int[]` dan `linkedlist.SinglyLinkedList` dengan antarmuka `Searcher`.

## Daftar Kelas

| Kelas | Jenis | Deskripsi |
|---|---|---|
| `Searcher` | `interface` | Kontrak `search(int[], int)` dan `search(SinglyLinkedList, int)` |
| `LinearSearch` | `class` | Pencarian berurutan (tidak perlu data terurut) |
| `BinarySearch` | `class` | Pencarian biner iteratif dan rekursif (wajib data terurut menaik) |

## Method Utama & Kompleksitas

| Method | Best | Average | Worst | Ruang |
|---|---|---|---|---|
| `LinearSearch.search(int[], int)` | $O(1)$ | $O(n)$ | $O(n)$ | $O(1)$ |
| `LinearSearch.search(SinglyLinkedList, int)` | $O(1)$ | $O(n)$ | $O(n)$ | $O(1)$ |
| `BinarySearch.search(int[], int)` | $O(1)$ | $O(\log n)$ | $O(\log n)$ | $O(1)$ |
| `BinarySearch.searchRecursive(int[], int)` | $O(1)$ | $O(\log n)$ | $O(\log n)$ | $O(\log n)$ |
| `BinarySearch.search(SinglyLinkedList, int)` | $O(n)$ | $O(n)$ | $O(n)$ | $O(n)$ |

## Contoh Penggunaan

```java
import searching.BinarySearch;
import searching.LinearSearch;

int[] sorted = {2, 5, 8, 12, 16, 23};
LinearSearch ls = new LinearSearch();
BinarySearch bs = new BinarySearch();

System.out.println(ls.search(sorted, 12));          // 3
System.out.println(bs.search(sorted, 16));          // 4
System.out.println(bs.searchRecursive(sorted, 23)); // 5
```
