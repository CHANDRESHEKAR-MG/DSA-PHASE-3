import java.util.*;
class DFSConnectedGraph {

    public static void main(String[] args) {
        int V = 5;
        int[][] edges = {{0, 1}, {1, 2}, {2, 0}, {3, 4}}; // Example edges

        if (isConnected(V, edges)) {
            System.out.println("The graph is connected.");
        } else {
            System.out.println("The graph is not connected.");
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
        dfs(0, visited, adjList);

        // Check if all vertices are visited
        for (boolean v : visited) {
            if (!v) return false;
        }
        return true;
    }

    static void dfs(int node, boolean[] visited, List<List<Integer>> adjList) {
        visited[node] = true;
        for (int neighbor : adjList.get(node)) {
            if (!visited[neighbor]) {
                dfs(neighbor, visited, adjList);
            }
        }
    }
}