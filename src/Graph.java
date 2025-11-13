import java.util.*;

public class Graph {
    private int vertices;
    private List<Edge> edges;

    public Graph(int vertices) {
        this.vertices = vertices;
        this.edges = new ArrayList<>();
    }

    public void addEdge(int src, int dest, int weight) {
        edges.add(new Edge(src, dest, weight));
    }

    public int getVertices() {
        return vertices;
    }

    public List<Edge> getEdges() {
        return edges;
    }

    private int find(int[] parent, int i) {
        if (parent[i] != i) {
            parent[i] = find(parent, parent[i]);
        }
        return parent[i];
    }

    private void union(int[] parent, int[] rank, int x, int y) {
        int xroot = find(parent, x);
        int yroot = find(parent, y);

        if (rank[xroot] < rank[yroot]) {
            parent[xroot] = yroot;
        } else if (rank[xroot] > rank[yroot]) {
            parent[yroot] = xroot;
        } else {
            parent[yroot] = xroot;
            rank[xroot]++;
        }
    }

    // Kruskal's algorithm
    public List<Edge> buildMST() {
        List<Edge> mst = new ArrayList<>();
        Collections.sort(edges);

        int[] parent = new int[vertices];
        int[] rank = new int[vertices];

        for (int i = 0; i < vertices; i++) {
            parent[i] = i;
            rank[i] = 0;
        }

        int edgeCount = 0;
        int index = 0;

        while (edgeCount < vertices - 1 && index < edges.size()) {
            Edge nextEdge = edges.get(index++);

            int x = find(parent, nextEdge.src);
            int y = find(parent, nextEdge.dest);

            if (x != y) {
                mst.add(nextEdge);
                union(parent, rank, x, y);
                edgeCount++;
            }
        }

        return mst;
    }

    public Map<Integer, Set<Integer>> findComponents(List<Edge> mstEdges) {
        Map<Integer, List<Integer>> adjList = new HashMap<>();

        for (int i = 0; i < vertices; i++) {
            adjList.put(i, new ArrayList<>());
        }

        for (Edge edge : mstEdges) {
            adjList.get(edge.src).add(edge.dest);
            adjList.get(edge.dest).add(edge.src);
        }

        boolean[] visited = new boolean[vertices];
        Map<Integer, Set<Integer>> components = new HashMap<>();
        int componentId = 0;

        for (int i = 0; i < vertices; i++) {
            if (!visited[i]) {
                Set<Integer> component = new HashSet<>();
                dfs(i, adjList, visited, component);
                components.put(componentId++, component);
            }
        }

        return components;
    }

    private void dfs(int vertex, Map<Integer, List<Integer>> adjList,
                     boolean[] visited, Set<Integer> component) {
        visited[vertex] = true;
        component.add(vertex);

        for (int neighbor : adjList.get(vertex)) {
            if (!visited[neighbor]) {
                dfs(neighbor, adjList, visited, component);
            }
        }
    }

    public Edge findReplacementEdge(List<Edge> mstEdges, Edge removedEdge) {
        Map<Integer, Set<Integer>> components = findComponents(mstEdges);

        Map<Integer, Integer> vertexToComponent = new HashMap<>();
        for (Map.Entry<Integer, Set<Integer>> entry : components.entrySet()) {
            for (int vertex : entry.getValue()) {
                vertexToComponent.put(vertex, entry.getKey());
            }
        }

        Edge replacementEdge = null;

        for (Edge edge : edges) {
            if (mstEdges.contains(edge)) {
                continue;
            }

            int srcComponent = vertexToComponent.get(edge.src);
            int destComponent = vertexToComponent.get(edge.dest);

            if (srcComponent != destComponent) {
                if (replacementEdge == null || edge.weight < replacementEdge.weight) {
                    replacementEdge = edge;
                }
            }
        }

        return replacementEdge;
    }

    public int calculateMSTWeight(List<Edge> mst) {
        int totalWeight = 0;
        for (Edge edge : mst) {
            totalWeight += edge.weight;
        }
        return totalWeight;
    }
}