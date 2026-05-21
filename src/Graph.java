import java.util.ArrayList;

public class Graph {

    private int vertices;
    private ArrayList<ArrayList<Edge>> adjacencyList;

    public Graph(int vertices) {

        this.vertices = vertices;
        adjacencyList = new ArrayList<>();

        for (int i = 0; i < vertices; i++) {
            adjacencyList.add(new ArrayList<>());
        }
    }

    public void addEdge(int source, int destination, int weight) {

        adjacencyList.get(source).add(new Edge(destination, weight));
        adjacencyList.get(destination).add(new Edge(source, weight));
    }


    public void printGraph() {

        System.out.println("Graph:");

        for (int i = 0; i < vertices; i++) {

            System.out.print(i + " -> ");

            for (Edge edge : adjacencyList.get(i)) {
                System.out.print("(" + edge.destination +
                        ", weight " + edge.weight + ") ");
            }

            System.out.println();
        }
    }

    // Dijkstra algorithm
    public void dijkstra(int start) {

        int[] distance = new int[vertices];
        boolean[] visited = new boolean[vertices];


        for (int i = 0; i < vertices; i++) {
            distance[i] = Integer.MAX_VALUE;
        }

        distance[start] = 0;

        for (int i = 0; i < vertices - 1; i++) {

            int currentVertex = getMinDistanceVertex(distance, visited);

            visited[currentVertex] = true;

            for (Edge edge : adjacencyList.get(currentVertex)) {

                int neighbor = edge.destination;
                int weight = edge.weight;

                if (!visited[neighbor]
                        && distance[currentVertex] != Integer.MAX_VALUE
                        && distance[currentVertex] + weight < distance[neighbor]) {

                    distance[neighbor] =
                            distance[currentVertex] + weight;
                }
            }
        }


        System.out.println("\nShortest distances from vertex " + start + ":");

        for (int i = 0; i < vertices; i++) {
            System.out.println("To vertex " + i + " = " + distance[i]);
        }
    }


    private int getMinDistanceVertex(int[] distance, boolean[] visited) {

        int min = Integer.MAX_VALUE;
        int minIndex = -1;

        for (int i = 0; i < vertices; i++) {

            if (!visited[i] && distance[i] < min) {
                min = distance[i];
                minIndex = i;
            }
        }

        return minIndex;
    }
}