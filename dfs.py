def add_directed_edge(graph, start, end):
    graph[start].append(end)


def visit(current, graph, visited):
    visited[current] = True
    print(current, end=" ")

    for neighbor in graph[current]:
        if not visited[neighbor]:
            visit(neighbor, graph, visited)


def print_reachable_nodes(graph, start):
    visited = [False] * len(graph)
    print(f"Reachable nodes from {start}:", end=" ")
    visit(start, graph, visited)
    print()


def main():
    graph = [[] for _ in range(5)]

    add_directed_edge(graph, 0, 1)
    add_directed_edge(graph, 0, 2)
    add_directed_edge(graph, 1, 3)
    add_directed_edge(graph, 2, 3)
    add_directed_edge(graph, 3, 4)

    print_reachable_nodes(graph, 0)


if __name__ == "__main__":
    main()


# Dry run from vertex 0 (neighbors are checked in insertion order):
# 1. Visit 0, then follow its first edge to 1.
# 2. Visit 1, then follow its edge to 3.
# 3. Visit 3, then follow its edge to 4.
# 4. Visit 4. It has no outgoing edges, so return to 3, then 1, then 0.
# 5. Follow the remaining edge from 0 to 2.
# 6. Visit 2. Its edge to 3 is skipped because 3 was already visited.
#
# Printed order: 0 1 3 4 2
