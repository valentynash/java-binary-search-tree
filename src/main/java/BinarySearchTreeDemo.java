import java.util.Iterator;

public class BinarySearchTreeDemo {

    public static void main(String[] args) {

        BinarySearchTreeWithDups<Integer> tree =
                new BinarySearchTreeWithDups<>();

        int[] values = {
                50, 30, 70, 20, 40,
                60, 80, 30, 70, 50
        };

        for (int value : values) {
            tree.add(value);
        }

        System.out.println("Binary Search Tree Demo");
        System.out.println("-----------------------");

        System.out.println("Number of nodes: "
                + tree.getNumberOfNodes());

        System.out.println("Tree height: "
                + tree.getHeight());

        System.out.println("Contains 40: "
                + tree.contains(40));

        System.out.println("Contains 100: "
                + tree.contains(100));

        System.out.println("Count of 50: "
                + tree.countIterative(50));

        System.out.println("Values greater than 50: "
                + tree.countGreaterIterative(50));

        System.out.println("Unique values: "
                + tree.countUniqueValues());

        System.out.print("Inorder traversal: ");

        Iterator<Integer> iterator =
                tree.getInorderIterator();

        while (iterator.hasNext()) {
            System.out.print(iterator.next() + " ");
        }

        System.out.println();

        System.out.print("Preorder traversal: ");
        tree.recursivePreorderTraverse();

        System.out.print("Postorder traversal: ");
        tree.recursivePostorderTraverse();

        System.out.println("Removing 50...");

        Integer removed = tree.remove(50);

        System.out.println("Removed: " + removed);

        System.out.println("Count of 50 after removal: "
                + tree.countIterative(50));
    }
}
