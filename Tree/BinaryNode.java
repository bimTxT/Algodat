public class BinaryNode {
    private Object element;
    private BinaryNode left;
    private BinaryNode right;

    public BinaryNode(Object element) {
        this.element = element;
        this.left = null;
        this.right = null;
    }

    public Object getElem() {
        return this.element;
    }

    public void setElem(Object element) {
        this.element = element;
    }

    public BinaryNode getLeft() {
        return this.left;
    }

    public void setLeft(BinaryNode left) {
        this.left = left;
    }

    public BinaryNode getRight() {
        return this.right;
    }

    public void setRight(BinaryNode right) {
        this.right = right;
    }
}
