import graph.Edge;
import graph.Graph;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Arrays;
import java.util.List;
import linkedlist.Entity;
import linkedlist.SinglyLinkedList;
import queue.MyQueue;
import searching.BinarySearch;
import searching.LinearSearch;
import sorting.BubbleSort;
import sorting.InsertionSort;
import sorting.MergeSort;
import sorting.QuickSort;
import sorting.SelectionSort;
import sorting.ShellSort;
import sorting.Sorter;
import stack.CheckingParenthesis;
import stack.EvaluatingPostfix;
import stack.InfixToPostfix;
import stack.Stack;
import tree.BinaryNode;
import tree.BinarySearchTree;
import tree.BinaryTree;
import tree.HeapTree;

/**
 * Standalone unit test runner for all 7 packages in algodat-lib.
 * Requires no external testing framework (e.g. JUnit).
 */
public class LibraryTestRunner {
    private static int passed = 0;
    private static int failed = 0;

    private static void assertTrue(boolean condition, String testName) {
        if (condition) {
            passed++;
            System.out.println("[PASS] " + testName);
        } else {
            failed++;
            System.out.println("[FAIL] " + testName);
        }
    }

    private static void assertEquals(Object expected, Object actual, String testName) {
        boolean ok = (expected == null) ? (actual == null) : expected.equals(actual);
        if (ok) {
            passed++;
            System.out.println("[PASS] " + testName);
        } else {
            failed++;
            System.out.println("[FAIL] " + testName + " (expected=" + expected + ", actual=" + actual + ")");
        }
    }

    private static void assertArrayEquals(int[] expected, int[] actual, String testName) {
        if (Arrays.equals(expected, actual)) {
            passed++;
            System.out.println("[PASS] " + testName);
        } else {
            failed++;
            System.out.println("[FAIL] " + testName + " (expected=" + Arrays.toString(expected)
                    + ", actual=" + Arrays.toString(actual) + ")");
        }
    }

    private static String captureOutput(Runnable action) {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        try (PrintStream ps = new PrintStream(baos)) {
            System.setOut(ps);
            action.run();
        } finally {
            System.setOut(originalOut);
        }
        return baos.toString().trim();
    }

    private static SinglyLinkedList listOf(int[] data) {
        SinglyLinkedList list = new SinglyLinkedList();
        list.fromArray(data);
        return list;
    }

    private static void testLinkedList() {
        System.out.println("\n=== LinkedList Tests ===");
        SinglyLinkedList list = new SinglyLinkedList();
        assertTrue(list.kosong() && list.ukuran() == 0, "SinglyLinkedList: empty state");
        assertEquals(null, list.get(0), "SinglyLinkedList: get(0) on empty returns null");
        assertEquals(null, list.get(-1), "SinglyLinkedList: get(-1) returns null");
        assertEquals(-1, list.search(new Entity(10)), "SinglyLinkedList: search on empty returns -1");
        assertArrayEquals(new int[]{}, list.toArray(), "SinglyLinkedList: toArray on empty list");

        // insertHead, insertTail, insertIndex
        list.insertTail(new Entity(10));
        list.insertTail(new Entity(30));
        list.insertHead(new Entity(5));
        list.insertIndex(2, new Entity(20));
        assertArrayEquals(new int[]{5, 10, 20, 30}, list.toArray(), "SinglyLinkedList: insertHead/Tail/Index order");
        assertEquals(4, list.ukuran(), "SinglyLinkedList: ukuran after 4 inserts");
        assertEquals(new Entity(20), list.get(2), "SinglyLinkedList: get(2) returns Entity(20)");
        assertEquals(null, list.get(99), "SinglyLinkedList: get out of bounds returns null");

        // search (Entity, raw value, null-safety)
        assertEquals(2, list.search(new Entity(20)), "SinglyLinkedList: search Entity(20)");
        assertEquals(3, list.search(30), "SinglyLinkedList: search raw Integer 30");
        assertEquals(-1, list.search(new Entity(999)), "SinglyLinkedList: search missing returns -1");
        assertTrue(new Entity(null).equals(new Entity(null)), "Entity: null equals null");
        assertTrue(!new Entity(null).equals(new Entity(1)), "Entity: null not equals 1");
        assertTrue(!new Entity(1).equals(null), "Entity: 1 not equals null");

        // deleteHead, deleteTail, deleteIndex
        list.deleteHead();
        assertArrayEquals(new int[]{10, 20, 30}, list.toArray(), "SinglyLinkedList: deleteHead");
        list.deleteTail();
        assertArrayEquals(new int[]{10, 20}, list.toArray(), "SinglyLinkedList: deleteTail");
        list.deleteIndex(1);
        assertArrayEquals(new int[]{10}, list.toArray(), "SinglyLinkedList: deleteIndex(1)");
        list.deleteTail();
        assertTrue(list.kosong(), "SinglyLinkedList: deleteTail single element becomes empty");

        // deleteHead/Tail/Index on empty list must not crash
        String ignored = captureOutput(() -> {
            list.deleteHead();
            list.deleteTail();
            list.deleteIndex(0);
            list.insertIndex(-1, new Entity(1));
        });
        assertTrue(list.kosong() && !ignored.isEmpty(), "SinglyLinkedList: safe operations on empty/negative index");

        // fromArray & null fromArray
        list.fromArray(new int[]{7, 8, 9});
        assertArrayEquals(new int[]{7, 8, 9}, list.toArray(), "SinglyLinkedList: fromArray/toArray roundtrip");
        list.fromArray(null);
        assertTrue(list.kosong(), "SinglyLinkedList: fromArray(null) clears list");
    }

