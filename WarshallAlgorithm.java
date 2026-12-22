public class WarshallAlgorithm {

    static void transitiveClosure(int[][] reachability) {
        int vertexCount = reachability.length;

        for (int intermediate = 0; intermediate < vertexCount; intermediate++) {
            for (int from = 0; from < vertexCount; from++) {
                for (int to = 0; to < vertexCount; to++) {
                    if (reachability[from][intermediate] == 1
                            && reachability[intermediate][to] == 1) {
                        reachability[from][to] = 1;
                    }
                }
            }
        }
    }

    static void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            for (int value : row) {
                System.out.print(value + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        // The diagonal is 1 because every vertex is reachable from itself.
        int[][] reachability = {
                {1, 1, 0, 0},
                {0, 1, 1, 0},
                {0, 0, 1, 1},
                {0, 0, 0, 1}
        };

        transitiveClosure(reachability);

        System.out.println("Transitive closure:");
        printMatrix(reachability);
    }
}

/*
Dry run:
Initial reachability:
1 1 0 0
0 1 1 0
0 0 1 1
0 0 0 1

1. Use vertex 0 as an intermediate:
   No new path is found.
2. Use vertex 1 as an intermediate:
   Since 0 reaches 1 and 1 reaches 2, mark 0 -> 2.
3. Use vertex 2 as an intermediate:
   Since 0 and 1 reach 2, and 2 reaches 3, mark 0 -> 3 and 1 -> 3.
4. Use vertex 3 as an intermediate:
   No new path is found.

Final closure:
1 1 1 1
0 1 1 1
0 0 1 1
0 0 0 1
*/
