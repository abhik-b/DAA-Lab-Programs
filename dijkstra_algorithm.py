INFINITY = float("inf")


def find_closest_unvisited(distances, visited):
    closest_vertex = -1
    shortest_distance = INFINITY

    for vertex in range(len(distances)):
        if not visited[vertex] and distances[vertex] < shortest_distance:
            shortest_distance = distances[vertex]
            closest_vertex = vertex

    return closest_vertex


def shortest_paths(graph, source):
    vertex_count = len(graph)
    distances = [INFINITY] * vertex_count
    visited = [False] * vertex_count
    distances[source] = 0

    for _ in range(vertex_count):
        current = find_closest_unvisited(distances, visited)
        if current == -1:
            break

        visited[current] = True

        for neighbor in range(vertex_count):
            edge_weight = graph[current][neighbor]
            if not visited[neighbor] and edge_weight >= 0:
                new_distance = distances[current] + edge_weight
                if new_distance < distances[neighbor]:
                    distances[neighbor] = new_distance

    return distances


def main():
    # An undirected graph with non-negative weights; -1 means no edge.
    graph = [
        [0, 4, 1, -1, -1],
        [4, 0, 2, 1, 7],
        [1, 2, 0, 5, -1],
        [-1, 1, 5, 0, 3],
        [-1, 7, -1, 3, 0],
    ]
    source = 0
    distances = shortest_paths(graph, source)

    print(f"Shortest distances from vertex {source}:")
    for vertex in range(len(distances)):
        if distances[vertex] == INFINITY:
            print(f"{source} to {vertex}: unreachable")
        else:
            print(f"{source} to {vertex}: {distances[vertex]}")


if __name__ == "__main__":
    main()


# Dry run from source vertex 0:
# 1. Start with distances [0, infinity, infinity, infinity, infinity].
# 2. Visit 0. Its edges give distances [0, 4, 1, infinity, infinity].
# 3. Visit 2 (distance 1). The route to 1 improves from 4 to 3;
#    the route to 3 becomes 6. Distances: [0, 3, 1, 6, infinity].
# 4. Visit 1 (distance 3). The route to 3 improves from 6 to 4;
#    the route to 4 becomes 10. Distances: [0, 3, 1, 4, 10].
# 5. Visit 3 (distance 4). The route to 4 improves from 10 to 7.
# 6. Visit 4. No distances improve.
#
# Final distances: [0, 3, 1, 4, 7]
