public class Edge implements Comparable<Edge> {
    int src;
    int dest;
    int weight;

    public Edge(int src, int dest, int weight) {
        this.src = src;
        this.dest = dest;
        this.weight = weight;
    }

    @Override
    public int compareTo(Edge other) {
        return Integer.compare(this.weight, other.weight);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Edge edge = (Edge) obj;
        return (src == edge.src && dest == edge.dest && weight == edge.weight) ||
                (src == edge.dest && dest == edge.src && weight == edge.weight);
    }

    @Override
    public int hashCode() {
        return (src + dest) * weight;
    }

    @Override
    public String toString() {
        return "(" + src + " -- " + dest + ", weight: " + weight + ")";
    }
}