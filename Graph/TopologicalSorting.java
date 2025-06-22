package Graph;
import java.util.ArrayList;
import java.util.Stack;
public class TopologicalSorting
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
        graph[2].add(new Edge(2, 3));
        graph[3].add(new Edge(3, 1));
        graph[4].add(new Edge(4, 0));
        graph[4].add(new Edge(4, 1));
        graph[5].add(new Edge(5, 0));
        graph[5].add(new Edge(5, 2));
    }
    public static void Topo(ArrayList<Edge> graph[],Boolean vis[],Stack<Integer> stack,int curr)
    {
        vis[curr]=true;
        for(int i=0;i<graph[curr].size();i++)
        {
            if(!vis[graph[curr].get(i).destination])
            {
                Topo(graph,vis,stack,graph[curr].get(i).destination);
            }
        }
        stack.push(curr);
    }
    public static void  Topolo(ArrayList<Edge> graph[],int V)
    {
        Boolean vis[]=new Boolean[V];
        Stack<Integer> stack=new Stack<>();
        for(int i=0;i<V;i++)
        {
            vis[i]=false;
        }
        for(int i=0;i<V;i++)
        {
            if(!vis[i])
            {
            Topo(graph, vis, stack, i);
            }
        }
        while(!stack.isEmpty())
        {
            System.out.println(stack.pop());
        }
    }
    public static void main(String args[])
    { 
        /*    (1)----(3)
              /       |  \
            (0)       |  (5)--(6)
              \       |  /
             (2)----(4)             */
        int V=6;
        ArrayList<Edge> graph[]=new ArrayList[V];
        createGraph(graph);
        Topolo(graph, V);
    }
}
