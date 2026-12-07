public class PostOrder {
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

    public void traverse(BinaryNode node) {
        if (node != null) {
            traverse(node.getLeft());
            traverse(node.getRight());
            System.out.print(node.getElem() + " ");
        }
    }

    public void postOrder() {
        if (this.root == null) {
            buildTree();
        }
        traverse(this.root);
        System.out.println();
    }
}
