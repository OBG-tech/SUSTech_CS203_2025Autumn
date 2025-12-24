import java.util.Arrays;

public class Main {
    public static void main(String[] args) {


    }

    //迪杰斯特拉算法
//    static final long INF = Long.MAX_VALUE / 4;
//    static long dijkstra(Graph g, int n) {
//        long[] dist = new long[n + 1];
//        boolean[] vis = new boolean[n + 1];
//        Arrays.fill(dist, INF);
//        dist[1] = 0;
//
//        MinHeap heap = new MinHeap(2 * g.m + 5);
//        heap.push(1, 0);
//
//        while (!heap.isEmpty()) {
//            long[] top = heap.pop();
//            int u = (int) top[0];
//            long du = top[1];
//
//            if (vis[u]) continue;
//            vis[u] = true;
//            if (u == n) return du;
//
//            for (int e = g.head[u]; e != -1; e = g.next[e]) {
//                int v = g.to[e];
//                long w = g.w[e];
//                if (!vis[v] && du + w < dist[v]) {
//                    dist[v] = du + w;
//                    heap.push(v, dist[v]);
//                }
//            }
//        }
//
//        return dist[n];
//    }
}

//class Graph {
//    int n, m;
//    int[] head, to, next;
//    int idx = 0;
//    int[] w;
//
//    Graph(int n, int m) {
//        this.n = n;
//        this.m = m;
//        head = new int[n + 1];
//        Arrays.fill(head, -1);
//        to = new int[m + 5];
//        w = new int[m + 5];
//        next = new int[m + 5];
//    }
//
//    void addEdge(int u, int v, int weight) {
//        to[idx] = v;
//        w[idx] = weight;
//        next[idx] = head[u];
//        head[u] = idx++;
//    }
//}
//
//class MinHeap {
//    int size = 0;
//    int[] node;
//    long[] dist;
//
//    MinHeap(int cap) {
//        node = new int[cap];
//        dist = new long[cap];
//    }
//
//    boolean isEmpty() {
//        return size == 0;
//    }
//
//    void push(int u, long d) {
//        int i = ++size;
//        node[i] = u;
//        dist[i] = d;
//        siftUp(i);
//    }
//
//    long[] pop() {
//        long[] res = new long[]{node[1], dist[1]};
//        node[1] = node[size];
//        dist[1] = dist[size];
//        size--;
//        siftDown(1);
//        return res;
//    }
//
//    void siftUp(int i) {
//        while (i > 1) {
//            int p = i >> 1;
//            if (dist[p] <= dist[i]) break;
//            swap(i, p);
//            i = p;
//        }
//    }
//
//    void siftDown(int i) {
//        while (true) {
//            int l = i << 1, r = l + 1, s = i;
//            if (l <= size && dist[l] < dist[s]) s = l;
//            if (r <= size && dist[r] < dist[s]) s = r;
//            if (s == i) break;
//            swap(i, s);
//            i = s;
//        }
//    }
//
//    void swap(int a, int b) {
//        int tn = node[a];
//        node[a] = node[b];
//        node[b] = tn;
//        long td = dist[a];
//        dist[a] = dist[b];
//        dist[b] = td;
//    }
//}