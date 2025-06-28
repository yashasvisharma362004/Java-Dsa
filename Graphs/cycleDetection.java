import java.util.*;
import java.util.LinkedList;
public class cycleDetection {
   static class Edge{
        int src;
        int dest;

       public Edge(int src,int dest){
            this.src = src;
            this.dest = dest;
        }
    }
   public static void createGraph(ArrayList<Edge>graph[]){
        for(int i=0;i<graph.length;i++){
            graph[i] = new ArrayList<>();
        }
        // graph[0].add(new Edge(0,1));
        // graph[0].add(new Edge(0,2));
        // graph[0].add(new Edge(0,3));

        // graph[1].add(new Edge(1,0));
        // graph[1].add(new Edge(1,2));

        // graph[2].add(new Edge(2,0));
        // graph[2].add(new Edge(2,1));

        // graph[3].add(new Edge(3,0));
        // graph[3].add(new Edge(3,4));

        // graph[4].add(new Edge(4,3));

        // graph[0].add(new Edge(0,1));
        // graph[0].add(new Edge(0,2));
    

        // graph[1].add(new Edge(1,0));
        // graph[1].add(new Edge(1,3));

        // graph[2].add(new Edge(2,0));
        // graph[2].add(new Edge(2,4));

        // graph[3].add(new Edge(3,1));
        // graph[3].add(new Edge(3,4));

        // graph[4].add(new Edge(4,2));
        // graph[4].add(new Edge(4,3));

        //cycle detection in directed graph
        graph[0].add(new Edge(0,2));
        graph[1].add(new Edge(1,0));
        graph[2].add(new Edge(2,3));
        graph[3].add(new Edge(3,0));


    }
    public static boolean detectCycle(ArrayList<Edge>graph[]){
        boolean visit[] = new boolean[graph.length];
        for(int i=0;i<graph.length;i++){
            if(!visit[i]){
                if(detectCycleUtil(graph,visit,i,-1)){
                    return true;
                    //cycyle exist in one of the part
                }
            }
        }
        return false;
    }
    public static boolean detectCycleUtil(ArrayList<Edge>graph[],boolean visit[],int curr,int par){
        visit[curr] = true;
        for(int i=0;i<graph[curr].size();i++){
            Edge e = graph[curr].get(i);
            //case 3:
            if(!visit[e.dest]){
                if(detectCycleUtil(graph,visit,e.dest,curr))
                return true;
            }
            //case 1:
            else if(visit[e.dest] && e.dest != par){
                return true;
            }
           // case 2: do nothing -> continue

        }
        return false;
    }

    public static boolean isBipartite(ArrayList<Edge>[] graph){
        int col[] = new int[graph.length];
        for(int i=0;i<col.length;i++){
            col[i] = -1;
        }
        //components ke liye loop
        Queue<Integer>q = new LinkedList<>();
        for(int i=0;i<graph.length;i++){
            if(col[i] == -1){//perform my bfs
                q.add(i);
                col[i] = 0;//yellow starting mein 
                while(!q.isEmpty()){
                    int curr = q.remove();
                    for(int j=0;j<graph[curr].size();j++){//isme mujhe j ka loop lgna padega i ka upar use ho chuka hai
                        Edge e = graph[curr].get(j);//e.dest
                        //3 case banege
                        if(col[e.dest] == -1){
                            int nextCol = col[curr] == 0 ? 1 : 0;
                            col[e.dest] = nextCol;
                            q.add(e.dest);

                        }else if(col[e.dest] == col[curr]){
                            return false;
                        }
                    }
                }
            }
        }
        return true;
        
    }
    public static boolean isCycledirected(ArrayList<Edge>graph[]){
        boolean visit[] = new boolean[graph.length];
        boolean stack[] = new boolean [graph.length];

        for(int i=0;i<graph.length;i++){
            if(!visit[i]){
                if(isCycledirectedUtil(graph,i,visit,stack)){
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean isCycledirectedUtil(ArrayList<Edge>[] graph,int curr,boolean visit[],boolean stack[]){
        visit[curr] = true;
        stack[curr] = true;

        for(int i=0;i<graph[curr].size();i++){
            Edge e = graph[curr].get(i);
            if(stack [e.dest]){//cycle condn
                return true;
            }
            else if(!visit[e.dest] && isCycledirectedUtil(graph, e.dest, visit, stack)){
                return true;
            }
        }
        stack[curr] = false;
        return false;
    }
    public static void main(String[] args) {
        int V = 5;
        ArrayList<Edge>graph[] = new ArrayList[V];
        createGraph(graph);
       // System.out.println(detectCycle(graph));
        //System.out.println(isBipartite(graph)); // if graph does not have cycle then it is always bipartite
        System.out.println(isCycledirected(graph));
    }
}
