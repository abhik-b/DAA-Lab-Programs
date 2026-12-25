import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class FractionalKnapsack {

    static class Item {
        int number;
        double weight;
        double value;

        Item(int number, double weight, double value) {
            this.number = number;
            this.weight = weight;
            this.value = value;
        }

        double valuePerWeight() {
            return value / weight;
        }
    }

    static double fillKnapsack(List<Item> items, double capacity) {
        items.sort(Comparator.comparingDouble(Item::valuePerWeight).reversed());

        double totalValue = 0;
        double remainingCapacity = capacity;

        System.out.println("Items taken:");
        for (Item item : items) {
            if (remainingCapacity == 0) {
                break;
            }

            double weightTaken = Math.min(item.weight, remainingCapacity);
            double fractionTaken = weightTaken / item.weight;
            double valueTaken = item.value * fractionTaken;

            System.out.printf("Item %d: %.2f of the item, value %.2f%n",
                    item.number, fractionTaken, valueTaken);
            totalValue += valueTaken;
            remainingCapacity -= weightTaken;
        }

        return totalValue;
    }

    public static void main(String[] args) {
        List<Item> items = new ArrayList<>();
        items.add(new Item(1, 10, 60));
        items.add(new Item(2, 20, 100));
        items.add(new Item(3, 30, 120));
        double capacity = 50;

        double maximumValue = fillKnapsack(items, capacity);
        System.out.printf("Maximum value: %.2f%n", maximumValue);
    }
}

/*
Dry run:
Items (weight, value, value per weight):
1 (10, 60, 6), 2 (20, 100, 5), 3 (30, 120, 4).
Capacity: 50.

1. Take all of item 1: weight 10, value 60. Remaining capacity: 40.
2. Take all of item 2: weight 20, value 100. Remaining capacity: 20.
3. Take 20/30 = 2/3 of item 3: value = 120 * 2/3 = 80.

Total value: 60 + 100 + 80 = 240
*/
