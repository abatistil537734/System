package G14;

import java.util.*;

public class Graph {

    private Map<String, List<Node>> adjList;

    public Graph() {
        adjList = new HashMap<>();
    }

    public void addEdge(String source, String destination, int distance) {

        adjList.putIfAbsent(source, new ArrayList<>());
        adjList.putIfAbsent(destination, new ArrayList<>());

        adjList.get(source).add(new Node(destination, distance));
        adjList.get(destination).add(new Node(source, distance));
    }

    public Map<String, List<Node>> getAdjList() {
        return adjList;
    }

}