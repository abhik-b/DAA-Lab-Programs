def partition(numbers, low, high):
    pivot = numbers[high]
    smaller_index = low - 1

    for current_index in range(low, high):
        if numbers[current_index] <= pivot:
            smaller_index += 1
            numbers[smaller_index], numbers[current_index] = (
                numbers[current_index],
                numbers[smaller_index],
            )

    pivot_index = smaller_index + 1
    numbers[pivot_index], numbers[high] = numbers[high], numbers[pivot_index]
    return pivot_index


def quick_sort(numbers, low, high):
    if low < high:
        pivot_index = partition(numbers, low, high)
        quick_sort(numbers, low, pivot_index - 1)
        quick_sort(numbers, pivot_index + 1, high)

values = [34, 7, 23, 32, 5, 62, 16]
print("Original list:", values)
quick_sort(values, 0, len(values) - 1)
print("Sorted list:  ", values)


# Dry run for the list below (indices start at 0). Each partition uses the
# last number in its part as the pivot, then places it in its final position.
#
# 1. Part [34, 7, 23, 32, 5, 62, 16], pivot 16:
#    34 stays; 7 moves before 34 -> [7, 34, 23, 32, 5, 62, 16]
#    23 and 32 stay; 5 moves before 23 -> [7, 5, 23, 32, 34, 62, 16]
#    62 stays; place pivot 16 after 5 -> [7, 5, 16, 32, 34, 62, 23]
#    Now sort the parts [7, 5] and [32, 34, 62, 23].
#
# 2. Part [7, 5], pivot 5: 7 stays; place 5 before 7.
#    List: [5, 7, 16, 32, 34, 62, 23]
#    The resulting parts contain at most one number, so this side is done.
#
# 3. Part [32, 34, 62, 23], pivot 23: 32, 34, and 62 stay;
#    place 23 before them.
#    List: [5, 7, 16, 23, 34, 62, 32]
#    Now sort the part [34, 62, 32].
#
# 4. Part [34, 62, 32], pivot 32: 34 and 62 stay; place 32 before them.
#    List: [5, 7, 16, 23, 32, 62, 34]
#    Now sort the part [62, 34].
#
# 5. Part [62, 34], pivot 34: 62 stays; place 34 before it.
#    List: [5, 7, 16, 23, 32, 34, 62]
#    All remaining parts have at most one number, so sorting is complete.

