package Graph;
import java.util.ArrayList;
public class CycleDetectionDireted
{
    public static class Edge
    {
        int source;
        int destination;
        Edge(int s,int d)
        {
            this.source=s;
            this.destination=d;
        }
    }
    public static void createGraph(ArrayList<Edge> graph[])
    {
        for(int i=0;i<graph.length;i++)
        {
            graph[i]=new ArrayList<Edge>();
        }
        graph[0].add(new Edge(0, 2));
        graph[1].add(new Edge(1, 0));
        graph[2].add(new Edge(2, 3));
        graph[3].add(new Edge(3, 0));
    }
    public static Boolean detechCycleD(ArrayList<Edge> graph[],Boolean vis[],Boolean rev[],int curr,int parent)
    {
        vis[curr]=rev[curr]=true;
        for(int i=0;i<graph[curr].size();i++)
        {
            Edge e=graph[curr].get(i);
            if(rev[e.destination])
            {
                return true;
            }
            else if(!vis[e.destination])
            {
                return detechCycleD(graph, vis,rev, e.destination, curr);
            }
        }
        rev[curr]=false;
        return false;
    }
    public static void main(String args[])
    { 
        int V=7;
        ArrayList<Edge> graph[]=new ArrayList[V];
        createGraph(graph);
        Boolean vis[]=new Boolean[V],rev[]=new Boolean[V];
        for(int i=0;i<V;i++)
        {
            vis[i]=false;
            rev[i]=false;
        }
        System.out.println(detechCycleD(graph,vis,rev,0,-1));  
    }
}