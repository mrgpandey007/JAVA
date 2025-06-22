package Graph;
import java.util.ArrayList;
public class CycleDetectionForUndiredgraph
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
        graph[0].add(new Edge(0, 1));
        graph[0].add(new Edge(0, 2));
        graph[1].add(new Edge(1, 0));
        graph[1].add(new Edge(1, 3));
        graph[2].add(new Edge(2, 0));
        graph[2].add(new Edge(2, 4));
        graph[3].add(new Edge(3, 1));
        graph[3].add(new Edge(3, 4));
        graph[3].add(new Edge(3, 5));
        graph[4].add(new Edge(4, 2));
        graph[4].add(new Edge(4, 3));
        graph[4].add(new Edge(4, 5));
        graph[5].add(new Edge(5, 3));
        graph[5].add(new Edge(5, 4));
        graph[5].add(new Edge(5, 6));
        graph[6].add(new Edge(6, 5));
    }
    public static Boolean detechCycle(ArrayList<Edge> graph[],Boolean vis[],int curr,int parent)
    {
        vis[curr]=true;
        for(int i=0;i<graph[curr].size();i++)
        {
            Edge e=graph[curr].get(i);
            if(vis[e.destination]==true && parent!=e.destination)
            {
                return true;
            }
            else if(!vis[e.destination])
            {
                return detechCycle(graph, vis, e.destination, curr);
            }
        }
        return false;
    }
    public static void main(String args[])
    { 
        /*    (1)----(3)
              /       |  \
            (0)       |   (5)--(6)
              \       |  /
              (2)----(4)             */
        int V=7;
        ArrayList<Edge> graph[]=new ArrayList[V];
        createGraph(graph);
        Boolean vis[]=new Boolean[V];
        for(int i=0;i<V;i++)
        {
            vis[i]=false;
        }
        System.out.println(detechCycle(graph,vis,0,-1));  
    }
}