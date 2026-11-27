import java.util.*;

public class Dijkstra {
    static class Pair implements Comparable<Pair> {
        int first;
        int second;
        Pair(int    first, int second) {
            this.first = first;
            this.second = second;
        }
        public int compareTo(Pair other) {
            return Integer.compare(this.second, other.second);
        }
    }

    static int[] dijkstra(ArrayList<Pair>[] g, int s, int n) {
        int INF = (int) 1e9;
        int[] dis = new int[n];

        for (int i = 0; i < n; i++) {
            dis[i] = INF;
        }

        dis[s] = 0;

        PriorityQueue<Pair> pq = new PriorityQueue<>();
        pq.add(new Pair(s, 0));

        while (!pq.isEmpty()) {
            Pair menor = pq.poll();
            int nodo = menor.first;
            int w = menor.second;
            if (dis[nodo] < w) continue;
            for (Pair to : g[nodo]) {
                int v = to.first;
                int cost = to.second;
                if (dis[nodo] + cost < dis[v]) {
                    dis[v] = dis[nodo] + cost;
                    pq.add(new Pair(v, dis[v]));
                }
            }
        }

        return dis;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        ArrayList<Pair>[] grafo = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            grafo[i] = new ArrayList<>();
        }

        for (int i = 0; i < m; i++) {
            int nodo1 = sc.nextInt();
            int nodo2 = sc.nextInt();
            int peso = sc.nextInt();
            grafo[nodo1].add(new Pair(nodo2, peso));
            grafo[nodo2].add(new Pair(nodo1, peso));
        }

        int origen = 0; 
        int[] dist = dijkstra(grafo, origen, n);
        for(int i = 0; i < n; i++){
            System.out.println("La distancia minima de 0 a "+i+" es "+dist[i]);
            
        }  
    }
}