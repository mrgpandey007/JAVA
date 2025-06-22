package Graph;
import java.util.ArrayList;
import java.util.PriorityQueue;
public class prims
{
    public static class Edge
    {
        int source;
        int destination;
        int weight;
        Edge(int source,int destination,int weight)
        {
            this.source=source;
            this.destination=destination;
            this.weight=weight;
        }
    }
    public static void createGraph(ArrayList<Edge> graph[])
    {
        for(int i=0;i<graph.length;i++)
        {
            graph[i]=new ArrayList<Edge>();
        }
        graph[0].add(new Edge(0,2,3));
        graph[1].add(new Edge(1,2,10));
        graph[1].add(new Edge(1,2,2));
        graph[1].add(new Edge(1,3,4));
        graph[2].add(new Edge(2,1,2));
        graph[2].add(new Edge(2,1,10));
        graph[2].add(new Edge(2,3,2));
        graph[2].add(new Edge(2,4,6));
        graph[2].add(new Edge(2,0,3));
        graph[3].add(new Edge(3,2,2));
        graph[3].add(new Edge(3,1,4));
        graph[3].add(new Edge(3,4,1));
        graph[4].add(new Edge(4,2,6));
        graph[4].add(new Edge(4,3,1));
    }
    
    public static void prim(ArrayList<Edge> graph[],int V)
    {
        PriorityQueue<Pair> q=new PriorityQueue<>();
        Boolean[] vis=new Boolean[V];
        for(int i=0;i<V;i++)
        {
            vis[i]=false;
        }
        q.add(Pair(0,0));
    }
    public static void main(String[] args)
    {
        int V=4;
        ArrayList<Edge> graph[]=new ArrayList[V];
        createGraph(graph);
    }
}
