# Travelling Salesperson — How These Programs Work

This guide follows the exact implementations in [`travelling_salesperson.py`](./travelling_salesperson.py) and [`TravellingSalesperson.java`](./TravellingSalesperson.java). Both programs use the same four-city distance matrix, compute an exact tour by trying every route from city A, construct a second tour with the nearest-neighbor heuristic, and compare the two costs.

## The travelling salesperson problem

Given a set of cities and the distance between each pair, the travelling salesperson problem (TSP) asks for a minimum-cost closed tour:

1. Start at a city.
2. Visit every other city exactly once.
3. Return to the starting city.

The programs represent cities by integer indices: `0` is A, `1` is B, `2` is C, and `3` is D. Distances are stored in a matrix where `distances[i][j]` is the cost of going from city `i` to city `j`.

The sample matrix is:

```text
       To
       A  B  C  D
From A  0  1  2  3
     B  1  0  2  2
     C  2  2  0  2
     D  3  2  2  0
```

It is symmetric: travelling from `i` to `j` costs the same as travelling from `j` to `i`. The example also satisfies the triangle inequality. These properties describe the sample; the exact-search routine itself simply sums the matrix entries it is given.

## Is dynamic programming used here?

**No. Neither implementation uses dynamic programming.**

- `searchExactTour` / `search_exact_tour` uses **backtracking exhaustive search**. It recursively builds a route, marks a city visited, explores that choice, then removes the city from the route and unmarks it to try another choice.
- `nearestNeighborTour` / `nearest_neighbor_tour` uses a **greedy heuristic**. At each step it chooses the closest city that has not yet been visited.
- Neither method stores answers for smaller subproblems in a memo table or reuses a computed subproblem result. The exact search revisits equivalent kinds of partial-route states through different visit orders rather than caching them.

### Dynamic programming in brief

Dynamic programming (DP) solves a problem by defining smaller subproblems, recording their answers, and reusing those answers instead of solving the same subproblem repeatedly. A typical DP solution needs:

1. A precise **state** describing a subproblem.
2. A **recurrence** relating a state to smaller states.
3. **Storage** (a table or memoization map) for computed answers.
4. A base case and a way to recover the desired final answer.

For TSP, let `S` be a subset of the cities other than A. The classic Held–Karp DP state is `DP[S][j]`: the minimum cost of a path that starts at A, visits exactly the cities in `S`, and ends at `j`, where `j ∈ S`. Its base case and transition are:

$$
DP[\{j\}][j] = d(A,j)

DP[S][j]
  = \min_{i \in S \setminus \{j\}}
      \left(DP[S \setminus \{j\}][i] + d(i,j)\right)
$$

For the full set of non-start cities `U`, the optimal closed-tour cost is `min_{j ∈ U}(DP[U][j] + d(j,A))`. This is DP because each `(visited set, ending city)` answer is computed once and reused. The programs in this folder do **not** implement this recurrence; they enumerate routes instead. Held–Karp is included here only to distinguish DP from the actual code.

## Method 1 — Exact search by backtracking

The exact-search method fixes A as the starting city. This avoids repeating a tour under rotations (for example, starting the same cycle at B instead of A). It then tries every ordering of the other cities.

The recursive function keeps:

- `visited`: which cities have already been added to the current route;
- `currentTour` / `current_tour`: the route prefix so far;
- `currentCity`: the last city in that prefix;
- `currentCost`: the cost accumulated along the prefix;
- `bestCost` and `bestTour`: the cheapest complete route found so far.

At each recursive call:

1. If all cities have been visited, add the return edge to A.
2. If the completed route is cheaper than the best so far, save it.
3. Otherwise, try each unvisited non-start city: mark it, extend the path and cost, recurse, then undo the mark and path change.

The search compares only complete route costs to the current best. It does **not** prune a partial route whose cost is already too high, so it remains exhaustive.

### Exact-search dry run for A, B, C, D

The search starts with route `[A]`, visited set `{A}`, and cost `0`. It tries cities in index order, so its complete-route order is:

```text
                         [A]
                   /      |      \
                 [A,B]  [A,C]  [A,D]
                 /  \    /  \    /  \
             [A,B,C][A,B,D] ... ... ...
```

There are `3! = 6` ways to order B, C, and D. The search completes and evaluates each route as follows:

| Route | Edge costs | Tour cost | Best so far after checking |
|---|---|---:|---:|
| A → B → C → D → A | `1 + 2 + 2 + 3` | 8 | 8 |
| A → B → D → C → A | `1 + 2 + 2 + 2` | 7 | 7 |
| A → C → B → D → A | `2 + 2 + 2 + 3` | 9 | 7 |
| A → C → D → B → A | `2 + 2 + 2 + 1` | 7 | 7 |
| A → D → B → C → A | `3 + 2 + 2 + 2` | 9 | 7 |
| A → D → C → B → A | `3 + 2 + 2 + 1` | 8 | 7 |

The exact-search code updates the saved tour only when `completeCost < bestCost`, not when it is equal. Thus the first minimum-cost route encountered remains saved:

