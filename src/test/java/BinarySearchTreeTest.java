import org.junit.jupiter.api.Test;

import java.util.Iterator;

import static org.junit.jupiter.api.Assertions.*;

class BinarySearchTreeTest {

    @Test
    void shouldAddAndSearchValues() {
        BinarySearchTreeWithDups<Integer> tree =
                new BinarySearchTreeWithDups<>();

        tree.add(50);
        tree.add(30);
        tree.add(70);
        tree.add(20);
        tree.add(40);

        assertTrue(tree.contains(50));
        assertTrue(tree.contains(30));
        assertTrue(tree.contains(70));
        assertFalse(tree.contains(100));
    }

    @Test
    void shouldAllowDuplicateValues() {
        BinarySearchTreeWithDups<Integer> tree =
                new BinarySearchTreeWithDups<>();

        tree.add(50);
        tree.add(50);
        tree.add(50);

        assertEquals(3, tree.countIterative(50));
    }

    @Test
    void shouldReturnValuesInSortedOrder() {
        BinarySearchTreeWithDups<Integer> tree =
                new BinarySearchTreeWithDups<>();

        int[] values = {
                50, 30, 70, 20, 40,
                60, 80, 30, 70, 50
        };

        for (int value : values) {
            tree.add(value);
        }

        Iterator<Integer> iterator = tree.getInorderIterator();

        int[] expected = {
                20, 30, 30, 40, 50,
                50, 60, 70, 70, 80
        };

        for (int value : expected) {
            assertTrue(iterator.hasNext());
            assertEquals(value, iterator.next());
        }

        assertFalse(iterator.hasNext());
    }

    @Test
    void shouldCountValuesGreaterThanTarget() {
        BinarySearchTreeWithDups<Integer> tree =
                new BinarySearchTreeWithDups<>();

        int[] values = {
                50, 30, 70, 20, 40,
                60, 80, 30, 70, 50
        };

        for (int value : values) {
            tree.add(value);
        }

        assertEquals(4, tree.countGreaterIterative(50));
        assertEquals(4, tree.countGreaterRecursive(50));
    }

    @Test
    void shouldCountUniqueValues() {
        BinarySearchTreeWithDups<Integer> tree =
                new BinarySearchTreeWithDups<>();

        int[] values = {
                50, 30, 70, 20, 40,
                60, 80, 30, 70, 50
        };

        for (int value : values) {
            tree.add(value);
        }

        assertEquals(7, tree.countUniqueValues());
    }

    @Test
    void shouldReturnCorrectNumberOfNodes() {
        BinarySearchTreeWithDups<Integer> tree =
                new BinarySearchTreeWithDups<>();

        int[] values = {
                50, 30, 70, 20, 40,
                60, 80, 30, 70, 50
        };

        for (int value : values) {
            tree.add(value);
        }

        assertEquals(10, tree.getNumberOfNodes());
    }

    @Test
    void shouldRemoveValue() {
        BinarySearchTreeWithDups<Integer> tree =
                new BinarySearchTreeWithDups<>();

        tree.add(50);
        tree.add(30);
        tree.add(70);
        tree.add(20);
        tree.add(40);

        Integer removed = tree.remove(30);

        assertEquals(30, removed);
        assertFalse(tree.contains(30));
        assertEquals(4, tree.getNumberOfNodes());
    }

    @Test
    void shouldReturnNullWhenRemovingMissingValue() {
        BinarySearchTreeWithDups<Integer> tree =
                new BinarySearchTreeWithDups<>();

        tree.add(50);
        tree.add(30);
        tree.add(70);

        Integer removed = tree.remove(100);

        assertNull(removed);
        assertEquals(3, tree.getNumberOfNodes());
    }

    @Test
    void shouldHandleEmptyTree() {
        BinarySearchTreeWithDups<Integer> tree =
                new BinarySearchTreeWithDups<>();

        assertTrue(tree.isEmpty());
        assertEquals(0, tree.getNumberOfNodes());
        assertEquals(0, tree.getHeight());
        assertFalse(tree.contains(50));
        assertEquals(0, tree.countIterative(50));
        assertEquals(0, tree.countGreaterIterative(50));
        assertEquals(0, tree.countUniqueValues());
    }
}
