from collections import deque


def add_directed_edge(graph, start, end):
    graph[start].append(end)


def print_reachable_nodes(graph, start):
    visited = [False] * len(graph)
    queue = deque()

    visited[start] = True
    queue.append(start)

    print(f"Reachable nodes from {start}:", end=" ")
    while queue:
        current = queue.popleft()
        print(current, end=" ")

        for neighbor in graph[current]:
            if not visited[neighbor]:
                visited[neighbor] = True
                queue.append(neighbor)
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


# Dry run from vertex 0:
# 1. Put 0 in the queue. Queue: [0]
# 2. Visit 0; add its neighbors 1 and 2. Queue: [1, 2]
# 3. Visit 1; add its unvisited neighbor 3. Queue: [2, 3]
# 4. Visit 2; 3 is already marked visited. Queue: [3]
# 5. Visit 3; add neighbor 4. Queue: [4]
# 6. Visit 4; there are no more neighbors.
#
# Printed order: 0 1 2 3 4
