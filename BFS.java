import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class BFS {

    static void addDirectedEdge(List<List<Integer>> graph, int from, int to) {
        graph.get(from).add(to);
    }

    static void printReachableNodes(List<List<Integer>> graph, int start) {
        boolean[] visited = new boolean[graph.size()];
        Queue<Integer> queue = new ArrayDeque<>();

        visited[start] = true;
        queue.add(start);

        System.out.print("Reachable nodes from " + start + ": ");
        while (!queue.isEmpty()) {
            int current = queue.remove();
            System.out.print(current + " ");

            for (int neighbor : graph.get(current)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.add(neighbor);
                }
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int vertex = 0; vertex < 5; vertex++) {
            graph.add(new ArrayList<>());
        }

        addDirectedEdge(graph, 0, 1);
        addDirectedEdge(graph, 0, 2);
        addDirectedEdge(graph, 1, 3);
        addDirectedEdge(graph, 2, 3);
        addDirectedEdge(graph, 3, 4);

        printReachableNodes(graph, 0);
    }
}

/*
Dry run from vertex 0:
1. Put 0 in the queue. Queue: [0]
2. Visit 0; add its neighbors 1 and 2. Queue: [1, 2]
3. Visit 1; add its unvisited neighbor 3. Queue: [2, 3]
4. Visit 2; 3 is already marked visited. Queue: [3]
5. Visit 3; add neighbor 4. Queue: [4]
6. Visit 4; there are no more neighbors.

Printed order: 0 1 2 3 4
*/