    private static void testStackAndApps() {
        System.out.println("\n=== Stack & Applications Tests ===");
        Stack stack = new Stack();
        assertTrue(stack.isEmpty() && stack.size() == 0, "Stack: initial empty state");
        assertEquals(null, stack.pop(), "Stack: pop on empty returns null");
        assertEquals(null, stack.top(), "Stack: top on empty returns null");

        stack.push("A");
        stack.push("B");
        stack.push("C");
        assertEquals(3, stack.size(), "Stack: size after 3 pushes");
        assertEquals("C", stack.top(), "Stack: top returns last pushed element");
        assertEquals("C", stack.pop(), "Stack: pop returns C");
        assertEquals("B", stack.pop(), "Stack: pop returns B");
        assertEquals("A", stack.pop(), "Stack: pop returns A");
        assertTrue(stack.isEmpty() && stack.size() == 0, "Stack: empty after popping all");

        // CheckingParenthesis
        assertTrue(CheckingParenthesis.checkParenthesis(""), "CheckingParenthesis: empty string balanced");
        assertTrue(CheckingParenthesis.checkParenthesis("{[()()]}"), "CheckingParenthesis: nested balanced");
        assertTrue(CheckingParenthesis.checkParenthesis("(a + b) * [c - {d / e}]"), "CheckingParenthesis: expression balanced");
        assertTrue(!CheckingParenthesis.checkParenthesis("{[(])}"), "CheckingParenthesis: mismatched order");
        assertTrue(!CheckingParenthesis.checkParenthesis("((("), "CheckingParenthesis: unclosed opening");
        assertTrue(!CheckingParenthesis.checkParenthesis("())"), "CheckingParenthesis: extra closing");
        assertTrue(!CheckingParenthesis.checkParenthesis(null), "CheckingParenthesis: null returns false");

        // InfixToPostfix
        assertEquals("ABCD-*+", InfixToPostfix.convert("A+B*(C-D)"), "InfixToPostfix: letters with parentheses");
        assertEquals("342*15-23^^/+", InfixToPostfix.convert("3+4*2/(1-5)^2^3"), "InfixToPostfix: digits and right-assoc power");
        assertEquals("a1b2-*+", InfixToPostfix.convert("a + 1 * (b - 2)"), "InfixToPostfix: mixed letters and digits");
        assertEquals("", InfixToPostfix.convert(null), "InfixToPostfix: null returns empty string");

        // EvaluatingPostfix
        assertTrue(Math.abs(EvaluatingPostfix.calculate("23*54*+9-") - 17.0) < 1e-9, "EvaluatingPostfix: complex expression = 17");
        assertTrue(Math.abs(EvaluatingPostfix.calculate("23^") - 8.0) < 1e-9, "EvaluatingPostfix: power 2^3 = 8");
        assertTrue(Math.abs(EvaluatingPostfix.calculate("82/") - 4.0) < 1e-9, "EvaluatingPostfix: division 8/2 = 4");

        boolean divZeroThrown = false;
        try {
            EvaluatingPostfix.calculate("50/");
        } catch (ArithmeticException e) {
            divZeroThrown = true;
        }
        assertTrue(divZeroThrown, "EvaluatingPostfix: division by zero throws ArithmeticException");

        boolean invalidThrown = false;
        try {
            EvaluatingPostfix.calculate("2+");
        } catch (IllegalArgumentException e) {
            invalidThrown = true;
        }
        assertTrue(invalidThrown, "EvaluatingPostfix: insufficient operands throws IllegalArgumentException");
    }

