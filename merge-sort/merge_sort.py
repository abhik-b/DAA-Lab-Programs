def merge_sorted_lists(left, right):
    merged = []
    left_index = 0
    right_index = 0

    # Take the smaller next value from the two lists.
    while left_index < len(left) and right_index < len(right):
        if left[left_index] <= right[right_index]:
            merged.append(left[left_index])
            left_index += 1
        else:
            merged.append(right[right_index])
            right_index += 1

    # Add any values that remain in either list.
    while left_index < len(left):
        merged.append(left[left_index])
        left_index += 1
    while right_index < len(right):
        merged.append(right[right_index])
        right_index += 1

    return merged


def merge_sort(numbers):
    if len(numbers) <= 1:
        return numbers

    middle = len(numbers) // 2
    left = merge_sort(numbers[:middle])
    right = merge_sort(numbers[middle:])
    return merge_sorted_lists(left, right)


# Dry run for the list below:
#
# 1. Split [34, 7, 23, 32, 5, 62, 16] into
#    [34, 7, 23] and [32, 5, 62, 16].
#
# 2. Split the left half until each list has one value:
#    [34] and [7, 23] -> [34], [7], [23].
#    Merge [7] and [23] -> [7, 23].
#    Merge [34] and [7, 23] -> [7, 23, 34].
#
# 3. Split the right half until each list has one value:
#    [32, 5] and [62, 16] -> [32], [5], [62], [16].
#    Merge [32] and [5] -> [5, 32].
#    Merge [62] and [16] -> [16, 62].
#    Merge [5, 32] and [16, 62] -> [5, 16, 32, 62].
#
# 4. Merge the two sorted halves:
#    Compare 7 with 5; take 5.
#    Compare 7 with 16; take 7.
#    Compare 23 with 16; take 16.
#    Compare 23 with 32; take 23.
#    Compare 34 with 32; take 32.
#    Add the remaining 34 and 62.
#    Result: [5, 7, 16, 23, 32, 34, 62]
values = [34, 7, 23, 32, 5, 62, 16]
print("Original list:", values)
sorted_values = merge_sort(values)
print("Sorted list:  ", sorted_values)
