NO_EDGE = -1
INFINITY = float("inf")


def find_cheapest_vertex(key, in_tree):
    cheapest_vertex = -1
    cheapest_key = INFINITY

    for vertex in range(len(key)):
        if not in_tree[vertex] and key[vertex] < cheapest_key:
            cheapest_key = key[vertex]
            cheapest_vertex = vertex

    return cheapest_vertex


def print_minimum_spanning_tree(graph):
    vertex_count = len(graph)
    parent = [-1] * vertex_count
    key = [INFINITY] * vertex_count
    in_tree = [False] * vertex_count
    key[0] = 0

    for _ in range(vertex_count):
        current = find_cheapest_vertex(key, in_tree)
        if current == -1:
            print("The graph is disconnected; no spanning tree exists.")
            return

        in_tree[current] = True

        for neighbor in range(vertex_count):
            edge_weight = graph[current][neighbor]
            if (
                not in_tree[neighbor]
                and edge_weight != NO_EDGE
                and edge_weight < key[neighbor]
            ):
                parent[neighbor] = current
                key[neighbor] = edge_weight

    total_cost = 0
    print("Edges in the minimum spanning tree:")
    for vertex in range(1, vertex_count):
        print(f"{parent[vertex]} - {vertex} : {key[vertex]}")
        total_cost += key[vertex]
    print("Total cost:", total_cost)


def main():
    # An undirected weighted graph; -1 means there is no edge.
    graph = [
        [0, 4, 1, -1, -1],
        [4, 0, 2, 1, 7],
        [1, 2, 0, 5, -1],
        [-1, 1, 5, 0, 3],
        [-1, 7, -1, 3, 0],
    ]

    print_minimum_spanning_tree(graph)


if __name__ == "__main__":
    main()


# Dry run starting with vertex 0:
# 1. Add 0 to the tree. Cheapest connecting edges are 0-1 (4) and 0-2 (1).
# 2. Add 2 using edge 0-2 (1). Improve the connection to 1 to weight 2;
#    vertex 3 can be connected with weight 5.
# 3. Add 1 using edge 2-1 (2). Improve the connection to 3 to weight 1;
#    vertex 4 can be connected with weight 7.
# 4. Add 3 using edge 1-3 (1). Improve the connection to 4 to weight 3.
# 5. Add 4 using edge 3-4 (3).
#
# Chosen edges: 0-2, 2-1, 1-3, 3-4
# Total cost: 1 + 2 + 1 + 3 = 7
