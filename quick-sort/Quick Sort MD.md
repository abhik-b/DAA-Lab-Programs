# Quick Sort — How These Programs Work

This guide follows the exact algorithm in [`quick_sort.py`](./quick_sort.py) and [`QuickSort.java`](./QuickSort.java). Both versions use the **last value in the current range as the pivot**, partition the range in place, and recursively sort the portions on either side of the pivot.

## The idea

Quick sort uses **divide and conquer**, but unlike merge sort, it does most of its ordering work before its recursive calls:

1. **Choose a pivot.** These programs choose the last value in the current range.
2. **Partition.** Move values less than or equal to the pivot to its left, and values greater than the pivot to its right.
3. **Recurse.** Sort the left and right ranges. The pivot itself is already in its final sorted position.

The method is called in-place because it rearranges the original list or array rather than building merged copies.

## How the code partitions a range

For a range from `low` through `high`, inclusive, the code sets:

```text
pivot = numbers[high]
smaller_index = low - 1
```

It scans from `low` up to, but not including, `high`. The pivot is left out of the scan so it stays available at `numbers[high]` until the end.

During the scan, `smaller_index` marks the right edge of values known to be `<= pivot`. `current_index` visits the next value:

```text
                 <= pivot            > pivot       unscanned
             ┌─────────────────┬────────────────┬─────────────┐
             │ low ... smaller │ smaller+1 ...  │ current ... │
             └─────────────────┴────────────────┴─────────────┘
```

- If `numbers[current_index] <= pivot`, increment `smaller_index` and swap the current value into the `<= pivot` region.
- Otherwise, leave it where it is; it belongs to the `> pivot` region.
- Once the scan is complete, swap the pivot with the value at `smaller_index + 1`.

The returned `pivot_index` divides the next recursive calls:

```text
numbers[low ... pivot_index - 1]  <= pivot
numbers[pivot_index]               pivot, now in its final position
numbers[pivot_index + 1 ... high]  > pivot
```

The code uses `<=`, so values equal to the pivot go to its left. This choice also matters for performance when many values are equal.

## Why recurse on the two sides?

After partitioning, every value on the left is no greater than the pivot, and every value on the right is greater. Therefore, once each side is sorted recursively, the whole range is sorted; there is no final merge step.

The base case is `low >= high`. A range with zero or one value needs no partition because it is already sorted.

## Dry run 1 — The exact input in both programs

Both programs start with:

```text
[34, 7, 23, 32, 5, 62, 16]
```

Indices start at zero. The first call covers indices `0` through `6`; its pivot is the last value, `16`.

### First partition

Initially, `smaller_index = -1`. The scan visits indices `0` through `5`:

| `current_index` | Value | Action | Array after action |
|---:|---:|---|---|
| 0 | 34 | Greater than 16; leave it | `[34, 7, 23, 32, 5, 62, 16]` |
| 1 | 7 | `<= 16`; increment `smaller_index` to 0 and swap | `[7, 34, 23, 32, 5, 62, 16]` |
| 2 | 23 | Greater than 16; leave it | `[7, 34, 23, 32, 5, 62, 16]` |
| 3 | 32 | Greater than 16; leave it | `[7, 34, 23, 32, 5, 62, 16]` |
| 4 | 5 | `<= 16`; increment `smaller_index` to 1 and swap | `[7, 5, 23, 32, 34, 62, 16]` |
| 5 | 62 | Greater than 16; leave it | `[7, 5, 23, 32, 34, 62, 16]` |

Now `smaller_index + 1` is `2`. Swap the pivot `16` into index `2`:

```text
[7, 5, 16, 32, 34, 62, 23]
       ^
   pivot index = 2
```

The `16` is now in its final position. The recursive calls sort `[7, 5]` at indices `0..1` and `[32, 34, 62, 23]` at indices `3..6`.

### Sort the left range `[7, 5]`

Its pivot is `5`. The only scanned value is `7`, which is greater than the pivot. Thus `smaller_index` remains `-1`, and the pivot is swapped into index `0`:

```text
[5, 7, 16, 32, 34, 62, 23]
```

Both resulting ranges have at most one value, so this side is complete.

### Sort the right range `[32, 34, 62, 23]`

Its pivot is `23`. All three scanned values (`32`, `34`, and `62`) are greater than `23`, so the pivot is swapped into the range's first position, index `3`:

```text
[5, 7, 16, 23, 34, 62, 32]
```

The remaining right range is `[34, 62, 32]`. Its pivot is `32`; both scanned values are greater, so `32` moves to index `4`:

```text
[5, 7, 16, 23, 32, 62, 34]
```

The remaining range `[62, 34]` uses `34` as its pivot. Since `62 > 34`, the pivot moves before it:

```text
[5, 7, 16, 23, 32, 34, 62]
```

All remaining calls have ranges of zero or one value. The final sorted sequence is `[5, 7, 16, 23, 32, 34, 62]`.

Notice that several pivots in this example are the smallest value in their current range. Those partitions are highly unbalanced; the dry run illustrates the actual choices made by the last-element-pivot implementation.

## Dry run 2 — Duplicates and the `<=` comparison

Consider `[3, 5, 2, 3]`. The pivot is the last value, `3`.