    private static void testQueue() {
        System.out.println("\n=== Queue Tests ===");
        MyQueue<Integer> q = new MyQueue<>();
        assertTrue(q.isEmpty() && q.checkEmpty() && q.size() == 0, "MyQueue: initial empty state");
        assertEquals(null, q.dequeue(), "MyQueue: dequeue on empty returns null");
        assertEquals(null, q.peek(), "MyQueue: peek on empty returns null");

        q.enqueue(10);
        q.enqueue(20);
        q.addData(30);
        assertEquals(3, q.size(), "MyQueue: size after 3 enqueues");
        assertEquals(10, q.peek(), "MyQueue: peek returns 10");
        assertEquals(10, q.getFront(), "MyQueue: alias getFront returns 10");
        assertEquals(10, q.dequeue(), "MyQueue: dequeue returns 10");
        assertEquals(20, q.removeData(), "MyQueue: alias removeData returns 20");
        assertEquals(30, q.dequeue(), "MyQueue: dequeue returns 30");
        assertTrue(q.isEmpty() && q.size() == 0, "MyQueue: empty after dequeuing all");
        assertEquals(null, q.dequeue(), "MyQueue: dequeue again on empty returns null");

        q.enqueue(99);
        assertEquals(99, q.peek(), "MyQueue: reuse after becoming empty");
    }

    private static void runSorterSuite(String name, java.util.function.Function<SinglyLinkedList, Sorter> factory) {
        int[] random = {4, 8, 2, 7, 9, 6, 5, 1, 3};
        int[] randomExp = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        int[] reversed = {9, 7, 5, 3, 1};
        int[] reversedExp = {1, 3, 5, 7, 9};
        int[] duplicates = {5, 1, 3, 5, 2, 1, 3, 2};
        int[] duplicatesExp = {1, 1, 2, 2, 3, 3, 5, 5};

        SinglyLinkedList lRand = listOf(random);
        factory.apply(lRand).sort();
        assertArrayEquals(randomExp, lRand.toArray(), name + ": random data");

        SinglyLinkedList lRev = listOf(reversed);
        factory.apply(lRev).sort();
        assertArrayEquals(reversedExp, lRev.toArray(), name + ": reverse-sorted data");

        SinglyLinkedList lDup = listOf(duplicates);
        factory.apply(lDup).sort();
        assertArrayEquals(duplicatesExp, lDup.toArray(), name + ": duplicate data");

        SinglyLinkedList lEmpty = new SinglyLinkedList();
        factory.apply(lEmpty).sort();
        assertTrue(lEmpty.kosong(), name + ": empty list safe");

        SinglyLinkedList lSingle = listOf(new int[]{42});
        factory.apply(lSingle).sort();
        assertArrayEquals(new int[]{42}, lSingle.toArray(), name + ": single-element list safe");

        factory.apply(null).sort();
        assertTrue(true, name + ": null list safe");
    }

