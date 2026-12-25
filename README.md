<div align="center">

# 🧮 DAA Lab Programs

**Classic Design and Analysis of Algorithms programs, in Java and Python, with worked dry runs.**

![Java](https://img.shields.io/badge/Java-11%2B-e76f00?style=for-the-badge)
![Python](https://img.shields.io/badge/Python-3.6%2B-3776ab?style=for-the-badge)
![Algorithms](https://img.shields.io/badge/Algorithms-16-2e8b57?style=for-the-badge)
![Dependencies](https://img.shields.io/badge/Dependencies-none-6c757d?style=for-the-badge)

[Quick start](#-quick-start) · [Programs](#-programs) · [Complexity](#-complexity-cheat-sheet) · [Sample output](#-sample-output) · [Study guide](#-how-to-study-with-this-repo)

</div>

---

## ✨ What's inside

- **Two languages, one structure.** Fifteen algorithms have matching Java and Python versions, so you can read them side by side. Strassen's multiplication is in Python only.
- **Dry runs included.** Every program except Strassen ends with, or contains, a step-by-step trace of its sample input.
- **Ready to run.** Each file stands alone, with sample data built in. There is nothing to install beyond Java or Python.
- **Written to be read.** Descriptive names and small functions, with no clever shortcuts.

## 🚀 Quick start

```bash
git clone https://github.com/abhik-b/DAA-Lab-Programs.git
cd DAA-Lab-Programs
```

**Run a Python program**

```bash
python bfs/bfs.py
```

**Run a Java program** (Java 11 or newer, no separate compile step)

```bash
java bfs/BFS.java
```

On an older JDK, go into the folder and compile first: `cd bfs`, `javac BFS.java`, then `java BFS`.

## 🗂 Folder layout

Each algorithm has its own folder holding its Java and Python versions:

```text
DAA-Lab-Programs/
├── bfs/
│   ├── BFS.java
│   └── bfs.py
├── dijkstra/
│   ├── DijkstraAlgorithm.java
│   └── dijkstra_algorithm.py
├── merge-sort/
│   ├── MergeSort.java
│   └── merge_sort.py
└── ...
```

## 📚 Programs

### Divide and conquer

| Algorithm | What it does | Java | Python |
|---|---|:---:|:---:|
| Merge sort | Splits the list, sorts each half, then merges them | [Java](merge-sort/MergeSort.java) | [Python](merge-sort/merge_sort.py) |
| Quick sort | Partitions around a pivot (the last element) | [Java](quick-sort/QuickSort.java) | [Python](quick-sort/quick_sort.py) |
| Strassen's multiplication | Multiplies matrices with 7 recursive products instead of 8 | – | [Python](strassen/strassen.py) |

### Graph traversal

| Algorithm | What it does | Java | Python |
|---|---|:---:|:---:|
| Breadth-first search | Visits reachable vertices level by level, using a queue | [Java](bfs/BFS.java) | [Python](bfs/bfs.py) |
| Depth-first search | Follows each path as deep as possible, using recursion | [Java](dfs/DFS.java) | [Python](dfs/dfs.py) |

### Greedy

| Algorithm | What it does | Java | Python |
|---|---|:---:|:---:|
| Fractional knapsack | Takes items by best value per unit of weight | [Java](fractional-knapsack/FractionalKnapsack.java) | [Python](fractional-knapsack/fractional_knapsack.py) |
| Dijkstra | Finds shortest paths from one source | [Java](dijkstra/DijkstraAlgorithm.java) | [Python](dijkstra/dijkstra_algorithm.py) |
| Prim | Grows a minimum spanning tree one vertex at a time | [Java](prim/PrimAlgorithm.java) | [Python](prim/prim_algorithm.py) |
| Kruskal | Builds a minimum spanning tree from the cheapest edges | [Java](kruskal/KruskalAlgorithm.java) | [Python](kruskal/kruskal_algorithm.py) |

### Dynamic programming

| Algorithm | What it does | Java | Python |
|---|---|:---:|:---:|
| 0/1 knapsack | Finds the best value when items can't be split | [Java](knapsack-01/Knapsack01.java) | [Python](knapsack-01/knapsack_01.py) |
| Floyd | Finds shortest paths between all pairs of vertices | [Java](floyd/FloydAlgorithm.java) | [Python](floyd/floyd_algorithm.py) |
| Warshall | Finds which vertices can reach which (transitive closure) | [Java](warshall/WarshallAlgorithm.java) | [Python](warshall/warshall_algorithm.py) |

### Backtracking

| Algorithm | What it does | Java | Python |
|---|---|:---:|:---:|
| N-Queens | Places N queens so that none attack each other | [Java](n-queens/NQueens.java) | [Python](n-queens/n_queens.py) |
| Subset sum | Finds every subset that adds up to a target | [Java](subset-sum/SubsetSum.java) | [Python](subset-sum/subset_sum.py) |
| Graph coloring | Colors vertices so that no neighbors match | [Java](graph-coloring/GraphColoring.java) | [Python](graph-coloring/graph_coloring.py) |

### Exact search and approximation

| Algorithm | What it does | Java | Python |
|---|---|:---:|:---:|
| Travelling salesperson | Compares the optimal tour with the nearest-neighbor tour and reports the error | [Java](travelling-salesperson/TravellingSalesperson.java) | [Python](travelling-salesperson/travelling_salesperson.py) |

## ⏱ Complexity cheat sheet

These figures describe the implementations in this repo. For example, Dijkstra and Prim scan an array instead of using a heap.

| Algorithm | Time | Extra space |
|---|---|---|
| Merge sort | O(n log n) | O(n) |
| Quick sort | O(n log n) average, O(n²) worst | O(log n) average, O(n) worst |
| Strassen | O(n^2.81) | O(n²) |
| BFS, DFS | O(V + E) | O(V) |
| Fractional knapsack | O(n log n) | O(n) |
| Dijkstra, Prim | O(V²) | O(V) |
| Kruskal | O(E log E) | O(V + E) |
| 0/1 knapsack | O(nW) | O(nW) |
| Floyd, Warshall | O(V³) | O(1), updates the matrix in place |
| N-Queens | O(n · n!) upper bound | O(n) |
| Subset sum | O(n · 2ⁿ) upper bound | O(n), plus the solutions found |
| Graph coloring | O(V · mⱽ) upper bound | O(V) |
| TSP, exact search | O(n!) | O(n) |
| TSP, nearest neighbor | O(n²) | O(n) |

<sub>n = number of items, cities or queens, or the matrix side length · V = vertices · E = edges · W = knapsack capacity · m = number of colors</sub>

## 🖥 Sample output

<details open>
<summary><b>N-Queens</b>: <code>python n-queens/n_queens.py</code></summary>

```text
One solution for 4-Queens:
. . Q .
Q . . .
. . . Q
. Q . .
```

</details>

<details>
<summary><b>Travelling salesperson</b>: <code>python travelling-salesperson/travelling_salesperson.py</code></summary>

```text
Optimal tour: A -> B -> D -> C -> A
Optimal cost: 7
Nearest-neighbor tour: A -> B -> C -> D -> A
Approximate cost: 8
Absolute error: 1
Percentage error: 14.29%
```

</details>

<details>
<summary><b>Dijkstra</b>: <code>python dijkstra/dijkstra_algorithm.py</code></summary>

```text
Shortest distances from vertex 0:
0 to 0: 0
0 to 1: 3
0 to 2: 1
0 to 3: 4
0 to 4: 7
```

</details>

## 🎓 How to study with this repo

1. **Predict.** Read the sample input and work out the answer on paper.
2. **Trace.** Compare your steps with the dry run in the file.
3. **Run.** Check the program's output against your answer.
4. **Change.** Edit the sample data and predict again.

**Good comparisons to try**

- **Prim and Kruskal** use the same sample graph. Do they choose the same edges?
- **Dijkstra and Floyd** also share that graph. Which row of Floyd's matrix matches Dijkstra's output?
- **Fractional and 0/1 knapsack:** why does the greedy choice work for one but not the other?

## ⚠️ Input assumptions

- **Dijkstra** needs non-negative edge weights; `-1` marks a missing edge.
- **Floyd** allows negative edges, but not negative cycles.
- **Subset sum** expects positive numbers.
- **0/1 knapsack** needs whole-number weights and capacity.
- **Strassen** needs square matrices whose size is a power of 2.

---

<div align="center">

If this repo helped you, consider giving it a ⭐

</div>
