import java.util.*;

public class MSTEdgeRemoval {

    public static void main(String[] args) {
        System.out.println("=".repeat(70));
        System.out.println("MST EDGE REMOVAL AND REPLACEMENT DEMONSTRATION");
        System.out.println("=".repeat(70));
        System.out.println();


        Graph graph = createSampleGraph();

        System.out.println("Building Minimum Spanning Tree using Kruskal's Algorithm");
        System.out.println("-".repeat(70));
        List<Edge> mst = graph.buildMST();

        System.out.println("\nOriginal MST Edges:");
        displayEdges(mst);
        System.out.println("\nTotal MST Weight: " + graph.calculateMSTWeight(mst));
        System.out.println();

        System.out.println("=".repeat(70));
        System.out.println("Removing an Edge from the MST");
        System.out.println("-".repeat(70));

        if (mst.isEmpty()) {
            System.out.println("Error: MST is empty!");
            return;
        }

        Edge removedEdge = findMaxWeightEdge(mst);
        mst.remove(removedEdge);

        System.out.println("\nRemoved Edge: " + removedEdge);
        System.out.println("\nRemaining MST Edges after removal:");
        displayEdges(mst);
        System.out.println();

        System.out.println("=".repeat(70));
        System.out.println("Analyzing components after Edge Removal");
        System.out.println("-".repeat(70));

        Map<Integer, Set<Integer>> components = graph.findComponents(mst);
        System.out.println("\nNumber of components: " + components.size());

        int compNum = 1;
        for (Map.Entry<Integer, Set<Integer>> entry : components.entrySet()) {
            System.out.println("Component " + compNum + ": " +
                    sortedVertices(entry.getValue()));
            compNum++;
        }
        System.out.println();

        System.out.println("=".repeat(70));
        System.out.println("Finding replacement edge to reconnect components");
        System.out.println("-".repeat(70));

        Edge replacementEdge = graph.findReplacementEdge(mst, removedEdge);

        if (replacementEdge != null) {
            System.out.println("\nReplacement Edge Found: " + replacementEdge);
            mst.add(replacementEdge);

            System.out.println("\n✓ Graph reconnected successfully!");
            System.out.println("\nNew MST Edges:");
            displayEdges(mst);
            System.out.println("\nNew Total MST Weight: " + graph.calculateMSTWeight(mst));

            Map<Integer, Set<Integer>> newComponents = graph.findComponents(mst);
            System.out.println("\nVerification: Number of components = " + newComponents.size());
            if (newComponents.size() == 1) {
                System.out.println("✓ Tree is connected!");
            } else {
                System.out.println("✗ Tree is still disconnected!");
            }
        } else {
            System.out.println("\n✗ No replacement edge found!");
            System.out.println("The graph cannot be reconnected into a single tree.");
        }

        System.out.println();
        System.out.println("=".repeat(70));
        System.out.println("DEMONSTRATION COMPLETE");
        System.out.println("=".repeat(70));
    }

    private static Graph createSampleGraph() {
        Graph graph = new Graph(6);

        graph.addEdge(0, 1, 4);
        graph.addEdge(0, 2, 3);
        graph.addEdge(1, 2, 1);
        graph.addEdge(1, 3, 2);
        graph.addEdge(2, 3, 4);
        graph.addEdge(3, 4, 2);
        graph.addEdge(3, 5, 6);
        graph.addEdge(4, 5, 3);
        graph.addEdge(2, 4, 5);

        System.out.println("Sample Graph Created:");
        System.out.println("Vertices: 6 (labeled 0-5)");
        System.out.println("All Edges:");
        displayEdges(graph.getEdges());
        System.out.println();

        return graph;
    }

    private static void displayEdges(List<Edge> edges) {
        if (edges.isEmpty()) {
            System.out.println("  (No edges)");
            return;
        }

        for (int i = 0; i < edges.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + edges.get(i));
        }
    }

    private static Edge findMaxWeightEdge(List<Edge> edges) {
        Edge maxEdge = edges.get(0);
        for (Edge edge : edges) {
            if (edge.weight > maxEdge.weight) {
                maxEdge = edge;
            }
        }
        return maxEdge;
    }

    private static String sortedVertices(Set<Integer> vertices) {
        List<Integer> sorted = new ArrayList<>(vertices);
        Collections.sort(sorted);
        return sorted.toString();
    }
}