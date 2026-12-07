public class LevelOrder {
    private BinaryNode root;

    public BinaryNode buildTree() {
        BinaryNode[] daftar = new BinaryNode[26];
        for (int i = 0; i < 26; i++) {
            char huruf = (char) ('A' + i);
            daftar[i] = new BinaryNode(huruf);
        }
        for (int i = 0; i < 26; i++) {
            int kiri = 2 * i + 1;
            int kanan = 2 * i + 2;
            if (kiri < 26) {
                daftar[i].setLeft(daftar[kiri]);
            }
            if (kanan < 26) {
                daftar[i].setRight(daftar[kanan]);
            }
        }
        this.root = daftar[0];
        return this.root;
    }

    public void levelOrder() {
        if (this.root == null) {
            buildTree();
        }
        MyQueue antrean = new MyQueue();
        antrean.enqueue(this.root);
        while (!antrean.isEmpty()) {
            BinaryNode bantu = antrean.dequeue();
            if (bantu != null) {
                System.out.print(bantu.getElem() + " ");
                if (bantu.getLeft() != null) {
                    antrean.enqueue(bantu.getLeft());
                }
                if (bantu.getRight() != null) {
                    antrean.enqueue(bantu.getRight());
                }
            }
        }
        System.out.println();
    }
}
