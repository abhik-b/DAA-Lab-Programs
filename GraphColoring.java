public class GraphColoring {

    static boolean canUseColor(int[][] graph, int[] colors, int vertex, int color) {
        for (int neighbor = 0; neighbor < graph.length; neighbor++) {
            if (graph[vertex][neighbor] == 1 && colors[neighbor] == color) {
                return false;
            }
        }
        return true;
    }

    static boolean colorGraph(int[][] graph, int colorCount, int[] colors, int vertex) {
        if (vertex == graph.length) {
            return true;
        }

        for (int color = 1; color <= colorCount; color++) {
            if (canUseColor(graph, colors, vertex, color)) {
                colors[vertex] = color;
                if (colorGraph(graph, colorCount, colors, vertex + 1)) {
                    return true;
                }
                colors[vertex] = 0;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        // An undirected graph represented by an adjacency matrix.
        int[][] graph = {
                {0, 1, 1, 0},
                {1, 0, 1, 1},
                {1, 1, 0, 1},
                {0, 1, 1, 0}
        };
        String[] colorNames = {"", "Red", "Green", "Blue"};
        int[] colors = new int[graph.length];
        int colorCount = 3;

        if (colorGraph(graph, colorCount, colors, 0)) {
            System.out.println("One valid coloring:");
            for (int vertex = 0; vertex < colors.length; vertex++) {
                System.out.println("Vertex " + vertex + ": " + colorNames[colors[vertex]]);
            }
        } else {
            System.out.println("The graph cannot be colored with " + colorCount + " colors.");
        }
    }
}

/*
Dry run:
1. Give vertex 0 Red.
2. Vertex 1 is adjacent to 0, so give it Green.
3. Vertex 2 is adjacent to both 0 and 1, so it needs Blue.
4. Vertex 3 is adjacent to vertices 1 and 2, so Red is available.

Result: vertex colors are [Red, Green, Blue, Red].
*/
