
package tugas.pkg3;
import java.util.Iterator;
import java.util.LinkedList;

public class Tugas3
{
 
static class Graph
{
    private int V;
    private LinkedList<Integer> Adj[];
    Graph(int v)
    {
        V = v;
        Adj = new LinkedList[v];
        for (int i=0; i < v; ++i)
            Adj[i] = new LinkedList();
    }
    void addEdge(int v, int w)
    {
        Adj[v].add(w);
    }
    void DFSUtil(int v,boolean visited[])
    {
        visited[v] = true;
        System.out.print (v+ " ");
        Iterator<Integer> i = Adj[v].listIterator();
        while (i.hasNext())
        {
            int n = i.next();
            if (!visited[n])
                DFSUtil(n, visited);
        }
    }
    void DFS(int v)
    {
        boolean visited[] = new boolean[V];
        DFSUtil(v, visited);
    }
    
}
    public static void main(String[] args)
    {
        Graph g = new Graph(4);
        g.addEdge(0, 1);
        g.addEdge(0, 2);
        g.addEdge(1, 2);
        g.addEdge(2, 0);
        g.addEdge(2, 3);
        g.addEdge(3, 3);
        System.out.println("DFS " + "(vertex awal 2) ");
        g.DFS(2);
        System.out.println();
    }
}
