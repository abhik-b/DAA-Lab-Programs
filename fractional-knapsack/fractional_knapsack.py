class Item:
    def __init__(self, number, weight, value):
        self.number = number
        self.weight = weight
        self.value = value

    def value_per_weight(self):
        return self.value / self.weight


def fill_knapsack(items, capacity):
    items.sort(key=Item.value_per_weight, reverse=True)

    total_value = 0
    remaining_capacity = capacity

    print("Items taken:")
    for item in items:
        if remaining_capacity == 0:
            break

        weight_taken = min(item.weight, remaining_capacity)
        fraction_taken = weight_taken / item.weight
        value_taken = item.value * fraction_taken

        print(
            f"Item {item.number}: {fraction_taken:.2f} of the item, "
            f"value {value_taken:.2f}"
        )
        total_value += value_taken
        remaining_capacity -= weight_taken

    return total_value


def main():
    items = [Item(1, 10, 60), Item(2, 20, 100), Item(3, 30, 120)]
    capacity = 50

    maximum_value = fill_knapsack(items, capacity)
    print(f"Maximum value: {maximum_value:.2f}")


if __name__ == "__main__":
    main()


# Dry run:
# Items (weight, value, value per weight):
# 1 (10, 60, 6), 2 (20, 100, 5), 3 (30, 120, 4).
# Capacity: 50.
#
# 1. Take all of item 1: weight 10, value 60. Remaining capacity: 40.
# 2. Take all of item 2: weight 20, value 100. Remaining capacity: 20.
# 3. Take 20/30 = 2/3 of item 3: value = 120 * 2/3 = 80.
#
# Total value: 60 + 100 + 80 = 240
