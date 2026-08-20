public class BinaryNode<T> {

    private T data;
    private BinaryNode<T> leftChild;
    private BinaryNode<T> rightChild;

    public BinaryNode(T data) {
        this(data, null, null);
    }

    public BinaryNode(T data, BinaryNode<T> leftChild, BinaryNode<T> rightChild) {
        this.data = data;
        this.leftChild = leftChild;
        this.rightChild = rightChild;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public BinaryNode<T> getLeftChild() {
        return leftChild;
    }

    public void setLeftChild(BinaryNode<T> leftChild) {
        this.leftChild = leftChild;
    }

    public boolean hasLeftChild() {
        return leftChild != null;
    }

    public BinaryNode<T> getRightChild() {
        return rightChild;
    }

    public void setRightChild(BinaryNode<T> rightChild) {
        this.rightChild = rightChild;
    }

    public boolean hasRightChild() {
        return rightChild != null;
    }

    public boolean isLeaf() {
        return leftChild == null && rightChild == null;
    }

    public int getNumberOfNodes() {
        int leftNodes = leftChild == null ? 0 : leftChild.getNumberOfNodes();
        int rightNodes = rightChild == null ? 0 : rightChild.getNumberOfNodes();

        return 1 + leftNodes + rightNodes;
    }

    /**
     * Calculates the height of the subtree rooted at this node.
     * A single-node tree has height 1.
     */
    public int getHeight() {
        return getHeight(this);
    }

    private int getHeight(BinaryNode<T> node) {
        if (node == null) {
            return 0;
        }

        return 1 + Math.max(
                getHeight(node.leftChild),
                getHeight(node.rightChild)
        );
    }
}
