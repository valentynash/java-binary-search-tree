import java.util.Stack;

public class BinarySearchTreeWithDups<T extends Comparable<? super T>>
        extends BinarySearchTree<T> {

    public BinarySearchTreeWithDups() {
        super();
    }

    public BinarySearchTreeWithDups(T rootEntry) {
        super(rootEntry);
    }

    /**
     * Adds a value to the tree.
     *
     * Duplicate values are stored in the left subtree.
     */
    @Override
    public boolean add(T entry) {

        if (isEmpty()) {
            return super.add(entry);
        }

        return addEntryIterative(entry);
    }

    private boolean addEntryIterative(T entry) {

        BinaryNode<T> current = root;

        while (true) {

            int comparison =
                    entry.compareTo(current.getData());

            if (comparison <= 0) {

                if (current.hasLeftChild()) {
                    current = current.getLeftChild();
                } else {
                    current.setLeftChild(
                            new BinaryNode<>(entry)
                    );
                    return true;
                }

            } else {

                if (current.hasRightChild()) {
                    current = current.getRightChild();
                } else {
                    current.setRightChild(
                            new BinaryNode<>(entry)
                    );
                    return true;
                }
            }
        }
    }

    /**
     * Counts occurrences of a target value.
     *
     * Because duplicate values are always stored on the left,
     * the search only needs to follow one path through the tree.
     */
    public int countIterative(T target) {

        int count = 0;
        BinaryNode<T> current = root;

        while (current != null) {

            int comparison =
                    target.compareTo(current.getData());

            if (comparison == 0) {
                count++;
                current = current.getLeftChild();

            } else if (comparison < 0) {
                current = current.getLeftChild();

            } else {
                current = current.getRightChild();
            }
        }

        return count;
    }

    /**
     * Counts values greater than the target using recursion.
     */
    public int countGreaterRecursive(T target) {
        return countGreaterRecursive(root, target);
    }

    private int countGreaterRecursive(
            BinaryNode<T> node,
            T target) {

        if (node == null) {
            return 0;
        }

        int comparison =
                node.getData().compareTo(target);

        if (comparison <= 0) {
            // Left subtree cannot contain values greater
            // than the current node.
            return countGreaterRecursive(
                    node.getRightChild(),
                    target
            );
        }

        return 1
                + countGreaterRecursive(
                node.getLeftChild(),
                target
        )
                + countGreaterRecursive(
                node.getRightChild(),
                target
        );
    }

    /**
     * Counts values greater than the target using a stack.
     */
    public int countGreaterIterative(T target) {

        if (root == null) {
            return 0;
        }

        int count = 0;

        Stack<BinaryNode<T>> stack = new Stack<>();
        stack.push(root);

        while (!stack.isEmpty()) {

            BinaryNode<T> current = stack.pop();

            int comparison =
                    current.getData().compareTo(target);

            if (comparison > 0) {

                count++;

                if (current.hasLeftChild()) {
                    stack.push(current.getLeftChild());
                }

                if (current.hasRightChild()) {
                    stack.push(current.getRightChild());
                }

            } else {

                // Left subtree cannot contain values
                // greater than the target.
                if (current.hasRightChild()) {
                    stack.push(current.getRightChild());
                }
            }
        }

        return count;
    }

    /**
     * Counts distinct values stored in the tree.
     *
     * Inorder traversal produces sorted values, so duplicates
     * appear next to each other.
     */
    public int countUniqueValues() {

        if (root == null) {
            return 0;
        }

        java.util.Iterator<T> iterator =
                getInorderIterator();

        int uniqueCount = 0;
        T previous = null;

        while (iterator.hasNext()) {

            T current = iterator.next();

            if (previous == null ||
                    !current.equals(previous)) {

                uniqueCount++;
            }

            previous = current;
        }

        return uniqueCount;
    }
}
