//import java.io.*;
//import java.util.*;
//
//public class ProblemC {
//    static public void main(String[] args) {
//        QReader in = new QReader();
//        QWriter out = new QWriter();
//
//        int n = in.nextInt();
//        int m = in.nextInt();
//
//        int[][] matrix = new int[n][m];
//        for (int i = 0; i < n; i++) {
//            for (int j = 0; j < m; j++) {
//                matrix[i][j] = in.nextInt();
//            }
//        }
//
//        int V = n * m;
//        int undirectedE = n * (m - 1) + m * (n - 1);
//        int directedE = undirectedE * 2;
//        Graph g = new Graph(V, directedE);
//
//        for (int i = 0; i < n; i++) {
//            for (int j = 0; j < m; j++) {
//                int uId = i * m + j + 1;
//
//                if (i - 1 >= 0) {
//                    int vId = (i - 1) * m + j + 1;
//                    long w = (long) matrix[i][j] * matrix[i - 1][j];
//                    g.addEdge(uId, vId, w);
//                }
//                if (i + 1 < n) {
//                    int vId = (i + 1) * m + j + 1;
//                    long w = (long) matrix[i][j] * matrix[i + 1][j];
//                    g.addEdge(uId, vId, w);
//                }
//                if (j - 1 >= 0) {
//                    int vId = i * m + (j - 1) + 1;
//                    long w = (long) matrix[i][j] * matrix[i][j - 1];
//                    g.addEdge(uId, vId, w);
//                }
//                if (j + 1 < m) {
//                    int vId = i * m + (j + 1) + 1;
//                    long w = (long) matrix[i][j] * matrix[i][j + 1];
//                    g.addEdge(uId, vId, w);
//                }
//            }
//        }
//
//        long ans = primMax(g, V);
//        out.println(ans);
//        out.close();
//    }
//
//    static final long NEG_INF = Long.MIN_VALUE / 4;
//
//    static long primMax(Graph g, int n) {
//        long[] key = new long[n + 1];
//        boolean[] vis = new boolean[n + 1];
//        Arrays.fill(key, NEG_INF);
//
//        key[1] = 0;
//
//        MaxHeap heap = new MaxHeap(g.m + 5);
//        heap.push(1, 0);
//
//        long total = 0;
//        int picked = 0;
//
//        while (!heap.isEmpty() && picked < n) {
//            long[] top = heap.pop();
//            int u = (int) top[0];
//            long ku = top[1];
//
//            if (vis[u]) continue;
//
//            vis[u] = true;
//            total += ku;
//            picked++;
//
//            for (int e = g.head[u]; e != -1; e = g.next[e]) {
//                int v = g.to[e];
//                long w = g.w[e];
//
//                if (!vis[v] && w > key[v]) {
//                    key[v] = w;
//                    heap.push(v, key[v]);
//                }
//            }
//        }
//        return total;
//    }
//}
//
//class MaxHeap {
//    int size = 0;
//    int[] node;
//    long[] dist;
//
//    MaxHeap(int cap) {
//        node = new int[cap + 1];
//        dist = new long[cap + 1];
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
//            if (dist[p] >= dist[i]) break;
//            swap(i, p);
//            i = p;
//        }
//    }
//
//    void siftDown(int i) {
//        while (true) {
//            int l = i << 1, r = l + 1, s = i;
//            if (l <= size && dist[l] > dist[s]) s = l;
//            if (r <= size && dist[r] > dist[s]) s = r;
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
//class Graph {
//    int n, m;
//    int[] head, to, next;
//    int idx = 0;
//    long[] w;
//
//    Graph(int n, int m) {
//        this.n = n;
//        this.m = m;
//        head = new int[n + 1];
//        Arrays.fill(head, -1);
//        to = new int[m + 5];
//        w = new long[m + 5];
//        next = new int[m + 5];
//    }
//
//    void addEdge(int u, int v, long weight) {
//        to[idx] = v;
//        w[idx] = weight;
//        next[idx] = head[u];
//        head[u] = idx++;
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
//        } catch (IOException ignored) {}
//    }
//
//    public void close() {
//        try {
//            writer.close();
//        } catch (IOException ignored) {}
//    }
//}
