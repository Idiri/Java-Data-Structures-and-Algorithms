# Data Structures & Algorithms — Java

A structured implementation of core DSA concepts in Java. Each implementation is written from scratch — no built-in collection classes used where the point is to build the structure itself. Every class includes Big O analysis for time and space complexity.

---

## Coverage

| Category | Topics |
|---|---|
| **Data Structures** | Array, Singly Linked List, Doubly Linked List, Stack, Queue, HashMap, Binary Tree, Binary Search Tree, Min Heap, Graph |
| **Sorting** | Bubble, Selection, Insertion, Merge, Quick |
| **Searching** | Linear Search, Binary Search |
| **Tree Traversals** | Inorder, Preorder, Postorder, Level-order (BFS) |
| **Graph Algorithms** | BFS, DFS |
| **Concepts** | Recursion, Big O (time + space), Iterative vs Recursive tradeoffs |

---

## Data Structures

### Linked List

A dynamic linear structure where each node holds data and a pointer to the next node. No fixed size, unlike arrays — but no O(1) random access either.

```
Head → [10] → [20] → [30] → null
```

| Operation | Time Complexity |
|---|---|
| Insert at head | O(1) |
| Insert at tail | O(n) |
| Search | O(n) |
| Delete | O(n) |

**Files:** `linkedlist/Node.java`, `linkedlist/SinglyLinkedList.java`, `linkedlist/DoublyLinkedList.java`

---

### Stack

LIFO structure. Implemented twice — once over an array, once over a linked list — to demonstrate the tradeoffs (array: cache-friendly, fixed size; linked list: dynamic, pointer overhead).

| Operation | Time Complexity |
|---|---|
| Push | O(1) |
| Pop | O(1) |
| Peek | O(1) |

**Files:** `stack/ArrayStack.java`, `stack/LinkedStack.java`

---

### Queue

FIFO structure. Standard queue and a circular queue implementation to demonstrate how to avoid wasted space in array-backed queues.

| Operation | Time Complexity |
|---|---|
| Enqueue | O(1) |
| Dequeue | O(1) |
| Peek | O(1) |

**Files:** `queue/LinkedQueue.java`, `queue/CircularQueue.java`

---

### HashMap

Custom hash map with separate chaining for collision resolution. Demonstrates how `hashCode()`, buckets, and load factor work under the hood — what Java's `HashMap` is doing internally.

| Operation | Average | Worst Case |
|---|---|---|
| Put | O(1) | O(n) |
| Get | O(1) | O(n) |
| Remove | O(1) | O(n) |

**Files:** `hashmap/Entry.java`, `hashmap/HashMap.java`

---

### Binary Search Tree

A BST where each node's left subtree contains only values less than the node, and right only greater. Supports insert, search, delete, and all four traversals.

```
        8
       / \
      3   10
     / \    \
    1   6    14
```

| Operation | Average | Worst Case (unbalanced) |
|---|---|---|
| Insert | O(log n) | O(n) |
| Search | O(log n) | O(n) |
| Delete | O(log n) | O(n) |

**Files:** `tree/TreeNode.java`, `tree/BinarySearchTree.java`

---

### Min Heap

A complete binary tree where each parent is smaller than its children. Core use case: priority queues. Implemented with an array — index math replaces pointers.

```
        1
       / \
      3   5
     / \
    7   8
```

Parent of index i → `(i - 1) / 2`
Left child → `2i + 1`
Right child → `2i + 2`

| Operation | Time Complexity |
|---|---|
| Insert | O(log n) |
| Extract min | O(log n) |
| Peek min | O(1) |

**Files:** `heap/MinHeap.java`

---

### Graph

Undirected and directed graph implemented with an adjacency list. Includes BFS and DFS traversal from a given source node.

```
0 → [1, 2]
1 → [0, 3]
2 → [0, 4]
```

| Operation | Time Complexity |
|---|---|
| Add vertex | O(1) |
| Add edge | O(1) |
| BFS / DFS | O(V + E) |

**Files:** `graph/Graph.java`, `graph/BFS.java`, `graph/DFS.java`

---

## Sorting Algorithms

| Algorithm | Best | Average | Worst | Space | Stable |
|---|---|---|---|---|---|
| Bubble Sort | O(n) | O(n²) | O(n²) | O(1) | ✅ |
| Selection Sort | O(n²) | O(n²) | O(n²) | O(1) | ❌ |
| Insertion Sort | O(n) | O(n²) | O(n²) | O(1) | ✅ |
| Merge Sort | O(n log n) | O(n log n) | O(n log n) | O(n) | ✅ |
| Quick Sort | O(n log n) | O(n log n) | O(n²) | O(log n) | ❌ |

**Files:** `sorting/BubbleSort.java`, `sorting/SelectionSort.java`, `sorting/InsertionSort.java`, `sorting/MergeSort.java`, `sorting/QuickSort.java`

---

## Searching Algorithms

| Algorithm | Time Complexity | Requirement |
|---|---|---|
| Linear Search | O(n) | None |
| Binary Search | O(log n) | Sorted array |

Binary search is implemented both iteratively and recursively to demonstrate the stack overhead tradeoff of recursion.

**Files:** `searching/LinearSearch.java`, `searching/BinarySearch.java`

---

## Repository Structure

```
dsa-java/
├── README.md
├── linkedlist/
│   ├── Node.java
│   ├── SinglyLinkedList.java
│   └── DoublyLinkedList.java
├── stack/
│   ├── ArrayStack.java
│   └── LinkedStack.java
├── queue/
│   ├── LinkedQueue.java
│   └── CircularQueue.java
├── hashmap/
│   ├── Entry.java
│   └── HashMap.java
├── tree/
│   ├── TreeNode.java
│   └── BinarySearchTree.java
├── heap/
│   └── MinHeap.java
├── graph/
│   ├── Graph.java
│   ├── BFS.java
│   └── DFS.java
├── sorting/
│   ├── BubbleSort.java
│   ├── SelectionSort.java
│   ├── InsertionSort.java
│   ├── MergeSort.java
│   └── QuickSort.java
└── searching/
    ├── LinearSearch.java
    └── BinarySearch.java
```

---

## How to Run

```bash
# Compile and run a single structure
javac linkedlist/Node.java linkedlist/SinglyLinkedList.java
java linkedlist.SinglyLinkedList

# Compile an entire package
javac sorting/*.java
java sorting.MergeSort
```

> Requires Java 11 or higher. No external dependencies.
