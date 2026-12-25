def build_best_value_table(weights, values, capacity):
    item_count = len(weights)
    best_value = [[0] * (capacity + 1) for _ in range(item_count + 1)]

    for item in range(1, item_count + 1):
        weight = weights[item - 1]
        value = values[item - 1]

        for current_capacity in range(capacity + 1):
            # Start with the best value without this item.
            best_value[item][current_capacity] = best_value[item - 1][current_capacity]

            if weight <= current_capacity:
                value_with_item = value + best_value[item - 1][current_capacity - weight]
                if value_with_item > best_value[item][current_capacity]:
                    best_value[item][current_capacity] = value_with_item

    return best_value


def find_selected_items(best_value, weights, capacity):
    selected_items = []
    remaining_capacity = capacity

    # A value that differs from the row above means the item was taken.
    for item in range(len(weights), 0, -1):
        if best_value[item][remaining_capacity] != best_value[item - 1][remaining_capacity]:
            selected_items.append(item)
            remaining_capacity -= weights[item - 1]

    selected_items.reverse()
    return selected_items


def main():
    weights = [2, 3, 4, 5]
    values = [3, 4, 5, 6]
    capacity = 5
    best_value = build_best_value_table(weights, values, capacity)

    print("Maximum value:", best_value[len(weights)][capacity])
    print(
        "Selected items (1-based):",
        find_selected_items(best_value, weights, capacity),
    )


if __name__ == "__main__":
    main()


# Dry run:
# Items (weight, value): 1 (2, 3), 2 (3, 4), 3 (4, 5), 4 (5, 6).
# Capacity: 5.
#
# 1. After considering item 1, capacity 2 can hold value 3.
# 2. After considering item 2, taking items 1 and 2 uses weight 2 + 3 = 5
#    and gives value 3 + 4 = 7.
# 3. Item 3 alone gives value 5, and item 4 alone gives value 6.
#    Neither is better than the value 7 already available.
#
# Maximum value: 7
# Selected items: 1 and 2
