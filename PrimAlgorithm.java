public class PrimAlgorithm {
    private static final int NO_EDGE = -1;
    private static final int INFINITY = Integer.MAX_VALUE;

    static int findCheapestVertex(int[] key, boolean[] inTree) {
        int cheapestVertex = -1;
        int cheapestKey = INFINITY;

        for (int vertex = 0; vertex < key.length; vertex++) {
            if (!inTree[vertex] && key[vertex] < cheapestKey) {
                cheapestKey = key[vertex];
                cheapestVertex = vertex;
            }
        }

        return cheapestVertex;
    }

    static void printMinimumSpanningTree(int[][] graph) {
        int vertexCount = graph.length;
        int[] parent = new int[vertexCount];
        int[] key = new int[vertexCount];
        boolean[] inTree = new boolean[vertexCount];

        for (int vertex = 0; vertex < vertexCount; vertex++) {
            key[vertex] = INFINITY;
            parent[vertex] = -1;
        }
        key[0] = 0;

        for (int count = 0; count < vertexCount; count++) {
            int current = findCheapestVertex(key, inTree);
            if (current == -1) {
                System.out.println("The graph is disconnected; no spanning tree exists.");
                return;
            }

            inTree[current] = true;

            for (int neighbor = 0; neighbor < vertexCount; neighbor++) {
                int edgeWeight = graph[current][neighbor];
                if (!inTree[neighbor]
                        && edgeWeight != NO_EDGE
                        && edgeWeight < key[neighbor]) {
                    parent[neighbor] = current;
                    key[neighbor] = edgeWeight;
                }
            }
        }

        int totalCost = 0;
        System.out.println("Edges in the minimum spanning tree:");
        for (int vertex = 1; vertex < vertexCount; vertex++) {
            System.out.println(parent[vertex] + " - " + vertex + " : " + key[vertex]);
            totalCost += key[vertex];
        }
        System.out.println("Total cost: " + totalCost);
    }

    public static void main(String[] args) {
        // An undirected weighted graph; -1 means there is no edge.
        int[][] graph = {
                {0, 4, 1, -1, -1},
                {4, 0, 2, 1, 7},
                {1, 2, 0, 5, -1},
                {-1, 1, 5, 0, 3},
                {-1, 7, -1, 3, 0}
        };

        printMinimumSpanningTree(graph);
    }
}

/*
Dry run starting with vertex 0:
1. Add 0 to the tree. Cheapest connecting edges are 0-1 (4) and 0-2 (1).
2. Add 2 using edge 0-2 (1). Improve the connection to 1 to weight 2;
   vertex 3 can be connected with weight 5.
3. Add 1 using edge 2-1 (2). Improve the connection to 3 to weight 1;
   vertex 4 can be connected with weight 7.
4. Add 3 using edge 1-3 (1). Improve the connection to 4 to weight 3.
5. Add 4 using edge 3-4 (3).

Chosen edges: 0-2, 2-1, 1-3, 3-4
Total cost: 1 + 2 + 1 + 3 = 7
*/
