public class DijkstraAlgorithm {
    private static final int INFINITY = Integer.MAX_VALUE;

    static int findClosestUnvisited(int[] distances, boolean[] visited) {
        int closestVertex = -1;
        int shortestDistance = INFINITY;

        for (int vertex = 0; vertex < distances.length; vertex++) {
            if (!visited[vertex] && distances[vertex] < shortestDistance) {
                shortestDistance = distances[vertex];
                closestVertex = vertex;
            }
        }

        return closestVertex;
    }

    static int[] shortestPaths(int[][] graph, int source) {
        int vertexCount = graph.length;
        int[] distances = new int[vertexCount];
        boolean[] visited = new boolean[vertexCount];

        for (int vertex = 0; vertex < vertexCount; vertex++) {
            distances[vertex] = INFINITY;
        }
        distances[source] = 0;

        for (int count = 0; count < vertexCount; count++) {
            int current = findClosestUnvisited(distances, visited);
            if (current == -1) {
                break;
            }

            visited[current] = true;

            for (int neighbor = 0; neighbor < vertexCount; neighbor++) {
                int edgeWeight = graph[current][neighbor];
                if (!visited[neighbor]
                        && edgeWeight >= 0
                        && distances[current] != INFINITY
                        && distances[current] + edgeWeight < distances[neighbor]) {
                    distances[neighbor] = distances[current] + edgeWeight;
                }
            }
        }

        return distances;
    }

    public static void main(String[] args) {
        // An undirected graph with non-negative weights; -1 means no edge.
        int[][] graph = {
                {0, 4, 1, -1, -1},
                {4, 0, 2, 1, 7},
                {1, 2, 0, 5, -1},
                {-1, 1, 5, 0, 3},
                {-1, 7, -1, 3, 0}
        };
        int source = 0;
        int[] distances = shortestPaths(graph, source);

        System.out.println("Shortest distances from vertex " + source + ":");
        for (int vertex = 0; vertex < distances.length; vertex++) {
            String distance = distances[vertex] == INFINITY
                    ? "unreachable"
                    : String.valueOf(distances[vertex]);
            System.out.println(source + " to " + vertex + ": " + distance);
        }
    }
}

/*
Dry run from source vertex 0:
1. Start with distances [0, infinity, infinity, infinity, infinity].
2. Visit 0. Its edges give distances [0, 4, 1, infinity, infinity].
3. Visit 2 (distance 1). The route to 1 improves from 4 to 3;
   the route to 3 becomes 6. Distances: [0, 3, 1, 6, infinity].
4. Visit 1 (distance 3). The route to 3 improves from 6 to 4;
   the route to 4 becomes 10. Distances: [0, 3, 1, 4, 10].
5. Visit 3 (distance 4). The route to 4 improves from 10 to 7.
6. Visit 4. No distances improve.

Final distances: [0, 3, 1, 4, 7]
*/
