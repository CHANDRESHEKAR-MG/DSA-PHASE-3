import java.util.*;
class ToCheckCycleExistInUnDirectedGraphDFS {
    public static void main(String[] args) {
        int V = 5;
        //int[][] edges = {{0, 1}, {1, 2}, {2, 0}, {1, 3}, {3, 4}};// 
        int [][]  edges = {{0, 1}, {1, 2}, {2, 0}, {3, 4}}; // Example edges
        if (isCycleExist(V, edges)) {
            System.out.println("Cycle exists in the graph.");
        } else {
            System.out.println("No cycle exists in the graph.");
        }
    }

    static boolean isCycleExist(int V, int[][] edges) {
        // Create an adjacency list
        List<List<Integer>> adjList = new ArrayList<>();// Initialize adjacency list
        for (int i = 0; i < V; i++) {
            adjList.add(new ArrayList<>());// Initialize adjacency list for each vertex
        }
        for (int[] edge : edges) {// create new array for each edge in edges
            //in undirected graph bi-directional edges are added to the adjacency list so both vertices are connected to each other
            adjList.get(edge[0]).add(edge[1]);// Add edge from u to v   
            adjList.get(edge[1]).add(edge[0]); // Since it's an undirected graph
        }

        boolean[] visited = new boolean[V];//to check if the vertex is visited or not
        for (int i = 0; i < V; i++) {
            if (!visited[i]) {
                if (dfs(i, visited, adjList)) {
                    return true; // Cycle found
                }
            }
        }
        return false; // No cycle found
    }

    static boolean dfs(int start, boolean[] visited, List<List<Integer>> adjList) {
        Queue<Integer> queue = new LinkedList<>();
        int[] parent = new int[visited.length];
        Arrays.fill(parent, -1);
        queue.offer(start);
        visited[start] = true;

        while (!queue.isEmpty()) {
            int node = queue.poll();
            for (int neighbor : adjList.get(node)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    parent[neighbor] = node;
                    queue.offer(neighbor);
                } else if (parent[node] != neighbor) {
                    System.out.println("Cycle detected between " + node + " and " + neighbor);
                    return true; // Cycle detected
                }
            }
        }
        return false;
    }
}   
