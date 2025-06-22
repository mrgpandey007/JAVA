package Graph;
import java.util.*;
public class AdjacencyList
{
    public static class Edge
    {
        int source;
        int destination;
        Edge(int source,int destination)
        {
            this.source=source;
            this.destination=destination;
        }
    }
    public static void createGraph(ArrayList<Edge> graph[])
    {
        for(int i=0;i<graph.length;i++)
        {
            graph[i]=new ArrayList<Edge>();
        }
        graph[0].add(new Edge(0,1));
        graph[1].add(new Edge(1,0));
        graph[1].add(new Edge(1,2));
        graph[1].add(new Edge(1,3));
        graph[2].add(new Edge(2,1));
        graph[2].add(new Edge(2,3));
        graph[3].add(new Edge(3,2));
        graph[3].add(new Edge(3,1));
    }
    public static void display(ArrayList<Edge> graph[])
    {
        for(int i=0;i<graph.length;i++)
        {
            System.out.print(i+"->\t");
            for(int j=0;j<graph[i].size();j++)
            {
                System.out.print(graph[i].get(j).destination+"->\t");
            }
            System.out.println();
        }
    }
    public static void bfs(ArrayList<Edge> graph[],int V)
    {
        Queue<Integer> q=new LinkedList<>();
        Boolean vis[]=new Boolean[V];
        for(int i=0;i<V;i++)
        {
            vis[i]=false;
        }
        q.add(0);
        while(!q.isEmpty())
        {
            int curr=q.remove();
            if(vis[curr]==false)
            {
                System.out.print(curr+"\t");
                vis[curr]=true;
                for(int i=0;i<graph[curr].size();i++)
                {
                    q.add(graph[curr].get(i).destination);
                }
            }
        }
    }
    public static void main(String[] args)
    {
        int V=4;
        ArrayList<Edge> graph[]=new ArrayList[V];
        createGraph(graph);
        display(graph);
        System.out.print("BFS is \t");
        bfs(graph,V);
    }
}