import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Knapsack01 {

    static int[][] buildBestValueTable(int[] weights, int[] values, int capacity) {
        int itemCount = weights.length;
        int[][] bestValue = new int[itemCount + 1][capacity + 1];

        for (int item = 1; item <= itemCount; item++) {
            for (int currentCapacity = 0; currentCapacity <= capacity; currentCapacity++) {
                bestValue[item][currentCapacity] = bestValue[item - 1][currentCapacity];

                if (weights[item - 1] <= currentCapacity) {
                    int valueWithItem = values[item - 1]
                            + bestValue[item - 1][currentCapacity - weights[item - 1]];
                    if (valueWithItem > bestValue[item][currentCapacity]) {
                        bestValue[item][currentCapacity] = valueWithItem;
                    }
                }
            }
        }

        return bestValue;
    }

    static List<Integer> findSelectedItems(int[][] bestValue, int[] weights, int capacity) {
        int itemCount = weights.length;
        List<Integer> selectedItems = new ArrayList<>();
        int remainingCapacity = capacity;
        for (int item = itemCount; item > 0; item--) {
            if (bestValue[item][remainingCapacity] != bestValue[item - 1][remainingCapacity]) {
                selectedItems.add(item);
                remainingCapacity -= weights[item - 1];
            }
        }
        Collections.reverse(selectedItems);
        return selectedItems;
    }

    public static void main(String[] args) {
        int[] weights = {2, 3, 4, 5};
        int[] values = {3, 4, 5, 6};
        int capacity = 5;
        int[][] bestValue = buildBestValueTable(weights, values, capacity);

        System.out.println("Maximum value: " + bestValue[weights.length][capacity]);
        System.out.println("Selected items (1-based): "
                + findSelectedItems(bestValue, weights, capacity));
    }
}

/*
Dry run:
Items (weight, value): 1 (2, 3), 2 (3, 4), 3 (4, 5), 4 (5, 6).
Capacity: 5.

1. After considering item 1, capacity 2 can hold value 3.
2. After considering item 2, taking items 1 and 2 uses weight 2 + 3 = 5
   and gives value 3 + 4 = 7.
3. Item 3 alone gives value 5, and item 4 alone gives value 6.
   Neither is better than the value 7 already available.

Maximum value: 7
Selected items: 1 and 2
*/
