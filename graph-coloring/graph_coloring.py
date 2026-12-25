def can_use_color(graph, colors, vertex, color):
    for neighbor in range(len(graph)):
        if graph[vertex][neighbor] == 1 and colors[neighbor] == color:
            return False
    return True


def color_graph(graph, color_count, colors, vertex):
    if vertex == len(graph):
        return True

    for color in range(1, color_count + 1):
        if can_use_color(graph, colors, vertex, color):
            colors[vertex] = color
            if color_graph(graph, color_count, colors, vertex + 1):
                return True
            colors[vertex] = 0  # Backtrack.

    return False


def main():
    # An undirected graph represented by an adjacency matrix.
    graph = [
        [0, 1, 1, 0],
        [1, 0, 1, 1],
        [1, 1, 0, 1],
        [0, 1, 1, 0],
    ]
    color_names = ["", "Red", "Green", "Blue"]
    colors = [0] * len(graph)
    color_count = 3

    if color_graph(graph, color_count, colors, 0):
        print("One valid coloring:")
        for vertex in range(len(colors)):
            print(f"Vertex {vertex}: {color_names[colors[vertex]]}")
    else:
        print(f"The graph cannot be colored with {color_count} colors.")


if __name__ == "__main__":
    main()


# Dry run:
# 1. Give vertex 0 Red.
# 2. Vertex 1 is adjacent to 0, so give it Green.
# 3. Vertex 2 is adjacent to both 0 and 1, so it needs Blue.
# 4. Vertex 3 is adjacent to vertices 1 and 2, so Red is available.
#
# Result: vertex colors are [Red, Green, Blue, Red].