```text
Optimal tour: A -> B -> D -> C -> A
Optimal cost: 1 + 2 + 2 + 2 = 7
```

`A → C → D → B → A` also has cost 7, but it does not replace the first best tour because the comparison is strict.

### Backtracking: why the undo is essential

After returning from a recursive call, the code removes the chosen city from the current route and marks it unvisited again:

```text
Choose B: [A] -> [A, B] -> explore every continuation
Undo B:   [A, B] -> [A]
Choose C: [A] -> [A, C] -> explore every continuation
```

Without that undo, a city used in one branch would incorrectly remain unavailable in a different branch. The visited set and current path describe only the active branch of the search tree.

## Method 2 — Nearest-neighbor heuristic

The nearest-neighbor method is not an exact solver. Starting at A, it repeatedly chooses the closest unvisited city from the current city. Once all cities have been visited, it returns to A.

The comparison is strictly `<`. If unvisited cities are tied at the same distance, the loop keeps the first one it encounters (the lowest city index in this implementation).

### Nearest-neighbor dry run

```text
Start at A
Visited: {A}
```

| Step | Current city | Unvisited choices and distances | Choice |
|---:|---|---|---|
| 1 | A | B: 1, C: 2, D: 3 | B |
| 2 | B | C: 2, D: 2 | C (tie; C is checked first) |
| 3 | C | D: 2 | D |
| Return | D | A: 3 | A |

So the heuristic produces:

```text
A → B → C → D → A
Cost = 1 + 2 + 2 + 3 = 8
```

For this sample, the exact tour costs 7 and nearest neighbor costs 8:

$$
\text{absolute error} = 8 - 7 = 1
$$

The code reports percentage error relative to the optimal cost:

$$
\text{percentage error}
  = \frac{\text{approximate cost} - \text{optimal cost}}
         {\text{optimal cost}} \times 100\%
  = \frac{8 - 7}{7} \times 100\%
  \approx 14.29\%
$$

This is the error for the sample only; nearest neighbor is a heuristic and is not guaranteed to return an optimal tour.

## Time complexity — deriving the bounds

Let `n` be the number of cities. The distance matrix is assumed to be available, so looking up one edge cost takes `O(1)`.

### Exact search

The starting city A is fixed. The remaining `n - 1` cities can be visited in:

$$
(n-1)!
$$

different orders. The algorithm evaluates every one of these complete tours. It accumulates the route cost as it recurses, so it does not rescan all `n` edges at each leaf.

However, the work is not just the number of leaves. At every partial route, the `for` loop scans the candidate city indices to find unvisited cities. At depth `d`, there are:

$$
P(n-1,d) = \frac{(n-1)!}{(n-1-d)!}
$$

partial routes, where `d` is the number of non-start cities already chosen. Each nonterminal call spends `O(n)` scanning candidate indices; including terminal calls in this sum only makes it a valid upper bound. Therefore a useful bound for total search work is:

$$
T_{\text{exact}}(n)
  = O\left(n \sum_{d=0}^{n-1} P(n-1,d)\right)
  = O\left(n \sum_{d=0}^{n-1}
      \frac{(n-1)!}{(n-1-d)!}\right)
$$

The sum of these partial-route counts is `Θ((n-1)!)`: its largest term is `(n-1)!`, and the preceding terms form a constant-factor-bounded tail relative to that factorial. This gives an upper bound of `O(n(n-1)!)`. It is also a tight bound: at depth `n - 2`, there are `(n-1)!` partial routes with one city left, and each call's loop still scans all `n - 1` candidate indices. Those calls alone take `Θ(n(n-1)!)`. Consequently:

$$
T_{\text{exact}}(n)
  = \Theta\left(n (n-1)!\right)
  = \Theta(n!)
$$

The number of complete tours alone is `(n-1)!`; the `Θ(n!)` total-time bound also accounts for the city-index scans at the recursive calls. This factorial growth is why exhaustive exact search becomes impractical as the number of cities grows.

The recursive depth is at most `n`, so the route, visited flags, and call stack use `O(n)` auxiliary space, not counting the input distance matrix.

### Nearest neighbor

The heuristic makes `n - 1` choices. For each choice, its inner loop scans up to `n - 1` city indices to find the nearest unvisited city:

$$
T_{\text{nearest}}(n)
  = \sum_{r=1}^{n-1} \Theta(n)
  = \Theta(n^2)
$$

The final `tourCost` pass adds `n` edge costs, which is `Θ(n)` and does not change the overall bound. The tour and visited array each use `O(n)` space:

$$
S_{\text{nearest}}(n) = O(n)
$$

### Complexity summary

| Operation | Time | Extra space |
|---|---:|---:|
| Exact route search | `Θ(n!)` | `O(n)` |
| Nearest-neighbor construction and cost | `Θ(n²)` | `O(n)` |
| Held–Karp DP (comparison only; not implemented here) | `Θ(n² 2^n)` | `Θ(n 2^n)` |

The DP comparison comes from `2^n` possible visited-city subsets, up to `n` possible ending cities per subset, and up to `n` predecessor choices per state. It is still exponential, but asymptotically much smaller than enumerating all `n!` tours.

