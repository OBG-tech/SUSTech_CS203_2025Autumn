//import java.io.*;
//import java.util.Arrays;
//import java.util.StringTokenizer;
//
//public class ProblemA {
//    static final long INF = Long.MAX_VALUE / 4;
//
//    public static void main(String[] args) {
//        QReader in = new QReader();
//        QWriter out = new QWriter();
//
//        int n = in.nextInt();
//        int m = in.nextInt();
//
//        Graph g = new Graph(n, m);
//
//        for (int i = 0; i < m; i++) {
//            int u = in.nextInt();
//            int v = in.nextInt();
//            int w = in.nextInt();
//            g.addEdge(u, v, w);
//        }
//
//        int start = in.nextInt();
//        long ans = dijkstra(g, start, n);//n: 终点
//
//        out.println(ans >= INF ? -1 : ans);
//        out.close();
//    }
//
//    static long dijkstra(Graph g, int start, int target) {
//        long[] dist = new long[g.n + 1];
//        boolean[] vis = new boolean[g.n + 1];
//        Arrays.fill(dist, INF);
//
//        dist[start] = 0;
//
//        MinHeap heap = new MinHeap(2 * g.m + 5);
//        heap.push(start, 0);
//
//        while (!heap.isEmpty()) {
//            long[] top = heap.pop();
//            int u = (int) top[0];
//            long du = top[1];
//
//            if (vis[u]) continue;
//            vis[u] = true;
//
//            if (u == target) return du;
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
//        return dist[target];
//    }
//}
//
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
//
//class QReader {
//    private final BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
//    private StringTokenizer tokenizer = new StringTokenizer("");
//
//    private String innerNextLine() {
//        try {
//            return reader.readLine();
//        } catch (IOException e) {
//            return null;
//        }
//    }
//
//    private boolean hasNext() {
//        while (!tokenizer.hasMoreTokens()) {
//            String line = innerNextLine();
//            if (line == null) return false;
//            tokenizer = new StringTokenizer(line);
//        }
//        return true;
//    }
//
//    String next() {
//        hasNext();
//        return tokenizer.nextToken();
//    }
//
//    int nextInt() {
//        return Integer.parseInt(next());
//    }
//}
//
//class QWriter implements Closeable {
//    private final BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));
//
//    void println(Object x) {
//        try {
//            writer.write(x.toString());
//            writer.newLine();
//        } catch (IOException ignored) {
//        }
//    }
//
//    public void close() {
//        try {
//            writer.close();
//        } catch (IOException ignored) {
//        }
//    }
//}
