import java.util.ArrayList;
import java.util.List;

public class DFS {

    static void addDirectedEdge(List<List<Integer>> graph, int from, int to) {
        graph.get(from).add(to);
    }

    static void visit(int current, List<List<Integer>> graph, boolean[] visited) {
        visited[current] = true;
        System.out.print(current + " ");

        for (int neighbor : graph.get(current)) {
            if (!visited[neighbor]) {
                visit(neighbor, graph, visited);
            }
        }
    }

    static void printReachableNodes(List<List<Integer>> graph, int start) {
        boolean[] visited = new boolean[graph.size()];
        System.out.print("Reachable nodes from " + start + ": ");
        visit(start, graph, visited);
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
Dry run from vertex 0 (neighbors are checked in insertion order):
1. Visit 0, then follow its first edge to 1.
2. Visit 1, then follow its edge to 3.
3. Visit 3, then follow its edge to 4.
4. Visit 4. It has no outgoing edges, so return to 3, then 1, then 0.
5. Follow the remaining edge from 0 to 2.
6. Visit 2. Its edge to 3 is skipped because 3 was already visited.

Printed order: 0 1 3 4 2
*/
