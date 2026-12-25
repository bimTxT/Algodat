# Package `queue`

Implementasi ADT **Queue (FIFO)** generik berbasis linked node yang juga dipakai ulang oleh `tree.BinaryTree` dan `graph.Graph`.

## Daftar Kelas

| Kelas | Jenis | Deskripsi |
|---|---|---|
| `QueueADT<T>` | `interface` | Kontrak generik FIFO (`enqueue`, `dequeue`, `peek`, `isEmpty`, `size`) |
| `QueueNode<T>` | `class` | Simpul generik penyimpan data dan referensi `next` |
| `MyQueue<T>` | `class` | Implementasi `QueueADT<T>` dengan pointer `head`/`tail` & alias lama |

## Method Utama & Kompleksitas (`MyQueue<T>`)

| Method | Alias Kompatibilitas | Waktu | Ruang |
|---|---|---|---|
| `enqueue(T item)` | `addData(T x)` | $O(1)$ | $O(1)$ |
| `dequeue() : T` | `removeData() : T` | $O(1)$ | $O(1)$ |
| `peek() : T` | `getFront() : T` | $O(1)$ | $O(1)$ |
| `isEmpty() : boolean` | `checkEmpty() : boolean` | $O(1)$ | $O(1)$ |
| `size() : int` | — | $O(1)$ | $O(1)$ |
| `printQueue()` | — | $O(n)$ | $O(1)$ |

## Contoh Penggunaan

```java
import queue.MyQueue;

MyQueue<String> q = new MyQueue<>();
q.enqueue("A");
q.addData("B");
System.out.println(q.peek());     // A
System.out.println(q.dequeue());  // A
System.out.println(q.size());     // 1
```