    private static void testSorting() {
        System.out.println("\n=== Sorting Tests ===");
        runSorterSuite("BubbleSort", BubbleSort::new);
        runSorterSuite("SelectionSort", SelectionSort::new);
        runSorterSuite("InsertionSort", InsertionSort::new);
        runSorterSuite("ShellSort", ShellSort::new);
        runSorterSuite("MergeSort", MergeSort::new);
        runSorterSuite("QuickSort", QuickSort::new);

        // Verify legacy alias methods
        SinglyLinkedList b = listOf(new int[]{3, 1, 2});
        new BubbleSort(b).bubbleSort();
        assertArrayEquals(new int[]{1, 2, 3}, b.toArray(), "BubbleSort: legacy bubbleSort() alias");

        SinglyLinkedList s = listOf(new int[]{3, 1, 2});
        new SelectionSort(s).selectionSort();
        assertArrayEquals(new int[]{1, 2, 3}, s.toArray(), "SelectionSort: legacy selectionSort() alias");

        SinglyLinkedList i = listOf(new int[]{3, 1, 2});
        SinglyLinkedList iOut = new InsertionSort(i).insertionSort();
        assertArrayEquals(new int[]{1, 2, 3}, iOut.toArray(), "InsertionSort: legacy insertionSort() alias");

        SinglyLinkedList sh = listOf(new int[]{3, 1, 2});
        new ShellSort(sh).shellSort();
        assertArrayEquals(new int[]{1, 2, 3}, sh.toArray(), "ShellSort: legacy shellSort() alias");

        // Verify silent by default (verbose = false)
        String quietOutput = captureOutput(() -> {
            new BubbleSort(listOf(new int[]{3, 1, 2})).sort();
            new ShellSort(listOf(new int[]{3, 1, 2})).sort();
        });
        assertEquals("", quietOutput, "Sorting: default verbose=false prints nothing");
    }

    private static void testSearching() {
        System.out.println("\n=== Searching Tests ===");
        int[] sorted = {2, 5, 8, 12, 16, 23, 38, 56, 72, 91};
        SinglyLinkedList sortedList = listOf(sorted);

        LinearSearch ls = new LinearSearch();
        assertEquals(0, ls.search(sorted, 2), "LinearSearch: array target at start");
        assertEquals(4, ls.search(sorted, 16), "LinearSearch: array target at middle");
        assertEquals(9, ls.search(sorted, 91), "LinearSearch: array target at end");
        assertEquals(-1, ls.search(sorted, 100), "LinearSearch: array target missing");
        assertEquals(-1, ls.search((int[]) null, 2), "LinearSearch: null array returns -1");
        assertEquals(0, ls.search(sortedList, 2), "LinearSearch: list target at start");
        assertEquals(5, ls.search(sortedList, 23), "LinearSearch: list target at middle");
        assertEquals(9, ls.search(sortedList, 91), "LinearSearch: list target at end");
        assertEquals(-1, ls.search(sortedList, 4), "LinearSearch: list target missing");
        assertEquals(-1, ls.search((SinglyLinkedList) null, 2), "LinearSearch: null list returns -1");

        BinarySearch bs = new BinarySearch();
        assertEquals(0, bs.search(sorted, 2), "BinarySearch (iter): array target at start");
        assertEquals(4, bs.search(sorted, 16), "BinarySearch (iter): array target at middle");
        assertEquals(9, bs.search(sorted, 91), "BinarySearch (iter): array target at end");
        assertEquals(-1, bs.search(sorted, 1), "BinarySearch (iter): array target below min");
        assertEquals(-1, bs.search(sorted, 99), "BinarySearch (iter): array target above max");
        assertEquals(-1, bs.search((int[]) null, 2), "BinarySearch (iter): null array returns -1");
        assertEquals(0, bs.searchRecursive(sorted, 2), "BinarySearch (rec): target at start");
        assertEquals(5, bs.searchRecursive(sorted, 23), "BinarySearch (rec): target at middle");
        assertEquals(9, bs.searchRecursive(sorted, 91), "BinarySearch (rec): target at end");
        assertEquals(-1, bs.searchRecursive(sorted, 15), "BinarySearch (rec): target missing");
        assertEquals(-1, bs.searchRecursive(null, 2), "BinarySearch (rec): null array returns -1");
        assertEquals(6, bs.search(sortedList, 38), "BinarySearch: list target found");
        assertEquals(-1, bs.search(new SinglyLinkedList(), 38), "BinarySearch: empty list returns -1");
    }

