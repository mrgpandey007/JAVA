package Graph;
import java.util.*;
public class FordAlgorithm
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
        graph[0].add(new Edge(0,1,2));
        graph[0].add(new Edge(0,2,-4));
        graph[1].add(new Edge(1,3,7));
        graph[1].add(new Edge(1,2,1));
        graph[2].add(new Edge(2,4,-3));
        graph[3].add(new Edge(3,5,1));
        graph[4].add(new Edge(4,3,-2));
        graph[4].add(new Edge(4,5,5));
    }
    public static void ford(ArrayList<Edge> graph[],int dist[],int V,int source)
    {
        dist[source]=0;
        for(int i=source;i<V-1;i++)
        {
            for(int k=0;k<V;k++)
            {
                for(int j=0;j<graph[k].size();j++)
                {
                    Edge e=graph[k].get(j);
                    if(dist[k]!=99999 && dist[k]+e.weight<dist[e.destination])
                    {
                        dist[e.destination]=dist[k]+e.weight;
                    }
                }
            }
        } 
    }
    public static void main(String[] args)
    {
        int V=6;
        ArrayList<Edge> graph[]=new ArrayList[V];
        int dist[]=new int[V];
        for(int i=0;i<V;i++)
        {
            dist[i]=999999;
        }
        createGraph(graph);
        ford(graph, dist, V, 0);
        for(int i=0;i<V;i++)
        {
            System.out.println(i+"--->"+dist[i]);
        }
    }
}