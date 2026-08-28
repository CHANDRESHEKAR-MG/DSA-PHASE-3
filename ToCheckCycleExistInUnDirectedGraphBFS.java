import java.util.*;
class ToCheckCycleExistInUnDirectedGraphBFS {
    public static void main(String[] args) {
        int V = 5;
        int[][] edges = {{0, 1}, {1, 2}, {2, 0}, {3, 4}};
        System.out.println(hasCycle(V, edges)); // Output: true
    }

    public static boolean hasCycle(int V, int[][] edges) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            graph.add(new ArrayList<>());
        }
        // for (int[] edge : edges) {
        //     graph.get(edge[0]).add(edge[1]);
        //     graph.get(edge[1]).add(edge[0]);
        // }
        for(int i=0;i<edges.length;i++){
            graph.get(edges[i][0]).add(edges[i][1]);
            graph.get(edges[i][1]).add(edges[i][0]);
        }

        boolean[] visited = new boolean[V];
        for (int i = 0; i < V; i++) {
            if (!visited[i]) {
                if (bfs(i, visited, graph)) {
                    System.out.println("Cycle exists in the graph.");
                    return true;
                }
            }
        }
        return false;
    }
    private static boolean bfs(int start, boolean[] visited, List<List<Integer>> graph) {
        Queue<Integer> queue = new LinkedList<>();
        int[] parent = new int[visited.length];
        Arrays.fill(parent, -1);
        queue.offer(start);
        visited[start] = true;

        while (!queue.isEmpty()) {
            int node = queue.poll();
            for (int neighbor : graph.get(node)) {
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