import java.util.*;
import java.util.LinkedList;
public class bfs {

    static class Edge{
        int src;
        int dest;
        int wt;
       public Edge(int src,int dest,int wt){
            this.src = src;
            this.dest = dest;
            this.wt = wt;
        }
    }
    public static void bfs(ArrayList<Edge>[] graph){//O(V+E)||O(v^2)     
        Queue<Integer>q = new LinkedList<>();
        boolean visit[] = new boolean[graph.length];
        q.add(0);//0 mera source hai

        while(!q.isEmpty()){
            int curr = q.remove();
            //ab check kar ki vo visited h ya nhi
            if(!visit[curr]){//tabhi print karna h jb mera visit false ho
                System.out.print(curr + " ");
                visit[curr] = true;
                //neighbours add kar do
                for(int i=0;i<graph[curr].size();i++){
                    Edge e = graph[curr].get(i);
                    q.add(e.dest);//neighbour mere dest hi to honge
                }
            }
        }
    }
    public static void dfs(ArrayList<Edge>graph[],int curr,boolean visit[]){
        //visit karunga curr ko
        System.out.print(curr + " ");
        visit[curr] = true; 
        //neighbour ko visit karva deta hu
        for(int i=0;i<graph[curr].size();i++){
            Edge e = graph[curr].get(i);
            if(!visit[e.dest]){
                //visit kar do using recur sion
                dfs(graph,e.dest,visit);
            }
        }
    }
    public static boolean hasPath(ArrayList<Edge>graph[],int src,int dest,boolean visit[]){
        
        if(src == dest){
            return true;//mera src aur dest same hai
        }
        visit[src] = true;//visit ko phele hi true kar do
        for(int i=0;i<graph[src].size();i++){
            Edge e = graph[src].get(i);
            //e.dest = neigh
            if(!visit[e.dest] && hasPath(graph,e.dest,dest,visit)){
                return true;
            }
        }
        return false;
        //time com O(V+E)

    }
    public static void createGraph(ArrayList<Edge>graph[]){
        for(int i=0;i<graph.length;i++){
            graph[i] = new ArrayList<>();
        }

        graph[0].add(new Edge(0,1,1));
        graph[0].add(new Edge(0,2,1));

        graph[1].add(new Edge(1,0,1));
        graph[1].add(new Edge(1,3,1));

        graph[2].add(new Edge(2,0,1));
        graph[2].add(new Edge(2,4,1));

        graph[3].add(new Edge(3,1,1));
        graph[3].add(new Edge(3,4,1));
        graph[3].add(new Edge(3,5,1));

        graph[4].add(new Edge(4,2,1));
        graph[4].add(new Edge(4,3,1));
        graph[4].add(new Edge(4,5,1));

        graph[5].add(new Edge(5,3,1));
        graph[5].add(new Edge(5,4,1));
        graph[5].add(new Edge(5,6,1));

        graph[5].add(new Edge(6,5,1));


    }
    public static void main(String[] args){
        
        int V = 7;
        ArrayList<Edge>graph[] = new ArrayList[V];
        createGraph(graph);
        bfs(graph);
        //System.out.println(hasPath(graph, 0, 7, new boolean[V]));
       // dfs(graph, 0, new boolean[V]);
    }
}
