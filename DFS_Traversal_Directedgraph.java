import java.util.*;
class DFS_Traversal_Directedgraph{
    
    public static void main(String[] args) {
        int V = 5;
        int[][] edges = {{0, 1}, {0, 2}, {1, 3}, {2, 3}, {3, 4}}; // Example edges

        System.out.println("DFS traversal from vertex 0: " + traversal(V, edges, 0));
    }

    static List<Integer> traversal(int V, int[][] edges, int start) {
        List<List<Integer>> adjList = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            adjList.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            adjList.get(edge[0]).add(edge[1]); // Directed edge from u to v
        }

        List<Integer> order = new ArrayList<>();
        boolean[] visited = new boolean[V];
        dfs(start, visited, adjList, order);
        return order;
    }

    static void dfs(int node, boolean[] visited, List<List<Integer>> adjList, List<Integer> order) {
        visited[node] = true;
        order.add(node);
        for (int neighbor : adjList.get(node)) {
            if (!visited[neighbor]) {
                dfs(neighbor, visited, adjList, order);
            }
        }
    }
}