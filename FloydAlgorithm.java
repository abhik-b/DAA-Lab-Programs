public class FloydAlgorithm {
    private static final int INFINITY = 1_000_000;

    static void allPairsShortestPaths(int[][] distances) {
        int vertexCount = distances.length;

        for (int intermediate = 0; intermediate < vertexCount; intermediate++) {
            for (int from = 0; from < vertexCount; from++) {
                for (int to = 0; to < vertexCount; to++) {
                    if (distances[from][intermediate] != INFINITY
                            && distances[intermediate][to] != INFINITY) {
                        int routeThroughIntermediate =
                                distances[from][intermediate] + distances[intermediate][to];
                        if (routeThroughIntermediate < distances[from][to]) {
                            distances[from][to] = routeThroughIntermediate;
                        }
                    }
                }
            }
        }
    }

    static void printMatrix(int[][] distances) {
        for (int[] row : distances) {
            for (int distance : row) {
                if (distance == INFINITY) {
                    System.out.print("INF ");
                } else {
                    System.out.print(distance + " ");
                }
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        // 0 on the diagonal, and INFINITY where there is no direct edge.
        int[][] distances = {
                {0, 4, 1, INFINITY, INFINITY},
                {4, 0, 2, 1, 7},
                {1, 2, 0, 5, INFINITY},
                {INFINITY, 1, 5, 0, 3},
                {INFINITY, 7, INFINITY, 3, 0}
        };

        allPairsShortestPaths(distances);

        System.out.println("All-pairs shortest-distance matrix:");
        printMatrix(distances);
    }
}

/*
Dry run (selected updates):
1. Initially, the direct distance from 0 to 3 is INF.
2. Using vertex 1 as an intermediate gives 0 -> 1 -> 3:
   4 + 1 = 5, so distance[0][3] becomes 5.
3. Using vertex 2 as an intermediate gives 0 -> 2 -> 1:
   1 + 2 = 3, improving distance[0][1] from 4 to 3.
4. Using vertex 3 as an intermediate gives 0 -> 3 -> 4:
   5 + 3 = 8, so distance[0][4] becomes 8.
5. The algorithm checks every vertex as an intermediate in this way.

Final shortest distances:
0 3 1 4 7
3 0 2 1 4
1 2 0 3 6
4 1 3 0 3
7 4 6 3 0
*/
