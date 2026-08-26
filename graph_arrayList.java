import java.util.*;
class graph_arrayList{
    static void addedge(ArrayList<ArrayList<Integer>> graph, int u, int v){
        graph.get(u).add(v);
        graph.get(v).add(u);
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
        int v = 4;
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
        addedge(graph, 2, 3);
        printgraph(graph);
    }
}