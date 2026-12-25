# Package `linkedlist`

Implementasi struktur data **Singly Linked List** berbasis kelas abstrak `AbstractList`, simpul `Node`, dan pembungkus data aman-`null` `Entity`.

## Daftar Kelas

| Kelas | Jenis | Deskripsi |
|---|---|---|
| `AbstractList` | `abstract class` | Kontrak dasar operasi list (`insert*`, `delete*`, `search`, `display`) |
| `Entity` | `class` | Pembungkus objek bebas (`field bebas`) dengan `equals`/`hashCode` aman `null` |
| `Node` | `class` | Simpul list dengan `data` dan referensi `next` |
| `SinglyLinkedList` | `class` | Implementasi Singly Linked List dinamis |

## Method Utama & Kompleksitas (`SinglyLinkedList`)

| Method | Waktu | Ruang |
|---|---|---|
| `insertHead(Object)` / `deleteHead()` | $O(1)$ | $O(1)$ |
| `insertTail(Object)` / `deleteTail()` | $O(n)$ | $O(1)$ |
| `insertIndex(int, Object)` / `deleteIndex(int)` | $O(n)$ | $O(1)$ |
| `get(int index)` / `search(Object key)` | $O(n)$ | $O(1)$ |
| `kosong()` / `getHead()` / `setHead(Node)` | $O(1)$ | $O(1)$ |
| `ukuran()` / `toArray()` / `display()` | $O(n)$ | $O(1)$ / $O(n)$ |
| `fromArray(int[] arr)` | $O(n^2)$ | $O(n)$ |

## Contoh Penggunaan

```java
import linkedlist.Entity;
import linkedlist.SinglyLinkedList;

SinglyLinkedList list = new SinglyLinkedList();
list.insertTail(new Entity(10));
list.insertHead(new Entity(5));
System.out.println(list.get(1));      // 10
System.out.println(list.search(10));  // 1
list.display();                       // 5 -> 10 -> null
```
