# `algodat-lib` — Modular Java Data Structures & Algorithms Library

Pustaka Java modular untuk mata kuliah **Struktur Data & Algoritma (Final Project)**. Seluruh implementasi tugas lama telah direfaktor menjadi arsitektur library yang bersih dengan pemisahan ADT (`interface`/`abstract class`), pengamanan *null-safety*, Javadoc lengkap, unit testing otomatis tanpa dependensi eksternal, benchmark performa, serta paket distribusi siap pakai `dist/algodat-lib.jar`.

---

## Daftar Struktur Data & Algoritma

| Package | Interface / Abstract | Kelas Implementasi & Utilitas |
|---|---|---|
| `linkedlist` | `AbstractList` | `SinglyLinkedList`, `Node`, `Entity` |
| `stack` | `StackADT` | `Stack`, `CheckingParenthesis`, `InfixToPostfix`, `EvaluatingPostfix` |
| `queue` | `QueueADT<T>` | `MyQueue<T>`, `QueueNode<T>` |
| `sorting` | `Sorter` | `BubbleSort`, `SelectionSort`, `InsertionSort`, `ShellSort`, `MergeSort`, `QuickSort` |
| `searching` | `Searcher` | `LinearSearch`, `BinarySearch` (iteratif & rekursif) |
| `tree` | — | `BinaryNode`, `BinaryTree` (Pre/In/Post/LevelOrder), `BinarySearchTree`, `HeapTree` |
| `graph` | `GraphADT` | `Edge`, `Graph` (Adjacency List, weighted/unweighted, directed/undirected, BFS, DFS, Dijkstra, Prim MST, Kruskal MST) |

**Fitur unggulan:**
- Generik `MyQueue<T>` yang dipakai ulang langsung oleh `BinaryTree.levelOrder()` dan `Graph.bfs()`.
- `Graph.dfs()` iteratif menggunakan `stack.Stack` buatan sendiri.
- Seluruh kelas sorting mendukung flag `verbose` (default `false`), pengaman list `null`/kosong/1 elemen, serta `ShellSort` murni Gapped Insertion Sort.
- **159/159 unit test `[PASS]`** terhadap file `.jar` hasil build.
- **Javadoc bersih** (0 error, 0 warning).

---

## Struktur Direktori

```text
Algodat/
├── src/
│   ├── linkedlist/          # AbstractList, Entity, Node, SinglyLinkedList
│   ├── stack/               # StackADT, Stack, CheckingParenthesis, InfixToPostfix, EvaluatingPostfix
│   ├── queue/               # QueueADT<T>, QueueNode<T>, MyQueue<T>
│   ├── sorting/             # Sorter, Bubble/Selection/Insertion/Shell/Merge/QuickSort
│   ├── searching/           # Searcher, LinearSearch, BinarySearch
│   ├── tree/                # BinaryNode, BinaryTree, BinarySearchTree, HeapTree
│   └── graph/               # Edge, GraphADT, Graph (BFS, DFS, Dijkstra, Prim, Kruskal)
├── test/
│   ├── LibraryTestRunner.java   # Unit test runner mandiri (159 kasus uji)
│   └── BenchmarkRunner.java     # Benchmark sorting & searching (System.nanoTime)
├── examples/
│   ├── LibraryDemo.java         # Demo terpadu seluruh 7 package
│   ├── MainLinkedList.java      # Demo modul linkedlist
│   ├── MainStack.java           # Demo modul stack
│   ├── MainQueue.java           # Demo modul queue
│   ├── MainSorting.java         # Demo modul sorting
│   ├── MainSearching.java       # Demo modul searching
│   ├── MainTree.java            # Demo modul tree
│   └── MainGraph.java           # Demo modul graph
├── resources/
│   ├── output/                  # Screenshot output demo per modul (.png)
│   └── testing/                 # Screenshot unit test & benchmark (.png)
├── docs/
│   ├── Technical_Report.md      # Laporan teknis & hasil benchmark
│   ├── Technical_Report.pdf     # (Placeholder — tempatkan PDF laporan teknis di sini)
│   ├── API_Documentation.md     # Referensi API & kompleksitas Big-O
│   ├── javadoc/                 # Dokumentasi HTML hasil generator javadoc
│   └── MIMSE_Report.pdf         # (Placeholder — tempatkan PDF laporan MIMSE di sini)
├── dist/
│   └── algodat-lib.jar          # Output build JAR (diabaikan git)
├── bin/                         # Output kompilasi .class (diabaikan git)
├── build.bat                    # Skrip build, package JAR, unit test, & javadoc
├── .gitignore
└── README.md
```

