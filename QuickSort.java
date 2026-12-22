import java.util.Arrays;

public class QuickSort {

    static int partition(int[] numbers, int low, int high) {
        int pivot = numbers[high];
        int smallerIndex = low - 1;

        for (int currentIndex = low; currentIndex < high; currentIndex++) {
            if (numbers[currentIndex] <= pivot) {
                smallerIndex++;
                int temp = numbers[smallerIndex];
                numbers[smallerIndex] = numbers[currentIndex];
                numbers[currentIndex] = temp;
            }
        }

        int pivotIndex = smallerIndex + 1;
        int temp = numbers[pivotIndex];
        numbers[pivotIndex] = numbers[high];
        numbers[high] = temp;
        return pivotIndex;
    }

    static void quickSort(int[] numbers, int low, int high) {
        if (low < high) {
            int pivotIndex = partition(numbers, low, high);
            quickSort(numbers, low, pivotIndex - 1);
            quickSort(numbers, pivotIndex + 1, high);
        }
    }

    public static void main(String[] args) {
        int[] values = {34, 7, 23, 32, 5, 62, 16};
        System.out.println("Original array: " + Arrays.toString(values));
        quickSort(values, 0, values.length - 1);
        System.out.println("Sorted array:   " + Arrays.toString(values));
    }
}

// Dry run for the array below (indices start at 0). Each partition uses the
// last number in its part as the pivot, then places it in its final position.
//
// 1. Part [34, 7, 23, 32, 5, 62, 16], pivot 16:
//    34 stays; 7 moves before 34 -> [7, 34, 23, 32, 5, 62, 16]
//    23 and 32 stay; 5 moves before 23 -> [7, 5, 23, 32, 34, 62, 16]
//    62 stays; place pivot 16 after 5 -> [7, 5, 16, 32, 34, 62, 23]
//    Now sort the parts [7, 5] and [32, 34, 62, 23].
//
// 2. Part [7, 5], pivot 5: 7 stays; place 5 before 7.
//    Array: [5, 7, 16, 32, 34, 62, 23]
//    The resulting parts contain at most one number, so this side is done.
//
// 3. Part [32, 34, 62, 23], pivot 23: 32, 34, and 62 stay;
//    place 23 before them.
//    Array: [5, 7, 16, 23, 34, 62, 32]
//    Now sort the part [34, 62, 32].
//
// 4. Part [34, 62, 32], pivot 32: 34 and 62 stay; place 32 before them.
//    Array: [5, 7, 16, 23, 32, 62, 34]
//    Now sort the part [62, 34].
//
// 5. Part [62, 34], pivot 34: 62 stays; place 34 before it.
//    Array: [5, 7, 16, 23, 32, 34, 62]
//    All remaining parts have at most one number, so sorting is complete.
