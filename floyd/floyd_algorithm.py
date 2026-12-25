INFINITY = float("inf")


def all_pairs_shortest_paths(distances):
    vertex_count = len(distances)

    for intermediate in range(vertex_count):
        for start in range(vertex_count):
            for end in range(vertex_count):
                route_through_intermediate = (
                    distances[start][intermediate] + distances[intermediate][end]
                )
                if route_through_intermediate < distances[start][end]:
                    distances[start][end] = route_through_intermediate


def print_matrix(distances):
    for row in distances:
        for distance in row:
            if distance == INFINITY:
                print("INF", end=" ")
            else:
                print(distance, end=" ")
        print()


def main():
    # 0 on the diagonal, and INFINITY where there is no direct edge.
    distances = [
        [0, 4, 1, INFINITY, INFINITY],
        [4, 0, 2, 1, 7],
        [1, 2, 0, 5, INFINITY],
        [INFINITY, 1, 5, 0, 3],
        [INFINITY, 7, INFINITY, 3, 0],
    ]

    all_pairs_shortest_paths(distances)

    print("All-pairs shortest-distance matrix:")
    print_matrix(distances)


if __name__ == "__main__":
    main()


# Dry run (selected updates):
# 1. Initially, the direct distance from 0 to 3 is INF.
# 2. Using vertex 1 as an intermediate gives 0 -> 1 -> 3:
#    4 + 1 = 5, so distance[0][3] becomes 5.
# 3. Using vertex 2 as an intermediate gives 0 -> 2 -> 1:
#    1 + 2 = 3, improving distance[0][1] from 4 to 3.
# 4. Using vertex 3 as an intermediate gives 0 -> 3 -> 4:
#    5 + 3 = 8, so distance[0][4] becomes 8.
# 5. The algorithm checks every vertex as an intermediate in this way.
#
# Final shortest distances:
# 0 3 1 4 7
# 3 0 2 1 4
# 1 2 0 3 6
# 4 1 3 0 3
# 7 4 6 3 0