    private static void testTrees() {
        System.out.println("\n=== Tree Tests ===");
        // BinaryTree custom root
        BinaryNode root = new BinaryNode(1);
        root.setLeft(new BinaryNode(2));
        root.setRight(new BinaryNode(3));
        root.getLeft().setLeft(new BinaryNode(4));
        root.getLeft().setRight(new BinaryNode(5));
        BinaryTree custom = new BinaryTree(root);

        assertEquals("1 2 4 5 3", captureOutput(custom::preOrder), "BinaryTree: preOrder");
        assertEquals("4 2 5 1 3", captureOutput(custom::inOrder), "BinaryTree: inOrder");
        assertEquals("4 5 2 3 1", captureOutput(custom::postOrder), "BinaryTree: postOrder");
        assertEquals("1 2 3 4 5", captureOutput(custom::levelOrder), "BinaryTree: levelOrder via MyQueue");

        BinaryTree alpha = new BinaryTree();
        BinaryNode alphaRoot = alpha.buildAlphabetTree();
        assertEquals('A', alphaRoot.getElem(), "BinaryTree: buildAlphabetTree root is A");
        String alphaLevel = captureOutput(alpha::levelOrder);
        assertTrue(alphaLevel.startsWith("A B C D E") && alphaLevel.endsWith("X Y Z"),
                "BinaryTree: alphabet levelOrder starts A..E and ends X..Z");

        // BinarySearchTree
        BinarySearchTree bst = new BinarySearchTree();
        assertTrue(bst.isEmpty() && !bst.search(10), "BST: empty state");
        int[] values = {50, 30, 70, 20, 40, 60, 80, 30}; // 30 duplicate
        for (int v : values) {
            bst.insert(v);
        }
        assertEquals(Arrays.asList(20, 30, 40, 50, 60, 70, 80), bst.inOrderList(), "BST: insert + duplicate ignored");
        assertTrue(bst.search(20) && bst.search(50) && bst.search(80), "BST: search existing");
        assertTrue(!bst.search(25) && !bst.search(99), "BST: search missing");

        bst.delete(20); // delete leaf
        assertEquals(Arrays.asList(30, 40, 50, 60, 70, 80), bst.inOrderList(), "BST: delete leaf node (20)");
        bst.delete(30); // delete node with 1 child (40)
        assertEquals(Arrays.asList(40, 50, 60, 70, 80), bst.inOrderList(), "BST: delete 1-child node (30)");
        bst.delete(50); // delete root with 2 children
        assertEquals(Arrays.asList(40, 60, 70, 80), bst.inOrderList(), "BST: delete 2-children root (50)");

        // HeapTree
        int[] heapData = {50, 30, 40, 10, 20, 35, 45, 5, 15, 25};
        HeapTree heap = new HeapTree(10);
        for (int v : heapData) {
            heap.insert(v);
        }
        assertTrue(heap.isFull() && heap.getUkuran() == 10 && heap.getKapasitas() == 10, "HeapTree: full capacity");
        heap.insert(999); // ignored safely
        assertEquals(50, heap.peekMax(), "HeapTree: overflow ignored safely");

        int[] extracted = new int[10];
        for (int i = 0; i < 10; i++) {
            extracted[i] = heap.extractMax();
        }
        int[] expectedHeapOrder = {50, 45, 40, 35, 30, 25, 20, 15, 10, 5};
        assertArrayEquals(expectedHeapOrder, extracted, "HeapTree: extractMax yields descending order");
        assertTrue(heap.isEmpty() && heap.extractMax() == -1, "HeapTree: empty extractMax returns -1");
    }

