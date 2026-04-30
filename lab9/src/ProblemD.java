import java.io.*;
import java.util.Arrays;
import java.util.StringTokenizer;

public class ProblemD {
    static long[] TMP;

    public static void main(String[] args) {
        QReader in = new QReader();
        QWriter out = new QWriter();

        int n = in.nextInt();
        int m = in.nextInt();
        int k = in.nextInt();
        int c = in.nextInt();

        int[] color = new int[n];
        int[] cnt = new int[k];

        for (int i = 0; i < n; i++) {
            color[i] = in.nextInt() - 1;
            cnt[color[i]]++;
        }

        int[][] nodesByColor = new int[k][];
        for (int col = 0; col < k; col++) nodesByColor[col] = new int[cnt[col]];
        int[] fill = new int[k];
        for (int i = 0; i < n; i++) {
            int col = color[i];
            nodesByColor[col][fill[col]++] = i;
        }

        Graph g = new Graph(n, 2 * m + 5);
        for (int i = 0; i < m; i++) {
            int u = in.nextInt() - 1;
            int v = in.nextInt() - 1;
            g.addEdge(u, v, 1);
            g.addEdge(v, u, 1);
        }

        int[][] dist = new int[k][n];
        int[] q = new int[n];

        for (int col = 0; col < k; col++) {
            Arrays.fill(dist[col], -1);

            int qs = 0, qe = 0;
            int[] src = nodesByColor[col];
            for (int s = 0; s < src.length; s++) {
                int v = src[s];
                dist[col][v] = 0;
                q[qe++] = v;
            }

            while (qs < qe) {
                int v = q[qs++];
                int dv = dist[col][v];
                for (int e = g.head[v]; e != -1; e = g.next[e]) {
                    int u = g.to[e];
                    if (dist[col][u] == -1) {
                        dist[col][u] = dv + 1;
                        q[qe++] = u;
                    }
                }
            }
        }

        long[] arr = new long[k];
        TMP = new long[k];

        for (int v = 0; v < n; v++) {
            for (int col = 0; col < k; col++) {
                arr[col] = dist[col][v];
            }
            Sort(arr);

            long sum = 0;
            for (int i = 0; i < c; i++) sum += arr[i];

            if (v > 0) out.print(" ");
            out.print(sum);
        }
        out.println("");
        out.close();
    }

    static long[] Sort(long[] arr) {
        if (arr == null || arr.length <= 1) return arr;
        mergeSort(arr, 0, arr.length);
        return arr;
    }

    static void mergeSort(long[] a, int l, int r) {
        if (r - l <= 1) return;
        int mid = (l + r) >>> 1;
        mergeSort(a, l, mid);
        mergeSort(a, mid, r);
        merge(a, l, mid, r);
    }

    static void merge(long[] a, int l, int mid, int r) {
        int i = l, j = mid, p = l;
        while (i < mid && j < r) {
            if (a[i] <= a[j]) TMP[p++] = a[i++];
            else TMP[p++] = a[j++];
        }
        while (i < mid) TMP[p++] = a[i++];
        while (j < r) TMP[p++] = a[j++];
        for (int t = l; t < r; t++) a[t] = TMP[t];
    }
}

class Graph {
    int n, m;
    int[] head, to, next;
    int idx = 0;
    int[] w;

    Graph(int n, int m) {
        this.n = n;
        this.m = m;
        head = new int[n + 1];
        Arrays.fill(head, -1);
        to = new int[m + 5];
        w = new int[m + 5];
        next = new int[m + 5];
    }

    void addEdge(int u, int v, int weight) {
        to[idx] = v;
        w[idx] = weight;
        next[idx] = head[u];
        head[u] = idx++;
    }
}

class QReader {
    private BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    private StringTokenizer tokenizer = new StringTokenizer("");

    private String innerNextLine() {
        try {
            return reader.readLine();
        } catch (IOException e) {
            return null;
        }
    }

    public boolean hasNext() {
        while (!tokenizer.hasMoreTokens()) {
            String nextLine = innerNextLine();
            if (nextLine == null) {
                return false;
            }
            tokenizer = new StringTokenizer(nextLine);
        }
        return true;
    }

    public String nextLine() {
        tokenizer = new StringTokenizer("");
        return innerNextLine();
    }

    public String next() {
        hasNext();
        return tokenizer.nextToken();
    }

    public int nextInt() {
        return Integer.parseInt(next());
    }

    public long nextLong() {
        return Long.parseLong(next());
    }
}

class QWriter implements Closeable {
    private BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

    public void print(Object object) {
        try {
            writer.write(object.toString());
        } catch (IOException e) {
            return;
        }
    }

    public void println(Object object) {
        try {
            writer.write(object.toString());
            writer.write("\n");
        } catch (IOException e) {
            return;
        }
    }

    @Override
    public void close() {
        try {
            writer.close();
        } catch (IOException ignored) {
        }
    }
}