```text
Start: [3, 5, 2, 3], pivot = 3, smaller_index = -1

current = 3: 3 <= 3, increment smaller_index to 0; swap with itself
             [3, 5, 2, 3]

current = 5: 5 > 3, leave it in place
             [3, 5, 2, 3]

current = 2: 2 <= 3, increment smaller_index to 1; swap indices 1 and 2
             [3, 2, 5, 3]

End scan: pivot_index = smaller_index + 1 = 2
Swap the pivot with the value at index 2:
             [3, 2, 3, 5]
```

The pivot is now at index `2`. The left range `[3, 2]` is partitioned around `2`, producing:

```text
[2, 3, 3, 5]
```

Both copies of `3` are retained. The first `3` is treated as `<=` the pivot `3` during the first partition.

Quick sort is **not stable** in general: swaps can change the relative order of equal values. For example, partitioning `[2ₐ, 2ᵦ, 1]` around `1` swaps the pivot with the first value, producing `[1, 2ᵦ, 2ₐ]`.

## Dry run 3 — A base case

A single-value range has `low == high`, so the `low < high` condition is false and no partition runs:

```text
[42] -> unchanged
```

An empty range also fails the condition and returns immediately.

## Time complexity — deriving the bounds

Let `T(n)` be the running time to sort a range containing `n` values.

### Cost of one partition

For a range of size `n`, the `for` loop examines exactly `n - 1` values; it does not scan the pivot. Each iteration performs a constant amount of work, and the final pivot swap is also constant work. Therefore:

```math
P(n) = \Theta(n)
```

### General recurrence

Let `k` be the number of scanned values that are `<= pivot`. After partitioning:

- the left recursive range has size `k`;
- the pivot occupies one position;
- the right recursive range has size `n - k - 1`.

Thus the running time for that partition is:

```math
T(n) = T(k) + T(n-k-1) + \Theta(n),
\qquad 0 \leq k \leq n-1
```

The `\Theta(n)` term is the partition scan. The base cases satisfy `T(0), T(1) = \Theta(1)`.

### Best case: pivot splits the range evenly

The best-shaped recursion happens when each pivot leaves two nearly equal ranges. For even splits, the recurrence is:

```math
T(n) = 2T(n/2) + cn
```

At each level of its recursion tree, the subranges together contain `n` values, so all partition scans at that level cost `cn`:

| Recursion level | Number of ranges | Size per range | Total partition work |
|---:|---:|---:|---:|
| 0 | 1 | `n` | `cn` |
| 1 | 2 | `n/2` | `2 · c(n/2) = cn` |
| 2 | 4 | `n/4` | `4 · c(n/4) = cn` |
| `i` | `2^i` | `n/2^i` | `2^i · c(n/2^i) = cn` |

The balanced tree has about `\log_2 n` levels before its ranges reach size `1`. Summing the work across those levels gives:

```math
T(n) = cn \log_2 n + \Theta(n)
     = \Theta(n \log n)
```

So the best-case running time is `\Theta(n \log n)`.

### Worst case: pivot is always an extreme value

If each pivot is the smallest or largest value in its range, one recursive range has size `0` and the other has size `n - 1`:

```math
T(n) = T(n-1) + cn
```

Expanding the recurrence:

```math
\begin{aligned}
T(n)
  &= T(1) + c(2 + 3 + \cdots + n) \\
  &= \Theta(1) + c\left(\frac{n(n+1)}{2} - 1\right) \\
  &= \Theta(n^2)
\end{aligned}
```

Because these implementations always choose the last value as pivot, already sorted or reverse-sorted distinct input repeatedly creates an extreme pivot. An all-equal input also creates a maximally unbalanced partition: every scanned value satisfies `<= pivot` and goes to the left side. The worst-case running time is therefore `\Theta(n^2)`.

### Average case: distinct values in random order

The pivot choice is deterministic, so an arbitrary input is not guaranteed to have average-case behavior. If the distinct input values appear in uniformly random order, however, the last value is equally likely to have any rank. Each possible left partition size `k` from `0` to `n - 1` then has probability `1/n`.

Let `E_n` be the expected number of comparisons for `n` distinct values. A partition makes exactly `n - 1` comparisons, then leaves subproblems of sizes `k` and `n-k-1`. Therefore:

```math
E_n
  = (n-1) + \frac{1}{n}\sum_{k=0}^{n-1}
      \left(E_k + E_{n-k-1}\right)
  = (n-1) + \frac{2}{n}\sum_{k=0}^{n-1} E_k
```

Solving this recurrence gives:

```math
E_n = 2(n+1)H_n - 4n
```

where `H_n = 1 + \frac12 + \frac13 + \cdots + \frac1n` is the `n`th harmonic number. Since `H_n = \Theta(\log n)`:

```math
E_n = \Theta(n \log n)
```

Partition work is linear in the number of comparisons, so the expected running time under this random-order assumption is also `\Theta(n \log n)`. This is an average over input orders, not a guarantee for every input; duplicates also affect the pivot-rank distribution.

### Summary and auxiliary space

| Case | Partition shape | Time |
|---|---|---|
| Best | Two nearly equal ranges at each partition | `\Theta(n \log n)` |
| Average | Distinct values in uniformly random order | `\Theta(n \log n)` |
| Worst | One empty range and one range of size `n - 1` repeatedly | `\Theta(n^2)` |

The partition routine rearranges the input in place and needs only `O(1)` temporary storage. Recursive calls use stack space: `O(\log n)` for balanced partitions on average, but `O(n)` in the worst case because the recursion can become a chain.

