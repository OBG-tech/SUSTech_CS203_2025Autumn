//import java.io.*;
//import java.util.Arrays;
//import java.util.StringTokenizer;
//
//public class ProblemB {
//
//    static int[] fa, rk;
//    static int comp;
//
//    static int find(int x) {
//        while (fa[x] != x) {
//            fa[x] = fa[fa[x]];
//            x = fa[x];
//        }
//        return x;
//    }
//
//    static boolean union(int a, int b) {
//        int ra = find(a), rb = find(b);
//        if (ra == rb) return false;
//        if (rk[ra] < rk[rb]) fa[ra] = rb;
//        else if (rk[ra] > rk[rb]) fa[rb] = ra;
//        else {
//            fa[rb] = ra;
//            rk[ra]++;
//        }
//        comp--;
//        return true;
//    }
//
//    static long[] Sort(long[] arr) {
//        if (arr == null || arr.length <= 1) return arr;
//
//        int mid = arr.length / 2;
//        long[] left = Arrays.copyOfRange(arr, 0, mid);
//        long[] right = Arrays.copyOfRange(arr, mid, arr.length);
//
//        return merge(Sort(left), Sort(right));
//    }
//
//    static long[] merge(long[] arr1, long[] arr2) {
//        int n = arr1.length;
//        int m = arr2.length;
//        long[] sortedArr = new long[n + m];
//
//        int j = 0; // arr1
//        int k = 0; // arr2
//
//        for (int i = 0; i < n + m; i++) {
//            if (j == n) {
//                sortedArr[i] = arr2[k++];
//                continue;
//            } else if (k == m) {
//                sortedArr[i] = arr1[j++];
//                continue;
//            }
//
//            if (arr1[j] > arr2[k]) {
//                sortedArr[i] = arr2[k++];
//            } else {
//                sortedArr[i] = arr1[j++];
//            }
//        }
//        return sortedArr;
//    }
//
//    static public void main(String[] args) {
//        QReader in = new QReader();
//        QWriter out = new QWriter();
//
//        int n = in.nextInt();
//        int m = in.nextInt();
//
//        Graph g = new Graph(n, m);
//
//        int[] U = new int[m];
//        int[] V = new int[m];
//        long[] W = new long[m];
//
//        long totalSum = 0;
//        for (int i = 0; i < m; i++) {
//            int u = in.nextInt();
//            int v = in.nextInt();
//            long w = in.nextLong();
//
//            U[i] = u; V[i] = v; W[i] = w;
//            totalSum += w;
//
//            g.addEdge(u, v, (int) w);
//            g.addEdge(v, u, (int) w);
//        }
//
//        fa = new int[n + 1];
//        rk = new int[n + 1];
//        comp = n;
//        for (int i = 1; i <= n; i++) fa[i] = i;
//
//        long keptSum = 0;
//
//        for (int i = 0; i < m; i++) {
//            if (W[i] < 0) {
//                keptSum += W[i];
//                union(U[i], V[i]);
//            }
//        }
//
//        final long OFFSET = 1000000000L; // 1e9
//        final int SHIFT = 20;
//        final long MASK = (1L << SHIFT) - 1;
//
//        long[] keys = new long[m];
//        for (int i = 0; i < m; i++) {
//            long ww = W[i] + OFFSET;
//            keys[i] = (ww << SHIFT) | (long) i;
//        }
//
//        long[] sortedKeys = Sort(keys);
//
//        for (int t = 0; t < m && comp > 1; t++) {
//            int i = (int) (sortedKeys[t] & MASK);
//            if (W[i] >= 0) {
//                if (union(U[i], V[i])) {
//                    keptSum += W[i];
//                }
//            }
//        }
//
//        long ans = totalSum - keptSum;
//        out.println(ans);
//        out.close();
//    }
//
//    static final long INF = Long.MAX_VALUE / 4;
//
//    static long prim(Graph g, int n) {
//        long[] key = new long[n + 1];
//        boolean[] vis = new boolean[n + 1];
//        Arrays.fill(key, INF);
//
//        key[1] = 0;
//
//        MinHeap heap = new MinHeap(2 * g.m + 5);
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
//                if (!vis[v] && w < key[v]) {
//                    key[v] = w;
//                    heap.push(v, key[v]);
//                }
//            }
//        }
//
//        return (picked == n) ? total : INF;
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
//        to = new int[2 * m + 5];
//        w = new int[2 * m + 5];
//        next = new int[2 * m + 5];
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
//
//    long nextLong() {
//        return Long.parseLong(next());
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
