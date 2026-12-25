def find_subsets(numbers, target, index, current_sum, current_subset, solutions):
    if current_sum == target:
        solutions.append(current_subset.copy())
        return
    if index == len(numbers):
        return

    # Include the current number if it does not exceed the target.
    if current_sum + numbers[index] <= target:
        current_subset.append(numbers[index])
        find_subsets(
            numbers,
            target,
            index + 1,
            current_sum + numbers[index],
            current_subset,
            solutions,
        )
        current_subset.pop()

    # Exclude the current number.
    find_subsets(numbers, target, index + 1, current_sum, current_subset, solutions)


def print_subsets_for_target(numbers, target):
    solutions = []
    find_subsets(numbers, target, 0, 0, [], solutions)

    if not solutions:
        print(f"No subset adds up to {target}.")
        return

    print(f"Subsets that add up to {target}:")
    for subset in solutions:
        print(subset)


def main():
    numbers = [1, 2, 5, 6, 8]
    print_subsets_for_target(numbers, 9)

    print("No-solution example:")
    print_subsets_for_target(numbers, 4)


if __name__ == "__main__":
    main()


# Dry run for S = {1, 2, 5, 6, 8}, target = 9:
# 1. Include 1 and 2. The remaining target is 6; include 6 to get {1, 2, 6}.
# 2. Backtrack and try the later values. Include 1 and 8 to get {1, 8}.
# 3. Continue checking other include/exclude choices; no other subset totals 9.
#
# Solutions: {1, 2, 6} and {1, 8}
# For target 4, no subset is found, so the program prints a no-solution message.
