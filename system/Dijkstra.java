package G14;

import java.util.*;

public class Dijkstra {

    public static void shortestPath(Graph graph,
                                    String start,
                                    String end) {

        Map<String, Integer> distances = new HashMap<>();
        PriorityQueue<Node> pq =
                new PriorityQueue<>(Comparator.comparingInt(n -> n.distance));

        for(String city : graph.getAdjList().keySet()) {
            distances.put(city, Integer.MAX_VALUE);
        }

        distances.put(start, 0);
        pq.add(new Node(start, 0));

        while(!pq.isEmpty()) {

            Node current = pq.poll();

            for(Node neighbor :
                    graph.getAdjList().get(current.destination)) {

                int newDist =
                        distances.get(current.destination)
                        + neighbor.distance;

                if(newDist < distances.get(neighbor.destination)) {

                    distances.put(neighbor.destination, newDist);
                    pq.add(new Node(neighbor.destination, newDist));
                }
            }
        }

        System.out.println("\nShortest Distance from "
                + start + " to " + end + ": "
                + distances.get(end) + " km");
    }
}
