package tugas.pkg3;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;

public class tugas3b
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

        void BFS(String start, String target)
        {
            boolean visited[] = new boolean[V];
            Queue<Integer> q = new LinkedList<>();

            int s = start.charAt(1) - '1';

            visited[s] = true;
            q.add(s);

            System.out.print("Urutan BFS: ");

            while(!q.isEmpty())
            {
                int v = q.poll();
                System.out.print(label[v] + " ");

                if(label[v].equals(target)) {
                    System.out.println("\nNode " + target + " DITEMUKAN.");
                    return;
                }

                Iterator<Integer> i = Adj[v].listIterator();
                while(i.hasNext())
                {
                    int n = i.next();
                    if(!visited[n])
                    {
                        visited[n] = true;
                        q.add(n);
                    }
                }
            }

            System.out.println("\nNode " + target + " TIDAK ditemukan.");
        }
    }

    public static void main(String[] args)
    {
        Graph g = new Graph(8);

        g.addEdge(0, 1); // a1 -> a2
        g.addEdge(0, 2); // a1 -> a3
        g.addEdge(1, 3); // a2 -> a4
        g.addEdge(1, 4); // a2 -> a5
        g.addEdge(2, 5); // a3 -> a6
        g.addEdge(4, 6); // a5 -> a7
        g.addEdge(6, 7); // a7 -> a8

        g.BFS("a1", "a7");
    }
}
