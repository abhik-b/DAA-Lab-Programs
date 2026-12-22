import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class KruskalAlgorithm {

    static class Edge {
        int from;
        int to;
        int weight;

        Edge(int from, int to, int weight) {
            this.from = from;
            this.to = to;
            this.weight = weight;
        }
    }

    static int findRoot(int[] parent, int vertex) {
        if (parent[vertex] != vertex) {
            parent[vertex] = findRoot(parent, parent[vertex]);
        }
        return parent[vertex];
    }

    static boolean joinSets(int[] parent, int first, int second) {
        int firstRoot = findRoot(parent, first);
        int secondRoot = findRoot(parent, second);

        if (firstRoot == secondRoot) {
            return false;
        }

        parent[firstRoot] = secondRoot;
        return true;
    }

    static void printMinimumSpanningTree(int vertexCount, List<Edge> edges) {
        edges.sort(Comparator.comparingInt(edge -> edge.weight));

        int[] parent = new int[vertexCount];
        for (int vertex = 0; vertex < vertexCount; vertex++) {
            parent[vertex] = vertex;
        }

        int edgeCount = 0;
        int totalCost = 0;
        System.out.println("Edges in the minimum spanning tree:");

        for (Edge edge : edges) {
            if (joinSets(parent, edge.from, edge.to)) {
                System.out.println(edge.from + " - " + edge.to + " : " + edge.weight);
                totalCost += edge.weight;
                edgeCount++;

                if (edgeCount == vertexCount - 1) {
                    break;
                }
            }
        }

        if (edgeCount != vertexCount - 1) {
            System.out.println("The graph is disconnected; no spanning tree exists.");
        } else {
            System.out.println("Total cost: " + totalCost);
        }
    }

    public static void main(String[] args) {
        int vertexCount = 5;
        List<Edge> edges = new ArrayList<>();
        edges.add(new Edge(0, 1, 4));
        edges.add(new Edge(0, 2, 1));
        edges.add(new Edge(1, 2, 2));
        edges.add(new Edge(1, 3, 1));
        edges.add(new Edge(2, 3, 5));
        edges.add(new Edge(1, 4, 7));
        edges.add(new Edge(3, 4, 3));

        printMinimumSpanningTree(vertexCount, edges);
    }
}

/*
Dry run:
1. Sort edges by weight: (0,2,1), (1,3,1), (1,2,2),
   (3,4,3), (0,1,4), (2,3,5), (1,4,7).
2. Add (0,2,1): it connects two separate components. Cost = 1.
3. Add (1,3,1): it connects two separate components. Cost = 2.
4. Add (1,2,2): it joins those components. Cost = 4.
5. Add (3,4,3): vertex 4 joins the tree. Cost = 7.
6. The tree now has 5 - 1 = 4 edges, so stop.

Minimum spanning tree cost: 7
*/
