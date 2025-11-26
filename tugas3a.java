
package tugas.pkg3;
import java.util.Iterator;
import java.util.LinkedList;

public class tugas3a
{
    static class Graph
    {
        private int V;
        private LinkedList<Integer> Adj[];
        private String label[];

        Graph(int v)
        {
            V = v;
            Adj = new LinkedList[v];
            label = new String[]{"a1","a2","a3","a4","a5","a6","a7","a8"};
            
            for (int i=0; i < v; i++)
                Adj[i] = new LinkedList<>();
        }

        void addEdge(int v, int w)
        {
            Adj[v].add(w);
        }

        boolean DFSUtil(int v, boolean visited[], String target)
        {
            visited[v] = true;
            System.out.print(label[v] + " ");

            if(label[v].equals(target)) return true;

            Iterator<Integer> i = Adj[v].listIterator();
            while (i.hasNext())
            {
                int n = i.next();
                if (!visited[n])
                    if (DFSUtil(n, visited, target)) return true;
            }
            return false;
        }

        void DFS(String start, String target)
        {
            boolean visited[] = new boolean[V];
            int s = start.charAt(1) - '1';  

            System.out.print("Urutan DFS: ");
            boolean found = DFSUtil(s, visited, target);

            System.out.println();
            if(found)
                System.out.println("Node " + target + " DITEMUKAN.");
            else
                System.out.println("Node " + target + " TIDAK ditemukan.");
        }
    }

    public static void main(String[] args)
    {
        Graph g = new Graph(8);

        
        g.addEdge(0, 1); 
        g.addEdge(0, 2); 
        g.addEdge(1, 3); 
        g.addEdge(1, 4); 
        g.addEdge(2, 5); 
        g.addEdge(4, 6); 
        g.addEdge(6, 7); 

        g.DFS("a1", "a7");
    }
}
