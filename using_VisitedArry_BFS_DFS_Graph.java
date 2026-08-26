import java.util.*;

class using_VisitedArry_BFS_DFS_Graph {

    static void addedge(ArrayList<ArrayList<Integer>> graph, int u, int v){
        graph.get(u).add(v);
        graph.get(v).add(u);
    }
    static void bfs(ArrayList<ArrayList<Integer>> graph, int src){
        Queue<Integer> q = new LinkedList<>();
        boolean vis[] = new boolean[graph.size()];
       q.add(src);
       vis[src] = true;
       while(!q.isEmpty()){
        int v=q.poll();
        System.out.print(v+" ");
        for(int i=0;i<graph.get(v).size();i++){
            int  adj = graph.get(v).get(i);
            if(!vis[adj]){
                q.add(adj);
                vis[adj] = true;
            }
        } 
    }
    System.out.println();

    }
    static void dfs(ArrayList<ArrayList<Integer>> graph, int src, boolean vis[]){
        vis[src] = true;
        System.out.print(src+" ");
        for(int i=0;i<graph.get(src).size();i++){
            int adj = graph.get(src).get(i);
            if(!vis[adj]){
                dfs(graph, adj, vis);
            }
        }
    }
    static void printgraph(ArrayList<ArrayList<Integer>> graph){
        for(int i=0; i<graph.size(); i++){
            if(!graph.get(i).isEmpty()){
                System.out.print(i+" -> "+graph.get(i));
               // for(int j=0; j<graph.get(i).size(); j++){
                    //System.out.print(graph.get(i).get(j)+" ");
                }
                System.out.println();
            }
            // System.out.print(i+" -> ");
            // for(int j=0; j<graph.get(i).size(); j++){
            //     System.out.print(graph.get(i).get(j)+" ");
            // }
            // System.out.println();
        }

    public static void main(String args[]){
        int v = 6;
        ArrayList<ArrayList<Integer>> graph = new ArrayList<>(v);
        for(int i=0; i<v; i++){
            graph.add(new ArrayList<>());// Initialize each vertex with an empty list
        }
        // for(int i=0;i<v;i++){
        //     System.out.print(i+"->");
        // System.out.println(graph);
        // }
        addedge(graph, 0, 1);
        addedge(graph, 0, 2);
        addedge(graph, 1, 4);
        addedge(graph, 1, 3);
        addedge(graph, 1, 2);
        addedge(graph, 2, 3);
        addedge(graph, 2, 5);
        printgraph(graph);
        boolean vis[] = new boolean[graph.size()];
        System.out.print("DFS: ");
        dfs(graph, 0, vis);
        System.out.println();
        System.out.print("BFS: ");
        bfs(graph, 0);  

    }
}