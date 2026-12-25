def find_root(parent, vertex):
    if parent[vertex] != vertex:
        parent[vertex] = find_root(parent, parent[vertex])
    return parent[vertex]


def join_sets(parent, first, second):
    first_root = find_root(parent, first)
    second_root = find_root(parent, second)

    if first_root == second_root:
        return False

    parent[first_root] = second_root
    return True


def print_minimum_spanning_tree(vertex_count, edges):
    # Each edge is (start, end, weight); sort by weight.
    sorted_edges = sorted(edges, key=lambda edge: edge[2])

    # Every vertex starts in its own set.
    parent = list(range(vertex_count))

    edge_count = 0
    total_cost = 0
    print("Edges in the minimum spanning tree:")

    for start, end, weight in sorted_edges:
        if join_sets(parent, start, end):
            print(f"{start} - {end} : {weight}")
            total_cost += weight
            edge_count += 1

            if edge_count == vertex_count - 1:
                break

    if edge_count != vertex_count - 1:
        print("The graph is disconnected; no spanning tree exists.")
    else:
        print("Total cost:", total_cost)


def main():
    vertex_count = 5
    edges = [
        (0, 1, 4),
        (0, 2, 1),
        (1, 2, 2),
        (1, 3, 1),
        (2, 3, 5),
        (1, 4, 7),
        (3, 4, 3),
    ]

    print_minimum_spanning_tree(vertex_count, edges)


if __name__ == "__main__":
    main()


# Dry run:
# 1. Sort edges by weight: (0,2,1), (1,3,1), (1,2,2),
#    (3,4,3), (0,1,4), (2,3,5), (1,4,7).
# 2. Add (0,2,1): it connects two separate components. Cost = 1.
# 3. Add (1,3,1): it connects two separate components. Cost = 2.
# 4. Add (1,2,2): it joins those components. Cost = 4.
# 5. Add (3,4,3): vertex 4 joins the tree. Cost = 7.
# 6. The tree now has 5 - 1 = 4 edges, so stop.
#
# Minimum spanning tree cost: 7
