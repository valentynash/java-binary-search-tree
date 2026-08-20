# Java Binary Search Tree


A Java implementation of a Binary Search Tree (BST) with support for
duplicate values, searching, insertion, deletion, tree traversal,
and basic tree statistics.


The project demonstrates fundamental data structures and algorithms in Java,
including object-oriented programming, generics, recursion, iteration,
stacks, queues, iterators, and algorithmic complexity.


## Features


- Generic binary tree implementation
- Binary Search Tree implementation
- Support for duplicate values
- Search and membership operations
- Insert operations
- Remove operations
- Recursive tree operations
- Iterative tree operations
- Preorder traversal
- Inorder traversal
- Postorder traversal
- Level-order traversal
- Count occurrences of a value
- Count values greater than a target
- Count unique values
- Calculate tree height
- Count tree nodes
- Java `Iterator` implementations
- JUnit 5 unit tests
- Maven project configuration


## Project Structure


```text
java-binary-search-tree/
│
├── .gitignore
├── pom.xml
├── README.md
│
└── src/
    ├── main/
    │   └── java/
    │       ├── BinaryNode.java
    │       ├── BinaryTree.java
    │       ├── BinarySearchTree.java
    │       ├── BinarySearchTreeWithDups.java
    │       └── BinarySearchTreeDemo.java
    │
    └── test/
        └── java/
            └── BinarySearchTreeTest.java


Data Structure

A Binary Search Tree stores values according to their ordering.

For the standard BinarySearchTree implementation:

Values smaller than a node are stored in the left subtree.
Values greater than a node are stored in the right subtree.
Duplicate values are not inserted.

The BinarySearchTreeWithDups implementation extends the BST
and allows duplicate values.

For duplicate values:

Values smaller than or equal to a node are stored in the left subtree.
Values greater than a node are stored in the right subtree.

Because of this ordering, an inorder traversal produces values
in sorted order.

Example

The demo creates a tree using the following values:

50, 30, 70, 20, 40, 60, 80, 30, 70, 50

The resulting tree contains 10 nodes and 7 unique values.

Example output:

Binary Search Tree Demo
-----------------------
Number of nodes: 10
Tree height: 4
Contains 40: true
Contains 100: false
Count of 50: 2
Values greater than 50: 4
Unique values: 7
Inorder traversal: 20 30 30 40 50 50 60 70 70 80
Preorder traversal: 50 30 20 30 40 50 70 60 70 80
Postorder traversal: 30 20 50 40 30 70 60 80 70 50
Removing 50...
Removed: 50
Count of 50 after removal: 1
Tree Traversals

The project implements several standard tree traversal strategies.

Inorder
Left → Root → Right

For a Binary Search Tree, inorder traversal produces values in sorted order.

Example:

20 30 30 40 50 50 60 70 70 80
Preorder
Root → Left → Right

Preorder traversal is useful for representing the structure of a tree.

Postorder
Left → Right → Root

Postorder traversal is commonly used when processing or deleting
tree structures.

Level-order

Level-order traversal processes nodes level by level using a queue.

Root
↓
Next level
↓
Next level
Searching

The Binary Search Tree property allows the search operation to
eliminate half of the possible subtree in a balanced tree.

For a target value:

If the target equals the current node, the value is found.
If the target is smaller, the search continues in the left subtree.
If the target is greater, the search continues in the right subtree.
Duplicate Values

The BinarySearchTreeWithDups class allows duplicate values.

Duplicates are consistently inserted into the left subtree.

For example, inserting:

50, 30, 50, 70, 50

allows the tree to contain multiple occurrences of 50.

The project provides methods for counting duplicate values:

countIterative(target)

and counting unique values:

countUniqueValues()
Removal

The Binary Search Tree supports removing nodes with different structures.

The removal operation handles:

Removing a leaf node
Removing a node with only a left child
Removing a node with only a right child
Removing a node with two children

When removing a node with two children, the implementation
uses the largest value from the left subtree to replace the
removed node's value.

Complexity

For a reasonably balanced Binary Search Tree:

Operation	    Average      	Worst Case
Search	        O(log n)	    O(n)
Insert	        O(log n)	    O(n)
Remove	        O(log n)	    O(n)
Traversal	        O(n)	    O(n)
Count Nodes	        O(n)        O(n)
Count Unique Values	O(n)	    O(n)

The worst-case complexity occurs when the tree becomes highly
unbalanced and behaves similarly to a linked list.

For example:

10
  \
   20
     \
      30
        \
         40
           \
            50

In this situation, searching for a value may require visiting
many nodes.

Technologies
Java 23
Maven
JUnit 5
Object-Oriented Programming
Generics
Recursion
Iteration
Stack
Queue
Iterator
Binary Search Tree
Testing

The project uses JUnit 5 for unit testing.

The test suite covers:

Adding and searching values
Duplicate values
Inorder traversal
Counting values greater than a target
Counting unique values
Counting nodes
Removing values
Removing missing values
Empty tree behavior

The project currently contains 9 automated unit tests.

All tests pass successfully.

How to Run
Requirements
Java 23 or later
Maven
IntelliJ IDEA or another Java IDE
Clone the Repository
git clone https://github.com/valentynash/java-binary-search-tree.git

Open the Project

Open the project in IntelliJ IDEA and make sure Java 23
is configured as the project SDK.

Maven will automatically download the required dependencies.

Run the Demo

Run:

BinarySearchTreeDemo

from IntelliJ IDEA.

Run the Tests

Run all tests with Maven:

mvn clean test

A successful build should finish with:

BUILD SUCCESS
Design Highlights

The project focuses on several important Java programming concepts.

Generics

The tree classes use Java generics so that the same data structure
can work with different comparable data types.

For example:

BinarySearchTree<Integer>

or:

BinarySearchTree<String>
Comparable

The Binary Search Tree requires elements to be comparable:

T extends Comparable<? super T>

This allows the tree to determine whether a value belongs in the
left or right subtree.

Recursion

Recursion is used for several tree operations, including:

Searching
Calculating height
Counting nodes
Tree traversal
Removing nodes
Finding the largest node
Iteration

Several operations are implemented iteratively using:

Stack
Queue
Loops

This demonstrates alternative approaches to recursive tree algorithms.

Iterators

The project provides Java Iterator<T> implementations for:

Preorder traversal
Inorder traversal
Postorder traversal
Level-order traversal

This allows tree data to be processed using the standard Java
Iterator interface.

## Learning Goals

This project was developed to strengthen understanding of:

- Binary Search Trees
- Data structures
- Algorithms
- Recursion
- Iteration
- Generics
- Java collections
- Iterators
- Algorithmic complexity
- Unit testing
- Maven project structure
- Object-oriented programming

The project also demonstrates how the structure of a Binary Search Tree
affects the performance of common operations.

## Future Improvements

Possible future improvements include:

- Add a self-balancing tree implementation such as an AVL Tree
- Add additional search operations
- Improve tree visualization
- Add performance benchmarks
- Add parameterized JUnit tests
- Add packages for better project organization
- Add continuous integration with GitHub Actions
