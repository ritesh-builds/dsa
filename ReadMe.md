# Again-DSA

A Java practice repository for data structures, algorithms, and core Java concepts. The examples are organized by topic under `src/`; most files contain a standalone exercise or demonstration.

## Topics and examples

### Arrays — `src/Arrays`

Array basics and common operations: searching, reversing, rotating, sorting, finding minimum/maximum and second maximum values, duplicate detection, two sum, and passing arrays to methods.

### Sorting — `src/sorting`

Bubble, insertion, selection, and merge sort; merging sorted arrays; finding common elements, missing numbers, kth smallest elements, moving zeroes, and two sum.

### Searching — `src/search`

Binary search, first occurrence, matrix search, kth missing element, and arrange coins.

### Linked lists — `src/linkedList`

Singly and doubly linked list examples, display and implementation, reverse, middle node, kth node from the end, and list intersection.

### Stacks — `src/stack`

Stack examples and implementation, balanced brackets, next greater element, baseball game scoring, and removing nodes from a linked list.

### Binary trees and heaps — `src/BinaryTrees`, `src/Heap`

Tree implementation and heap exercises, including min-heap implementation, checking heap properties, priority queues and comparators, top-k frequent elements, kth smallest elements, median of a data stream, k closest points, nearly sorted arrays, and minimum-cost ropes.

### Maps and sets — `src/maps_and_sets`

Map and set demonstrations and problems involving two sum, anagrams, subsets, distinct elements, equal pairs, character frequency, longest unique substring, missing elements, tree views, and burning trees.

### Graphs — `src/garphs`

Graph traversal and problems covering depth-first search, connected components/provinces, islands, keys and rooms, paths, cycle detection, bipartite graphs, and Dijkstra's algorithm. The `topologicalSorting` folder includes DFS and BFS topological sorts, course scheduling, and eventual safe nodes. The source folder is spelled `garphs` in this repository.

### Recursion — `src/recursion`

Recursion fundamentals and problems: searching and processing arrays, Fibonacci and GCD, powers, sorting, subsets and permutations, paths and mazes, coin change, knapsack, climbing stairs, house robber, jump game, and Tower of Hanoi.

### Dynamic programming — `src/dynamicProgramming`

Tabulation and space-optimized solutions for paths, Fibonacci, climbing stairs, house robber, friends pairing, knapsack, minimum path sum, unique paths, and counting squares.

### Strings — `src/strings`

String basics and string-as-data-type examples.

### Multithreading — `src/Multithreading`, `src/threading`

Numbered Java threading and multithreading demonstrations.

### Memory — `src/memory`

Small examples using `Student` and a `Main` class.

## Running an example

This is a source collection rather than a single application. Open it as a Java project with `src` as the source root, then run the class containing the example's `main` method. For example, `src/Main.java` contains a simple `Main` program.

From a terminal with a JDK installed, compile and run that default-package example from the repository root:

```sh
javac -d out src/Main.java
java -cp out Main
```

Other files may declare packages matching their folders. Compile and run those examples using their package-qualified class names and the appropriate source files.

## Notes

- Class names describe the exercise; many files are independent examples and are not wired into a common test runner.
- `Ques.txt` contains additional practice notes/questions.
