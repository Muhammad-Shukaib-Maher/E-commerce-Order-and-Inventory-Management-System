import java.util.ArrayList;
import java.util.List;

public class Graph {
    private int V;
    private List<List<Node>> adj;

    class Node {
        int dest, weight;
        Node(int d, int w) { dest = d; weight = w; }
    }

    public Graph(int V) {
        this.V = V;
        adj = new ArrayList<>(V);
        for (int i = 0; i < V; i++) adj.add(new ArrayList<>());
    }

    public void addEdge(int src, int dest, int weight) {
        adj.get(src).add(new Node(dest, weight));
        adj.get(dest).add(new Node(src, weight));
    }
}
