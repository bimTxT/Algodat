import graph.Graph;
import linkedlist.Entity;
import linkedlist.SinglyLinkedList;
import queue.MyQueue;
import searching.BinarySearch;
import searching.LinearSearch;
import sorting.ShellSort;
import sorting.Sorter;
import stack.CheckingParenthesis;
import stack.EvaluatingPostfix;
import stack.InfixToPostfix;
import stack.Stack;
import tree.BinarySearchTree;
import tree.BinaryTree;
import tree.HeapTree;

/**
 * Contoh program demonstrasi penggunaan seluruh 7 package pada algodat-lib.
 */
public class LibraryDemo {
    public static void main(String[] args) {
        System.out.println("=== 1. LINKEDLIST DEMO ===");
        SinglyLinkedList list = new SinglyLinkedList();
        list.insertTail(new Entity(40));
        list.insertTail(new Entity(10));
        list.insertHead(new Entity(30));
        list.insertIndex(2, new Entity(20));
        System.out.print("Isi list awal       : ");
        list.display();
        System.out.println("Elemen indeks ke-2  : " + list.get(2));
        System.out.println("Indeks nilai 10     : " + list.search(10));

        System.out.println("\n=== 2. STACK DEMO ===");
        Stack stack = new Stack();
        stack.push("Modul-1");
        stack.push("Modul-2");
        System.out.println("Top stack           : " + stack.top() + " (size=" + stack.size() + ")");
        System.out.println("Pop stack           : " + stack.pop());
        String expr = "{[a + b] * (c - d)}";
        System.out.println("Parenthesis valid?  : " + CheckingParenthesis.checkParenthesis(expr));
        String infix = "A+B*(C-D)";
        System.out.println("Infix -> Postfix    : " + infix + " -> " + InfixToPostfix.convert(infix));
        System.out.println("Eval '23*54*+9-'    : " + EvaluatingPostfix.calculate("23*54*+9-"));

        System.out.println("\n=== 3. QUEUE DEMO ===");
        MyQueue<String> antrean = new MyQueue<>();
        antrean.enqueue("Antrean-1");
        antrean.enqueue("Antrean-2");
        antrean.addData("Antrean-3");
        antrean.printQueue();
        System.out.println("Dequeue             : " + antrean.dequeue());
        System.out.println("Peek setelah dequeue: " + antrean.peek() + " (size=" + antrean.size() + ")");

        System.out.println("\n=== 4. SORTING DEMO ===");
        Sorter sorter = new ShellSort(list);
        sorter.sort();
        System.out.print("List setelah ShellSort: ");
        list.display();

        System.out.println("\n=== 5. SEARCHING DEMO ===");
        int target = 30;
        LinearSearch linearSearch = new LinearSearch();
        BinarySearch binarySearch = new BinarySearch();
        System.out.println("LinearSearch(30)    : indeks " + linearSearch.search(list, target));
        System.out.println("BinarySearch(30)    : indeks " + binarySearch.search(list, target));
        System.out.println("BinaryRec(40)       : indeks " + binarySearch.searchRecursive(list.toArray(), 40));

        System.out.println("\n=== 6. TREE DEMO ===");
        BinaryTree alphaTree = new BinaryTree();
        alphaTree.buildAlphabetTree();
        System.out.print("Alphabet LevelOrder : ");
        alphaTree.levelOrder();

        BinarySearchTree bst = new BinarySearchTree();
        for (int v : new int[]{50, 30, 70, 20, 40, 60, 80}) {
            bst.insert(v);
        }
        System.out.println("BST InOrder List    : " + bst.inOrderList());
        System.out.println("BST search(40)      : " + bst.search(40));

        HeapTree heap = new HeapTree(10);
        for (int v : new int[]{15, 40, 30, 50, 20}) {
            heap.insert(v);
        }
        System.out.println("Heap extractMax     : " + heap.extractMax() + " (sisa ukuran=" + heap.size() + ")");

        System.out.println("\n=== 7. GRAPH DEMO ===");
        Graph graph = new Graph(5);
        graph.addEdge(0, 1);
        graph.addEdge(0, 2);
        graph.addEdge(1, 3);
        graph.addEdge(2, 4);
        graph.display();
        System.out.println("BFS dari vertex 0   : " + graph.bfs(0));
        System.out.println("DFS dari vertex 0   : " + graph.dfs(0));
    }
}