    private static void testGraph() {
        System.out.println("\n=== Graph Tests ===");
        Graph ug = new Graph(6);
        ug.addEdge(0, 1);
        ug.addEdge(0, 2);
        ug.addEdge(1, 3);
        ug.addEdge(1, 4);
        ug.addEdge(2, 5);
        ug.addEdge(3, 5); // cycle

        assertTrue(!ug.isDirected() && ug.getVertices() == 6, "Graph: undirected metadata");
        List<Integer> bfsOrder = ug.bfs(0);
        assertEquals(Arrays.asList(0, 1, 2, 3, 4, 5), bfsOrder, "Graph: undirected BFS order");
        List<Integer> dfsOrder = ug.dfs(0);
        assertEquals(Arrays.asList(0, 1, 3, 5, 2, 4), dfsOrder, "Graph: undirected DFS order");

        Graph dg = new Graph(4, true);
        dg.addEdge(0, 1);
        dg.addEdge(0, 2);
        dg.addEdge(1, 3);
        assertTrue(dg.isDirected(), "Graph: directed metadata");
        assertEquals(Arrays.asList(1, 3), dg.bfs(1), "Graph: directed BFS respects edge direction");
        assertEquals(List.of(2), dg.dfs(2), "Graph: directed DFS on sink vertex");

        boolean boundsThrown = false;
        try {
            dg.addEdge(0, 10);
        } catch (IndexOutOfBoundsException e) {
            boundsThrown = true;
        }
        assertTrue(boundsThrown, "Graph: invalid vertex throws IndexOutOfBoundsException");

        // Edge class
        Edge eSmall = new Edge(0, 1, 2);
        Edge eBig = new Edge(1, 2, 5);
        Edge eDefault = new Edge(2, 3);
        assertTrue(eSmall.compareTo(eBig) < 0 && eBig.compareTo(eSmall) > 0, "Edge: compareTo sorts by weight");
        assertEquals(1, eDefault.getWeight(), "Edge: default weight is 1");

        // Weighted undirected graph for Dijkstra, Prim MST, and Kruskal MST
        Graph wg = new Graph(6, false);
        wg.addEdge(0, 1, 4);
        wg.addEdge(0, 2, 2);
        wg.addEdge(1, 2, 1);
        wg.addEdge(1, 3, 5);
        wg.addEdge(2, 3, 8);
        wg.addEdge(2, 4, 10);
        wg.addEdge(3, 4, 2);
        wg.addEdge(3, 5, 6);
        wg.addEdge(4, 5, 3);

        assertArrayEquals(new int[]{0, 3, 2, 8, 10, 13}, wg.dijkstra(0),
                "Graph: Dijkstra shortest distances on weighted graph");

        List<Edge> primEdges = wg.primMST();
        List<Edge> kruskalEdges = wg.kruskalMST();
        int primWeight = Graph.getTotalWeight(primEdges);
        int kruskalWeight = Graph.getTotalWeight(kruskalEdges);
        assertEquals(5, primEdges.size(), "Graph: Prim MST edge count = V - 1");
        assertEquals(5, kruskalEdges.size(), "Graph: Kruskal MST edge count = V - 1");
        assertEquals(13, primWeight, "Graph: Prim MST total weight = 13");
        assertEquals(13, kruskalWeight, "Graph: Kruskal MST total weight = 13");
        assertEquals(primWeight, kruskalWeight, "Graph: Prim and Kruskal yield identical MST weight");

        // Dijkstra with unreachable vertex (directed weighted)
        Graph wdg = new Graph(5, true);
        wdg.addEdge(0, 1, 3);
        wdg.addEdge(0, 2, 1);
        wdg.addEdge(2, 1, 1);
        wdg.addEdge(1, 3, 2);
        assertArrayEquals(new int[]{0, 2, 1, 4, Integer.MAX_VALUE}, wdg.dijkstra(0),
                "Graph: Dijkstra handles unreachable vertex as MAX_VALUE");

        // MST must reject directed graph
        boolean primDirectedRejected = false;
        try {
            wdg.primMST();
        } catch (UnsupportedOperationException e) {
            primDirectedRejected = true;
        }
        assertTrue(primDirectedRejected, "Graph: primMST rejects directed graph");

        boolean kruskalDirectedRejected = false;
        try {
            wdg.kruskalMST();
        } catch (UnsupportedOperationException e) {
            kruskalDirectedRejected = true;
        }
        assertTrue(kruskalDirectedRejected, "Graph: kruskalMST rejects directed graph");

        // Dijkstra must reject negative weight
        Graph negGraph = new Graph(3, true);
        negGraph.addEdge(0, 1, -2);
        boolean negRejected = false;
        try {
            negGraph.dijkstra(0);
        } catch (IllegalArgumentException e) {
            negRejected = true;
        }
        assertTrue(negRejected, "Graph: dijkstra rejects negative edge weight");
    }

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("   ALGODAT-LIB UNIT TEST RUNNER");
        System.out.println("========================================");

        testLinkedList();
        testStackAndApps();
        testQueue();
        testSorting();
        testSearching();
        testTrees();
        testGraph();

        int total = passed + failed;
        System.out.println("\n========================================");
        System.out.printf("TOTAL: %d/%d PASSED (%d FAILED)%n", passed, total, failed);
        System.out.println("========================================");

        if (failed > 0) {
            System.exit(1);
        }
    }
}
