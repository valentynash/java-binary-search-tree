public class BinarySearchTree<T extends Comparable<? super T>>
        extends BinaryTree<T> {

    public BinarySearchTree() {
        super();
    }

    public BinarySearchTree(T rootEntry) {
        super(rootEntry);
    }

    /**
     * Searches for an entry in the tree.
     *
     * @return the stored value if found, otherwise null
     */
    public T getEntry(T entry) {
        return findEntry(root, entry);
    }

    private T findEntry(
            BinaryNode<T> currentNode,
            T entry) {

        if (currentNode == null) {
            return null;
        }

        int comparison = entry.compareTo(currentNode.getData());

        if (comparison == 0) {
            return currentNode.getData();
        }

        if (comparison < 0) {
            return findEntry(currentNode.getLeftChild(), entry);
        }

        return findEntry(currentNode.getRightChild(), entry);
    }

    public boolean contains(T entry) {
        return getEntry(entry) != null;
    }

    /**
     * Adds a value to the BST.
     *
     * Duplicate values are not allowed.
     */
    public boolean add(T entry) {

        if (isEmpty()) {
            root = new BinaryNode<>(entry);
            return true;
        }

        return addEntry(root, entry);
    }

    private boolean addEntry(
            BinaryNode<T> currentNode,
            T entry) {

        int comparison = entry.compareTo(currentNode.getData());

        if (comparison == 0) {
            return false;
        }

        if (comparison < 0) {

            if (currentNode.hasLeftChild()) {
                return addEntry(currentNode.getLeftChild(), entry);
            }

            currentNode.setLeftChild(new BinaryNode<>(entry));
            return true;
        }

        if (currentNode.hasRightChild()) {
            return addEntry(currentNode.getRightChild(), entry);
        }

        currentNode.setRightChild(new BinaryNode<>(entry));
        return true;
    }

    /**
     * Removes an entry from the tree.
     *
     * @return the removed value, or null if the value was not found
     */
    public T remove(T entry) {

        ReturnObject removed = new ReturnObject();

        root = removeEntry(root, entry, removed);

        return removed.get();
    }

    private BinaryNode<T> removeEntry(
            BinaryNode<T> currentNode,
            T entry,
            ReturnObject removed) {

        if (currentNode == null) {
            return null;
        }

        int comparison = entry.compareTo(currentNode.getData());

        if (comparison == 0) {
            removed.set(currentNode.getData());
            return removeRoot(currentNode);
        }

        if (comparison < 0) {
            currentNode.setLeftChild(
                    removeEntry(
                            currentNode.getLeftChild(),
                            entry,
                            removed
                    )
            );
        } else {
            currentNode.setRightChild(
                    removeEntry(
                            currentNode.getRightChild(),
                            entry,
                            removed
                    )
            );
        }

        return currentNode;
    }

    private BinaryNode<T> removeRoot(BinaryNode<T> node) {

        // Two children
        if (node.hasLeftChild() && node.hasRightChild()) {

            BinaryNode<T> predecessor =
                    findLargest(node.getLeftChild());

            node.setData(predecessor.getData());

            node.setLeftChild(
                    removeLargest(node.getLeftChild())
            );

            return node;
        }

        // Right child
        if (node.hasRightChild()) {
            return node.getRightChild();
        }

        // Left child
        if (node.hasLeftChild()) {
            return node.getLeftChild();
        }

        // Leaf
        return null;
    }

    private BinaryNode<T> findLargest(BinaryNode<T> node) {

        if (node.hasRightChild()) {
            return findLargest(node.getRightChild());
        }

        return node;
    }

    private BinaryNode<T> removeLargest(BinaryNode<T> node) {

        if (node.hasRightChild()) {
            node.setRightChild(
                    removeLargest(node.getRightChild())
            );

            return node;
        }

        return node.getLeftChild();
    }

    private class ReturnObject {

        private T value;

        public T get() {
            return value;
        }

        public void set(T value) {
            this.value = value;
        }
    }
}
