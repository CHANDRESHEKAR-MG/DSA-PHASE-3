import java.util.*;
class DFS_Traversal {
    public static void main(String[] args) {
        int V = 5;
        int[][] edges = {{0, 1}, {1, 2}, {3, 4}}; // Example edges

        System.out.println("DFS traversal from vertex 0: " + traversal(V, edges, 0));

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
        dfs(0, visited, adjList); // Start DFS from the first vertex

        // Check if all vertices are visited
        for (boolean v : visited) {
            if (!v) {
                return false; // If any vertex is not visited, the graph is disconnected
            }
        }
        return true; // All vertices are visited, the graph is connected
    }

    static List<Integer> traversal(int V, int[][] edges, int start) {
        List<List<Integer>> adjList = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            adjList.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            adjList.get(edge[0]).add(edge[1]);
            adjList.get(edge[1]).add(edge[0]);
        }

        List<Integer> order = new ArrayList<>();
        boolean[] visited = new boolean[V];
        dfs(start, visited, adjList, order);
        return order;
    }

    static void dfs(int node, boolean[] visited, List<List<Integer>> adjList) {
        dfs(node, visited, adjList, null);
    }

    static void dfs(int node, boolean[] visited, List<List<Integer>> adjList, List<Integer> order) {
        visited[node] = true;
        if (order != null) {
            order.add(node);
        }
        for (int neighbor : adjList.get(node)) {
            if (!visited[neighbor]) {
                dfs(neighbor, visited, adjList, order);
            }
        }
    }
}