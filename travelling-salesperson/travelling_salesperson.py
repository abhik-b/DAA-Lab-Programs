def search_exact_tour(distances, visited, current_tour, current_cost, best_cost, best_tour):
    """Try every remaining route and return the best (cost, tour) found."""
    current_city = current_tour[-1]

    if len(current_tour) == len(distances):
        complete_cost = current_cost + distances[current_city][0]
        if complete_cost < best_cost:
            return complete_cost, current_tour + [0]
        return best_cost, best_tour

    for next_city in range(1, len(distances)):
        if not visited[next_city]:
            visited[next_city] = True
            current_tour.append(next_city)
            best_cost, best_tour = search_exact_tour(
                distances,
                visited,
                current_tour,
                current_cost + distances[current_city][next_city],
                best_cost,
                best_tour,
            )
            current_tour.pop()
            visited[next_city] = False

    return best_cost, best_tour


def nearest_neighbor_tour(distances):
    city_count = len(distances)
    visited = [False] * city_count
    current_city = 0
    visited[current_city] = True
    tour = [current_city]

    for _ in range(1, city_count):
        nearest_city = -1
        for city in range(1, city_count):
            if not visited[city] and (
                nearest_city == -1
                or distances[current_city][city] < distances[current_city][nearest_city]
            ):
                nearest_city = city

        tour.append(nearest_city)
        visited[nearest_city] = True
        current_city = nearest_city

    tour.append(0)
    return tour


def tour_cost(distances, tour):
    total = 0
    for index in range(len(tour) - 1):
        total += distances[tour[index]][tour[index + 1]]
    return total


def format_tour(tour):
    # City 0 is A, city 1 is B, and so on.
    return " -> ".join(chr(ord("A") + city) for city in tour)


def main():
    # Symmetric distances satisfying the triangle inequality.
    distances = [
        [0, 1, 2, 3],
        [1, 0, 2, 2],
        [2, 2, 0, 2],
        [3, 2, 2, 0],
    ]

    visited = [False] * len(distances)
    visited[0] = True
    best_cost, best_tour = search_exact_tour(
        distances, visited, [0], 0, float("inf"), []
    )

    approximate_tour = nearest_neighbor_tour(distances)
    approximate_cost = tour_cost(distances, approximate_tour)
    absolute_error = approximate_cost - best_cost
    percentage_error = absolute_error * 100 / best_cost

    print("Optimal tour:", format_tour(best_tour))
    print("Optimal cost:", best_cost)
    print("Nearest-neighbor tour:", format_tour(approximate_tour))
    print("Approximate cost:", approximate_cost)
    print("Absolute error:", absolute_error)
    print(f"Percentage error: {percentage_error:.2f}%")


if __name__ == "__main__":
    main()


# Dry run (cities A, B, C, D):
# Distances: AB=1, AC=2, AD=3, BC=2, BD=2, CD=2.
#
# Exact search checks every route starting at A. One shortest route is
# A -> B -> D -> C -> A, with cost 1 + 2 + 2 + 2 = 7.
#
# Nearest neighbor:
# 1. From A, choose B (distance 1).
# 2. From B, C and D are both distance 2. The algorithm checks city order,
#    so it chooses C.
# 3. Then visit D and return to A.
#    Cost: A -> B -> C -> D -> A = 1 + 2 + 2 + 3 = 8.
#
# Absolute error: 8 - 7 = 1
# Percentage error: (1 / 7) * 100 = 14.29%
