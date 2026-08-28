import java.util.*;
class BFSDisconnectedGraph {
    public static void main(String[] args) {
        int V = 5;
        int[][] edges = {{0, 1}, {1, 2}, {3, 4}}; // Example edges

        if (isConnected(V, edges)) {
            System.out.println("The graph is connected.");
        } else {
            System.out.println("The graph is disconnected.");
        }
    }

    static boolean isConnected(int V, int[][] edges) {
        // Create an adjacency list
        List<List<Integer>> adjList = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            adjList.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            adjList.get(edge[0]).add(edge[1]);
            adjList.get(edge[1]).add(edge[0]); // Since it's an undirected graph
        }

        boolean[] visited = new boolean[V];
        bfs(0, visited, adjList); // Start BFS from the first vertex

        // Check if all vertices are visited
        for (boolean v : visited) {
            if (!v) {
                return false; // If any vertex is not visited, the graph is disconnected
            }
        }
        return true; // All vertices are visited, the graph is connected
    }

    static void bfs(int start, boolean[] visited, List<List<Integer>> adjList) {
        Queue<Integer> queue = new LinkedList<>();
        queue.offer(start);
        visited[start] = true;

        while (!queue.isEmpty()) {
            int node = queue.poll();
            for (int neighbor : adjList.get(node)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.offer(neighbor);
                }
            }
        }
    }
}