//import java.io.*;
//import java.util.ArrayList;
//import java.util.Arrays;
//import java.util.StringTokenizer;
//
//public class ProblemE {
//    static public void main(String[] args) {
//        QReader in = new QReader();
//        QWriter out = new QWriter();
//
//        int n = in.nextInt(); // vertices
//        int m = in.nextInt(); // edges
//        int s = in.nextInt(); // start (1-based)
//
//        KosarajuSCC kosaraju = new KosarajuSCC(n);
//        for (int i = 0; i < m; i++) {
//            int u = in.nextInt() - 1;
//            int v = in.nextInt() - 1;
//            kosaraju.addEdge(u, v);
//        }
//
//        kosaraju.run();
//
//        int[] comp = kosaraju.getCompId();
//        int sccCnt = kosaraju.getSccCount();
//        ArrayList<ArrayList<Integer>> adj = kosaraju.getAdj();
//
//        int startComp = comp[s - 1];
//
//        Graph dag = new Graph(sccCnt, m);
//
//        for (int u = 0; u < n; u++) {
//            int cu = comp[u];
//            for (int v : adj.get(u)) {
//                int cv = comp[v];
//                if (cu != cv) {
//                    dag.addEdge(cu, cv, 0);
//                }
//            }
//        }
//
//        boolean[] reach = new boolean[sccCnt];
//        int[] st = new int[sccCnt];
//        int top = 0;
//        st[top++] = startComp;
//        reach[startComp] = true;
//
//        while (top > 0) {
//            int u = st[--top];
//            for (int e = dag.head[u]; e != -1; e = dag.next[e]) {
//                int v = dag.to[e];
//                if (!reach[v]) {
//                    reach[v] = true;
//                    st[top++] = v;
//                }
//            }
//        }
//
//        int[] indeg = new int[sccCnt];
//        for (int u = 0; u < sccCnt; u++) {
//            if (reach[u]) continue;
//            for (int e = dag.head[u]; e != -1; e = dag.next[e]) {
//                int v = dag.to[e];
//                if (!reach[v]) indeg[v]++;
//            }
//        }
//
//        int ans = 0;
//        for (int c = 0; c < sccCnt; c++) {
//            if (!reach[c] && indeg[c] == 0) ans++;
//        }
//
//        out.println(ans);
//        out.close();
//    }
//}
//
//class KosarajuSCC {
//    private int n;
//    private ArrayList<ArrayList<Integer>> adj, revAdj;
//    private boolean[] visited;
//    private Stack stack; // finishing order
//    private ArrayList<ArrayList<Integer>> sccs;
//
//    private int[] compId;
//    private int sccCount;
//
//    public KosarajuSCC(int n) {
//        this.n = n;
//        adj = new ArrayList<>(n);
//        revAdj = new ArrayList<>(n);
//        for (int i = 0; i < n; i++) {
//            adj.add(new ArrayList<>());
//            revAdj.add(new ArrayList<>());
//        }
//        visited = new boolean[n];
//        stack = new Stack(n + 5);
//        sccs = new ArrayList<>();
//    }
//
//    public void addEdge(int u, int v) {
//        adj.get(u).add(v);
//    }
//
//    public int[] getCompId() { return compId; }
//    public int getSccCount() { return sccCount; }
//    public ArrayList<ArrayList<Integer>> getAdj() { return adj; }
//
//    public ArrayList<ArrayList<Integer>> run() {
//        Arrays.fill(visited, false);
//        int[] iter = new int[n];
//        int[] st = new int[n];
//
//        for (int u = 0; u < n; u++) {
//            if (!visited[u]) dfs1Iter(u, iter, st);
//        }
//
//        for (int u = 0; u < n; u++) {
//            for (int v : adj.get(u)) revAdj.get(v).add(u);
//        }
//
//        Arrays.fill(visited, false);
//        compId = new int[n];
//        Arrays.fill(compId, -1);
//        sccs.clear();
//        sccCount = 0;
//
//        int[] st2 = new int[n];
//        while (!stack.isEmpty()) {
//            int u = stack.pop();
//            if (!visited[u]) {
//                ArrayList<Integer> component = new ArrayList<>();
//                dfs2Iter(u, component, sccCount, st2);
//                sccs.add(component);
//                sccCount++;
//            }
//        }
//
//        return sccs;
//    }
//
//    private void dfs1Iter(int start, int[] iter, int[] st) {
//        int top = 0;
//        st[top++] = start;
//
//        while (top > 0) {
//            int u = st[top - 1];
//
//            if (!visited[u]) {
//                visited[u] = true;
//                iter[u] = 0;
//            }
//
//            if (iter[u] < adj.get(u).size()) {
//                int v = adj.get(u).get(iter[u]++);
//                if (!visited[v]) {
//                    st[top++] = v;
//                }
//            } else {
//                top--;
//                stack.push(u);
//            }
//        }
//    }
//
//    private void dfs2Iter(int start, ArrayList<Integer> comp, int cid, int[] st) {
//        int top = 0;
//        st[top++] = start;
//        visited[start] = true;
//
//        while (top > 0) {
//            int u = st[--top];
//            comp.add(u);
//            compId[u] = cid;
//
//            for (int v : revAdj.get(u)) {
//                if (!visited[v]) {
//                    visited[v] = true;
//                    st[top++] = v;
//                }
//            }
//        }
//    }
//}
//
//class Stack {
//    private int[] data;
//    private int size;
//
//    public Stack() { this(16); }
//
//    public Stack(int initialCapacity) {
//        if (initialCapacity < 1) initialCapacity = 1;
//        this.data = new int[initialCapacity];
//        this.size = 0;
//    }
//
//    public void push(int x) {
//        ensureCapacity(size + 1);
//        data[size++] = x;
//    }
//
//    public int pop() {
//        if (size == 0) throw new IllegalStateException("Stack is empty");
//        return data[--size];
//    }
//
//    public boolean isEmpty() { return size == 0; }
//
//    private void ensureCapacity(int need) {
//        if (need <= data.length) return;
//        int newCap = data.length * 2;
//        while (newCap < need) newCap *= 2;
//        int[] newData = new int[newCap];
//        for (int i = 0; i < size; i++) newData[i] = data[i];
//        data = newData;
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
