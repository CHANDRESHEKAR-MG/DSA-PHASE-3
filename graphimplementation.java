class graphimplementation{
    static void addedge(int graph[][], int u, int v){
        graph[u][v] = 1;
        graph[v][u] = 1;
    }
    static void printgraph(int graph[][]){
        System.out.print(" ");
        for(int i=0; i<graph.length; i++){
            System.out.print(" "+  i);
        }
        System.out.println();
        for(int i=0; i<graph.length; i++){
            for(int j=0; j<graph[i].length; j++){
                if(j==0){
                    System.out.print(i+" -> ");
                }
                System.out.print(graph[i][j]+" ");
            }
            System.out.println();
        }
    }
    public static void main(String args[]){
        int v = 4;
        int graph[][] = new int[v][v];
        addedge(graph, 0, 1);
        addedge(graph, 0, 2);
        addedge(graph, 2, 3);
        printgraph(graph);
    }
}