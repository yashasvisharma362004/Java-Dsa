import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;
public class topSort {

   static class Edge{
        int src;
        int dest;

        Edge(int src,int dest){
          this.src = src;
          this.dest = dest;
        }
    }

    public static void createGraph(ArrayList<Edge>[] graph){
        for(int i=0;i<graph.length;i++){
            graph[i] = new ArrayList<>();
        }
        graph[0].add(new Edge(0,3));
        graph[2].add(new Edge(2,3));

        graph[3].add(new Edge(3,1));

        graph[4].add(new Edge(4,0));
        graph[4].add(new Edge(4,1));

        graph[5].add(new Edge(5,0));
        graph[5].add(new Edge(5,2));
    }

    public static void topSort(ArrayList<Edge>graph[]){
        boolean visit[] = new boolean[graph.length];
        Stack<Integer>s = new Stack<>();
        for(int i=0;i<graph.length;i++){
            if(!visit[i]){
                topSortUtil(graph,i,visit,s);//modified dfs
            }
        }
        while(!s.isEmpty()){
            System.out.println(s.pop()+" ");
        }
    }
    public static void topSortUtil(ArrayList<Edge>graph[],int curr,boolean visit[],Stack<Integer>s){
        visit[curr] = true;
        for(int i=0;i<graph[curr].size();i++){
            Edge e = graph[curr].get(i);
            if(!visit[e.dest]){
                topSortUtil(graph, e.dest, visit, s);
            }
        }
        s.push(curr);
    }
    public static void calIndeg(ArrayList<Edge>graph[],int indeg[]){
        for(int i=0;i<graph.length;i++){
            int v = i;
            for(int j=0;j<graph[v].size();j++){
                Edge e = graph[v].get(j);
                indeg[e.dest]++;
            }
        }
    }
    public static void topSortbfs(ArrayList<Edge>graph[]){
        int indeg[] = new int[graph.length];
        calIndeg(graph, indeg);
        Queue<Integer>q = new LinkedList<>();
        for(int i=0;i<indeg.length;i++){
            if(indeg[i]==0){
                q.add(i);
            }
        }
        //bfs
        while(!q.isEmpty()){
            int curr = q.remove();
            System.out.println(curr + " ");

            for(int i=0;i<graph[curr].size();i++){
                Edge e = graph[curr].get(i);
                indeg[e.dest]--;
                if(indeg[e.dest]==0){
                    q.add(e.dest);
                }
            }
        }
        System.out.println();
    }
    public static void printAllPaths(ArrayList<Edge>graph[],int src,int dest,String path){
        if(src == dest){
            System.out.println(path+dest);
            return;
        }
        //cal lga dunga mere neigh ko
        for(int i=0;i<graph[src].size();i++){
            Edge e = graph[src].get(i);
            printAllPaths(graph, e.dest, dest, path+src);
        }
    }
    public static void main(String args[]){
        int V = 6;
        ArrayList<Edge>graph[] = new ArrayList[V];
        createGraph(graph);
       // topSort(graph);
       //topSortbfs(graph);
       int src = 5;
       int dest = 1;
        printAllPaths(graph, src, dest, "");

    }
}