---

## Cara Build Library (`dist/algodat-lib.jar`)

Jalankan skrip `build.bat` di Windows (otomatis mendeteksi `%JAVA_HOME%` atau `PATH`):

```bat
build.bat
```

Skrip ini akan otomatis menjalankan 4 tahap:
1. Mengompilasi seluruh source code di `src/` ke `bin/`.
2. Memaketkan hasil kompilasi menjadi **`dist/algodat-lib.jar`**.
3. Mengompilasi dan menjalankan `test/LibraryTestRunner.java` terhadap `dist/algodat-lib.jar` untuk memastikan JAR berfungsi mandiri.
4. Menghasilkan dokumentasi Javadoc HTML ke `docs/javadoc/`.

---

## Cara Menggunakan `algodat-lib.jar` di Proyek Java Lain

Salin `dist/algodat-lib.jar` ke proyekmu (atau arahkan path classpath ke lokasinya), lalu kompilasi dan jalankan seperti biasa:

```bat
javac -cp dist\algodat-lib.jar MyApp.java
java -cp "dist\algodat-lib.jar;." MyApp
```

*(Di Linux/macOS gunakan pemisah titik dua `:` alih-alih `;`.)*

Contoh singkat penggunaan:

```java
import graph.Graph;
import linkedlist.Entity;
import linkedlist.SinglyLinkedList;
import sorting.QuickSort;
import sorting.Sorter;

public class MyApp {
    public static void main(String[] args) {
        SinglyLinkedList list = new SinglyLinkedList();
        list.fromArray(new int[]{40, 10, 30, 20});

        Sorter sorter = new QuickSort(list);
        sorter.sort();
        list.display(); // 10 -> 20 -> 30 -> 40 -> null

        Graph g = new Graph(4);
        g.addEdge(0, 1);
        g.addEdge(0, 2);
        g.addEdge(1, 3);
        System.out.println(g.bfs(0)); // [0, 1, 2, 3]
    }
}
```

---

## Menjalankan Unit Test, Benchmark, dan Demo

Pastikan `dist/algodat-lib.jar` sudah terbentuk (via `build.bat`), lalu jalankan:

### Unit Test
```bat
javac -cp dist\algodat-lib.jar -d test test\LibraryTestRunner.java
java -cp "dist\algodat-lib.jar;test" LibraryTestRunner
```

### Benchmark Performa
```bat
javac -cp dist\algodat-lib.jar -d test test\BenchmarkRunner.java
java -cp "dist\algodat-lib.jar;test" BenchmarkRunner
```

### Demo Penggunaan (Terpadu & Per Modul)
```bat
javac -cp dist\algodat-lib.jar -d examples examples\*.java
java -cp "dist\algodat-lib.jar;examples" LibraryDemo
java -cp "dist\algodat-lib.jar;examples" MainLinkedList
java -cp "dist\algodat-lib.jar;examples" MainStack
java -cp "dist\algodat-lib.jar;examples" MainQueue
java -cp "dist\algodat-lib.jar;examples" MainSorting
java -cp "dist\algodat-lib.jar;examples" MainSearching
java -cp "dist\algodat-lib.jar;examples" MainTree
java -cp "dist\algodat-lib.jar;examples" MainGraph
```

---

## Dokumentasi & Laporan

- [Laporan Teknis (`docs/Technical_Report.md`)](docs/Technical_Report.md) — Arsitektur ADT, diagram Mermaid, analisis kompleksitas Big-O, hasil unit test, evaluasi benchmark asli, dan bukti eksekusi.
- [Laporan Teknis PDF (`docs/Technical_Report.pdf`)](docs/Technical_Report.pdf) — *Placeholder: unggah versi PDF laporan teknis ke folder `docs/` jika sudah siap.*
- [Referensi API (`docs/API_Documentation.md`)](docs/API_Documentation.md) — Deskripsi class/interface, signature method, kompleksitas, dan contoh penggunaan seluruh 7 package.
- [Javadoc HTML (`docs/javadoc/index.html`)](docs/javadoc/index.html) — Dokumentasi API interaktif yang dihasilkan otomatis dari komentar Javadoc.
- [Laporan MIMSE PDF (`docs/MIMSE_Report.pdf`)](docs/MIMSE_Report.pdf) — *Placeholder: unggah file `MIMSE_Report.pdf` ke folder `docs/` jika sudah siap.*
