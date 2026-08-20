import java.util.Iterator;
import java.util.LinkedList;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.Stack;

public class BinaryTree<T> {

    protected BinaryNode<T> root;

    public BinaryTree() {
        root = null;
    }

    public BinaryTree(T rootData) {
        root = new BinaryNode<>(rootData);
    }

    public BinaryTree(
            T rootData,
            BinaryTree<T> leftTree,
            BinaryTree<T> rightTree) {

        root = new BinaryNode<>(rootData);

        if (leftTree != null && !leftTree.isEmpty()) {
            root.setLeftChild(leftTree.root);
        }

        if (rightTree != null && !rightTree.isEmpty()) {
            root.setRightChild(rightTree.root);
        }
    }

    public T getRootData() {
        return isEmpty() ? null : root.getData();
    }

    public boolean isEmpty() {
        return root == null;
    }

    public int getHeight() {
        return root == null ? 0 : root.getHeight();
    }

    public int getLeftHeight() {
        if (root == null || !root.hasLeftChild()) {
            return 0;
        }

        return root.getLeftChild().getHeight();
    }

    public int getRightHeight() {
        if (root == null || !root.hasRightChild()) {
            return 0;
        }

        return root.getRightChild().getHeight();
    }

    public int getNumberOfNodes() {
        return root == null ? 0 : root.getNumberOfNodes();
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof BinaryTree<?>)) {
            return false;
        }

        BinaryTree<?> otherTree = (BinaryTree<?>) obj;

        return equalsRecursive(root, otherTree.root);
    }

    private boolean equalsRecursive(
            BinaryNode<T> node1,
            BinaryNode<?> node2) {

        if (node1 == null && node2 == null) {
            return true;
        }

        if (node1 == null || node2 == null) {
            return false;
        }

        if (!node1.getData().equals(node2.getData())) {
            return false;
        }

        return equalsRecursive(
                node1.getLeftChild(),
                node2.getLeftChild()
        ) && equalsRecursive(
                node1.getRightChild(),
                node2.getRightChild()
        );
    }

    // ---------------------------------------------------------
    // Preorder traversal
    // ---------------------------------------------------------

    public void iterativePreorderTraverse() {
        Stack<BinaryNode<T>> stack = new Stack<>();

        if (root != null) {
            stack.push(root);
        }

        while (!stack.isEmpty()) {
            BinaryNode<T> current = stack.pop();

            if (current.hasRightChild()) {
                stack.push(current.getRightChild());
            }

            if (current.hasLeftChild()) {
                stack.push(current.getLeftChild());
            }

            System.out.print(current.getData() + " ");
        }

        System.out.println();
    }

    public void recursivePreorderTraverse() {
        recursivePreorderTraverse(root);
        System.out.println();
    }

    private void recursivePreorderTraverse(BinaryNode<T> node) {
        if (node == null) {
            return;
        }

        System.out.print(node.getData() + " ");

        recursivePreorderTraverse(node.getLeftChild());
        recursivePreorderTraverse(node.getRightChild());
    }

    public Iterator<T> getPreorderIterator() {
        return new PreorderIterator();
    }

    private class PreorderIterator implements Iterator<T> {

        private final Stack<BinaryNode<T>> stack = new Stack<>();

        private PreorderIterator() {
            if (root != null) {
                stack.push(root);
            }
        }

        @Override
        public boolean hasNext() {
            return !stack.isEmpty();
        }

        @Override
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }

            BinaryNode<T> current = stack.pop();

            if (current.hasRightChild()) {
                stack.push(current.getRightChild());
            }

            if (current.hasLeftChild()) {
                stack.push(current.getLeftChild());
            }

            return current.getData();
        }

        @Override
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    // ---------------------------------------------------------
    // Inorder traversal
    // ---------------------------------------------------------

    public void iterativeInorderTraverse() {
        Stack<BinaryNode<T>> stack = new Stack<>();
        BinaryNode<T> current = root;

        while (!stack.isEmpty() || current != null) {

            while (current != null) {
                stack.push(current);
                current = current.getLeftChild();
            }

            current = stack.pop();

            System.out.print(current.getData() + " ");

            current = current.getRightChild();
        }

        System.out.println();
    }

    public void recursiveInorderTraverse() {
        recursiveInorderTraverse(root);
        System.out.println();
    }

    private void recursiveInorderTraverse(BinaryNode<T> node) {
        if (node == null) {
            return;
        }

        recursiveInorderTraverse(node.getLeftChild());

        System.out.print(node.getData() + " ");

        recursiveInorderTraverse(node.getRightChild());
    }

    public Iterator<T> getInorderIterator() {
        return new InorderIterator();
    }

    private class InorderIterator implements Iterator<T> {

        private final Stack<BinaryNode<T>> stack = new Stack<>();
        private BinaryNode<T> current = root;

        @Override
        public boolean hasNext() {
            return !stack.isEmpty() || current != null;
        }

        @Override
        public T next() {
            while (current != null) {
                stack.push(current);
                current = current.getLeftChild();
            }

            if (stack.isEmpty()) {
                throw new NoSuchElementException();
            }

            BinaryNode<T> nextNode = stack.pop();

            current = nextNode.getRightChild();

            return nextNode.getData();
        }

        @Override
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    // ---------------------------------------------------------
    // Postorder traversal
    // ---------------------------------------------------------

    public void recursivePostorderTraverse() {
        recursivePostorderTraverse(root);
        System.out.println();
    }

    private void recursivePostorderTraverse(BinaryNode<T> node) {
        if (node == null) {
            return;
        }

        recursivePostorderTraverse(node.getLeftChild());
        recursivePostorderTraverse(node.getRightChild());

        System.out.print(node.getData() + " ");
    }

    public Iterator<T> getPostorderIterator() {
        return new PostorderIterator();
    }

    private class PostorderIterator implements Iterator<T> {

        private final Stack<BinaryNode<T>> stack = new Stack<>();
        private BinaryNode<T> current = root;

        @Override
        public boolean hasNext() {
            return !stack.isEmpty() || current != null;
        }

        @Override
        public T next() {

            while (current != null) {
                stack.push(current);

                if (current.hasLeftChild()) {
                    current = current.getLeftChild();
                } else {
                    current = current.getRightChild();
                }
            }

            if (stack.isEmpty()) {
                throw new NoSuchElementException();
            }

            BinaryNode<T> nextNode = stack.pop();

            if (!stack.isEmpty()) {
                BinaryNode<T> parent = stack.peek();

                if (nextNode == parent.getLeftChild()) {
                    current = parent.getRightChild();
                }
            }

            return nextNode.getData();
        }

        @Override
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    // ---------------------------------------------------------
    // Level-order traversal
    // ---------------------------------------------------------

    public Iterator<T> getLevelOrderIterator() {
        return new LevelOrderIterator();
    }

    private class LevelOrderIterator implements Iterator<T> {

        private final Queue<BinaryNode<T>> queue = new LinkedList<>();

        private LevelOrderIterator() {
            if (root != null) {
                queue.add(root);
            }
        }

        @Override
        public boolean hasNext() {
            return !queue.isEmpty();
        }

        @Override
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }

            BinaryNode<T> current = queue.remove();

            if (current.hasLeftChild()) {
                queue.add(current.getLeftChild());
            }

            if (current.hasRightChild()) {
                queue.add(current.getRightChild());
            }

            return current.getData();
        }

        @Override
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }
}
