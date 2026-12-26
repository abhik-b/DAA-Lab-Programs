# Merge Sort — How These Programs Work

This guide follows the exact recursive algorithm in [`merge_sort.py`](./merge_sort.py) and [`MergeSort.java`](./MergeSort.java). Both programs sort the same example, split at the midpoint, recursively sort each half, and merge the sorted halves into a new result.

## The idea

Merge sort uses **divide and conquer**:

1. **Divide:** Split the input into two halves.
2. **Conquer:** Keep splitting each half until it contains zero or one value. Such a piece is already sorted.
3. **Combine:** Merge neighboring sorted pieces by repeatedly taking the smaller front value.

The split makes the problem smaller; the merge is where the values are put into sorted order.

## How the code follows those steps

### 1. Stop at zero or one value

Both `merge_sort` and `mergeSort` return immediately when the input length is at most one. That is the recursion's **base case**: an empty or single-value sequence is already sorted.

### 2. Split at the midpoint

Each implementation calculates the midpoint as the sequence length divided by two, using integer division:

- Python uses `len(numbers) // 2` and slices the list at that index.
- Java uses `numbers.length / 2` and copies the ranges before and after that index.

For an odd-length input, the left half is one value shorter than the right half. For example, seven values split into three and four.

### 3. Sort both halves recursively

The recursive calls finish sorting the left half and the right half before the current call tries to merge them. This means `merge_sorted_lists` and `mergeSortedArrays` always receive two sorted inputs.

### 4. Merge with two read positions

The merge functions keep one index for each input:

```text
left:    [ 7, 23, 34 ]
           ^
      left_index

right:   [ 5, 16, 32, 62 ]
           ^
      right_index

merged:  [ ]
```

While both inputs still have values, the code compares their current values and appends the smaller one. It advances only the index belonging to the value it took. Once one input is exhausted, the remaining values in the other input are appended in order.

The comparison uses `<=`, so when the two front values are equal, the value from the **left** input is taken first. This makes the merge stable: equal values keep their original relative order.

## Dry run 1 — The exact input in both programs

The Java and Python files both start with:

```text
[34, 7, 23, 32, 5, 62, 16]
```

### Split phase

Each split uses the midpoint rule described above:

```text
                         [34, 7, 23, 32, 5, 62, 16]
                              /                 \
                      [34, 7, 23]             [32, 5, 62, 16]
                       /       \                /          \
                    [34]     [7, 23]         [32, 5]     [62, 16]
                              /   \            /   \       /   \
                            [7]   [23]       [32]  [5]   [62]  [16]
```

The leaves are single values, so each is already sorted.

### Merge phase — left side

```text
[7] + [23]
  7 <= 23  -> take 7
  left side is empty -> append remaining 23
Result: [7, 23]
```

Now merge `[34]` with `[7, 23]`:

```text
Compare 34 and 7  -> take 7
Compare 34 and 23 -> take 23
right side is empty -> append remaining 34
Result: [7, 23, 34]
```

### Merge phase — right side

First, merge the pairs:

```text
[32] + [5]  -> compare 32 and 5 -> take 5 -> append 32 -> [5, 32]
[62] + [16] -> compare 62 and 16 -> take 16 -> append 62 -> [16, 62]
```

Then merge `[5, 32]` with `[16, 62]`:

```text
Compare 5 and 16  -> take 5
Compare 32 and 16 -> take 16
Compare 32 and 62 -> take 32
left side is empty -> append remaining 62
Result: [5, 16, 32, 62]
```

### Final merge

The final call merges the two sorted halves `[7, 23, 34]` and `[5, 16, 32, 62]`:

| Comparison or action | Value appended | Merged result |
|---|---:|---|
| Compare 7 with 5 | 5 | `[5]` |
| Compare 7 with 16 | 7 | `[5, 7]` |
| Compare 23 with 16 | 16 | `[5, 7, 16]` |
| Compare 23 with 32 | 23 | `[5, 7, 16, 23]` |
| Compare 34 with 32 | 32 | `[5, 7, 16, 23, 32]` |
| Compare 34 with 62 | 34 | `[5, 7, 16, 23, 32, 34]` |
| Left side is empty; append 62 | 62 | `[5, 7, 16, 23, 32, 34, 62]` |

The sorted output is:

```text
Final result: [5, 7, 16, 23, 32, 34, 62]
```

The Python program prints:

```text
Original list: [34, 7, 23, 32, 5, 62, 16]
Sorted list:   [5, 7, 16, 23, 32, 34, 62]
```

The Java program prints:

