public class TravellingSalesperson {
    private static int bestCost;
    private static int[] bestTour;

    static void searchExactTour(
            int[][] distances, boolean[] visited, int[] currentTour,
            int currentCity, int visitedCount, int currentCost) {
        if (visitedCount == distances.length) {
            int completeCost = currentCost + distances[currentCity][0];
            if (completeCost < bestCost) {
                bestCost = completeCost;
                bestTour = currentTour.clone();
                bestTour[distances.length] = 0;
            }
            return;
        }

        for (int nextCity = 1; nextCity < distances.length; nextCity++) {
            if (!visited[nextCity]) {
                visited[nextCity] = true;
                currentTour[visitedCount] = nextCity;
                searchExactTour(
                        distances, visited, currentTour, nextCity,
                        visitedCount + 1, currentCost + distances[currentCity][nextCity]);
                visited[nextCity] = false;
            }
        }
    }

    static int[] nearestNeighborTour(int[][] distances) {
        int cityCount = distances.length;
        int[] tour = new int[cityCount + 1];
        boolean[] visited = new boolean[cityCount];
        int currentCity = 0;
        visited[currentCity] = true;
        tour[0] = currentCity;

        for (int position = 1; position < cityCount; position++) {
            int nearestCity = -1;
            for (int city = 1; city < cityCount; city++) {
                if (!visited[city]
                        && (nearestCity == -1
                        || distances[currentCity][city] < distances[currentCity][nearestCity])) {
                    nearestCity = city;
                }
            }

            tour[position] = nearestCity;
            visited[nearestCity] = true;
            currentCity = nearestCity;
        }

        tour[cityCount] = 0;
        return tour;
    }

    static int tourCost(int[][] distances, int[] tour) {
        int total = 0;
        for (int index = 0; index < tour.length - 1; index++) {
            total += distances[tour[index]][tour[index + 1]];
        }
        return total;
    }

    static void printTour(int[] tour) {
        for (int index = 0; index < tour.length; index++) {
            System.out.print((char) ('A' + tour[index]));
            if (index < tour.length - 1) {
                System.out.print(" -> ");
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        // Symmetric distances satisfying the triangle inequality.
        int[][] distances = {
                {0, 1, 2, 3},
                {1, 0, 2, 2},
                {2, 2, 0, 2},
                {3, 2, 2, 0}
        };

        bestCost = Integer.MAX_VALUE;
        bestTour = new int[distances.length + 1];
        boolean[] visited = new boolean[distances.length];
        int[] currentTour = new int[distances.length + 1];
        visited[0] = true;
        currentTour[0] = 0;
        searchExactTour(distances, visited, currentTour, 0, 1, 0);

        int[] approximateTour = nearestNeighborTour(distances);
        int approximateCost = tourCost(distances, approximateTour);
        int absoluteError = approximateCost - bestCost;
        double percentageError = absoluteError * 100.0 / bestCost;

        System.out.print("Optimal tour: ");
        printTour(bestTour);
        System.out.println("Optimal cost: " + bestCost);

        System.out.print("Nearest-neighbor tour: ");
        printTour(approximateTour);
        System.out.println("Approximate cost: " + approximateCost);
        System.out.println("Absolute error: " + absoluteError);
        System.out.printf("Percentage error: %.2f%%%n", percentageError);
    }
}

/*
Dry run (cities A, B, C, D):
Distances: AB=1, AC=2, AD=3, BC=2, BD=2, CD=2.

Exact search checks every route starting at A. One shortest route is
A -> B -> D -> C -> A, with cost 1 + 2 + 2 + 2 = 7.

Nearest neighbor:
1. From A, choose B (distance 1).
2. From B, C and D are both distance 2. The algorithm checks city order,
   so it chooses C.
3. Then visit D and return to A.
   Cost: A -> B -> C -> D -> A = 1 + 2 + 2 + 3 = 8.

Absolute error: 8 - 7 = 1
Percentage error: (1 / 7) * 100 = 14.29%
*/
