import java.util.Arrays;

public class MergeSort {

    static int[] mergeSortedArrays(int[] left, int[] right) {
        int[] merged = new int[left.length + right.length];
        int leftIndex = 0;
        int rightIndex = 0;
        int mergedIndex = 0;

        // Take the smaller next value from the two arrays.
        while (leftIndex < left.length && rightIndex < right.length) {
            if (left[leftIndex] <= right[rightIndex]) {
                merged[mergedIndex] = left[leftIndex];
                leftIndex++;
            } else {
                merged[mergedIndex] = right[rightIndex];
                rightIndex++;
            }
            mergedIndex++;
        }

        // Add any values that remain in either array.
        while (leftIndex < left.length) {
            merged[mergedIndex] = left[leftIndex];
            leftIndex++;
            mergedIndex++;
        }
        while (rightIndex < right.length) {
            merged[mergedIndex] = right[rightIndex];
            rightIndex++;
            mergedIndex++;
        }

        return merged;
    }

    static int[] mergeSort(int[] numbers) {
        if (numbers.length <= 1) {
            return numbers;
        }

        int middle = numbers.length / 2;
        int[] left = mergeSort(Arrays.copyOfRange(numbers, 0, middle));
        int[] right = mergeSort(Arrays.copyOfRange(numbers, middle, numbers.length));
        return mergeSortedArrays(left, right);
    }

    // Dry run for the array below:
    //
    // 1. Split [34, 7, 23, 32, 5, 62, 16] into
    //    [34, 7, 23] and [32, 5, 62, 16].
    //
    // 2. Split the left half until each array has one value:
    //    [34] and [7, 23] -> [34], [7], [23].
    //    Merge [7] and [23] -> [7, 23].
    //    Merge [34] and [7, 23] -> [7, 23, 34].
    //
    // 3. Split the right half until each array has one value:
    //    [32, 5] and [62, 16] -> [32], [5], [62], [16].
    //    Merge [32] and [5] -> [5, 32].
    //    Merge [62] and [16] -> [16, 62].
    //    Merge [5, 32] and [16, 62] -> [5, 16, 32, 62].
    //
    // 4. Merge the two sorted halves:
    //    Compare 7 with 5; take 5.
    //    Compare 7 with 16; take 7.
    //    Compare 23 with 16; take 16.
    //    Compare 23 with 32; take 23.
    //    Compare 34 with 32; take 32.
    //    Add the remaining 34 and 62.
    //    Result: [5, 7, 16, 23, 32, 34, 62]
    public static void main(String[] args) {
        int[] values = {34, 7, 23, 32, 5, 62, 16};
        System.out.println("Original array: " + Arrays.toString(values));
        int[] sortedValues = mergeSort(values);
        System.out.println("Sorted array:   " + Arrays.toString(sortedValues));
    }
}
