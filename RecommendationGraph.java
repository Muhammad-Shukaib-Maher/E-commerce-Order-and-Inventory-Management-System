import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;

public class RecommendationGraph {
    private HashMap<Integer, List<Integer>> adjList = new HashMap<>();


    public void addRelation(int productA, int productB) {
        adjList.putIfAbsent(productA, new ArrayList<>());
        adjList.putIfAbsent(productB, new ArrayList<>());
        if (!adjList.get(productA).contains(productB)) adjList.get(productA).add(productB);
        if (!adjList.get(productB).contains(productA)) adjList.get(productB).add(productA);
    }


    public List<Integer> recommend(int productId) {
        return adjList.getOrDefault(productId, new ArrayList<>());
    }
}