```text
Original array: [34, 7, 23, 32, 5, 62, 16]
Sorted array:   [5, 7, 16, 23, 32, 34, 62]
```

## Dry run 2 — An even-sized input with duplicates

Consider `[8, 3, 5, 3]`. The midpoint splits four values evenly:

```text
                  [8, 3, 5, 3]
                   /         \
               [8, 3]       [5, 3]
                /  \         /  \
              [8]  [3ₗ]    [5]  [3ᵣ]
```

The labels `3ₗ` and `3ᵣ` distinguish the equal values by their original halves; they are both just `3` in the program.

```text
[8] + [3ₗ] -> take 3ₗ, then append 8 -> [3ₗ, 8]
[5] + [3ᵣ] -> take 3ᵣ, then append 5 -> [3ᵣ, 5]
```

Now merge `[3ₗ, 8]` with `[3ᵣ, 5]`:

```text
Compare 3ₗ and 3ᵣ -> equal, so <= takes the left 3ₗ
Compare 8 and 3ᵣ  -> take 3ᵣ
Compare 8 and 5   -> take 5
Right side is empty -> append 8
Result: [3ₗ, 3ᵣ, 5, 8]  (values: [3, 3, 5, 8])
```

This shows both that duplicates are retained and that the left copy is placed first when equal values meet during a merge.

## Dry run 3 — Base cases

For `[42]`, the length is one, so the function returns immediately:

```text
[42] -> [42]
```

For `[]`, the length is zero, so it also returns immediately:

```text
[] -> []
```

Neither case needs to split or merge.

## What to notice in these implementations

- **The input is not rearranged in place.** Each non-base recursive call works on slices in Python or copied ranges in Java, and each merge builds a new result.
- **The merge needs both leftovers.** A loop copies the remaining values from the left input, and another copies any remaining values from the right input. At most one of those loops has values to append after the comparison loop ends.
- **The returned order is ascending.** At every comparison, the smaller next value is appended first.
- **The two versions have the same behavior.** Python's lists and Java's arrays differ in syntax and copying mechanics, but their base case, midpoint split, recursive calls, comparison rule, and leftover handling match.

## Complexity

Let `T(n)` be the running time for an input of `n` values.

### Cost of one merge

The merge compares the front values and advances an index each time it appends a value. Across both inputs, each value is appended exactly once; the leftover loops only append values not handled by the comparison loop. Therefore merging two sorted halves containing `n` values takes linear time:

```math
M(n) = \Theta(n)
```

### Recurrence for the whole algorithm

The code splits the input into two halves, recursively sorts each half, and then merges the results. For an even-sized input, this gives:

```math
T(n) = 2T(n/2) + cn
```

Here, `2T(n/2)` is the time to sort the two halves, and `cn` is the linear merge work for some constant `c`. More precisely, for any input size, including odd sizes, the recurrence is:

```math
T(n) = T(\lfloor n/2 \rfloor) + T(\lceil n/2 \rceil) + \Theta(n)
```

The recursion stops when `n <= 1`, which takes constant time.

### Solve it with a recursion tree

If `n` is a power of two, each level has subproblems whose total size is still `n`:

| Level | Number of subproblems | Size of each | Total merge work |
|---:|---:|---:|---:|
| 0 | 1 | `n` | `cn` |
| 1 | 2 | `n/2` | `2 · c(n/2) = cn` |
| 2 | 4 | `n/4` | `4 · c(n/4) = cn` |
| `i` | `2^i` | `n/2^i` | `2^i · c(n/2^i) = cn` |

The rows describe non-leaf levels: at each level `i` from `0` through `L - 1`, the merge work totals `cn`. The splitting stops at leaf level `L`, where each subproblem has size `1` and the base cases contribute `\Theta(n)` altogether. Since:

```math
\frac{n}{2^L} = 1
\quad\Longrightarrow\quad
L = \log_2 n
```

Each of those levels contributes `cn` work, so the total work is:

```math
T(n) = cn \log_2 n + \Theta(n)
     = \Theta(n \log n)
```

Odd-sized inputs produce halves that differ by at most one, but the tree remains balanced: its height is proportional to `log₂(n)`, and each level processes at most `n` values. Thus the same asymptotic bound applies. Since the code always splits by size—not by the values or their order—best, average, and worst-case running times are all `\Theta(n \log n)`.

### Space complexity

Each merge creates a result containing all `n` values at that call, so the auxiliary sequences use `O(n)` space at peak. The recursive calls add a stack of depth `O(log n)`. Therefore the overall auxiliary space is `O(n)`.

| Measure | Cost |
|---|---|
| Time | `\Theta(n \log n)` |
| Extra space | `O(n)` |

