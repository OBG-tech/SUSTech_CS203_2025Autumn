//import java.io.*;
//import java.util.ArrayList;
//import java.util.StringTokenizer;
//
//public class ProblemF {
//    static final long MOD = 1000000007L;
//
//    public static void main(String[] args) {
//        QReader in = new QReader();
//        QWriter out = new QWriter();
//
//        int T = in.nextInt();
//        for (int i = 0; i < T; i++) {
//            int n = in.nextInt();
//            int m = in.nextInt();
//            Node[] nodes = new Node[n + 1];
//
//            for (int j = 1; j < n + 1; j++) {
//                nodes[j] = new Node(in.nextInt(), in.nextInt(), j);
//            }
//            for (int j = 1; j < m + 1; j++) {
//                int u = in.nextInt();
//                int v = in.nextInt();
//
//                nodes[u].children.add(nodes[v]);
//                nodes[v].father.add(nodes[u]);
//            }
//            long sum = 0;
//            for (int k = 1; k < n + 1; k++) {
//                Node target = nodes[k];
//                findWays(target);
//                sum = (sum + target.sum * target.b) % MOD;
//            }
//            out.println(sum);
//        }
//        out.close();
//    }
//
//    static void findWays(Node target) {
//        if (target.isVisited) return;
//        for (int i = 0; i < target.father.size(); i++) {
//            if (!target.father.get(i).isVisited) {
//                findWays(target.father.get(i));
//            }
//        }
//        if (target.father.isEmpty()) {
//            target.sum = 0;
//        } else {
//            for (int i = 0; i < target.father.size(); i++) {
//                target.sum = (target.sum + target.father.get(i).sum + target.father.get(i).a) % MOD;
//            }
//        }
//        target.isVisited = true;
//    }
//}
//
//class Node {
//    int a;
//    int b;
//    int index;
//    long sum = 0;
//    ArrayList<Node> children;
//    ArrayList<Node> father;
//    boolean isVisited = false;
//
//    public Node(int a, int b, int index) {
//        this.a = a;
//        this.b = b;
//        this.index = index;
//        children = new ArrayList<>();
//        father = new ArrayList<>();
//    }
//}
//
//class QReader {
//    private BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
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
//    public boolean hasNext() {
//        while (!tokenizer.hasMoreTokens()) {
//            String nextLine = innerNextLine();
//            if (nextLine == null) {
//                return false;
//            }
//            tokenizer = new StringTokenizer(nextLine);
//        }
//        return true;
//    }
//
//    public String nextLine() {
//        tokenizer = new StringTokenizer("");
//        return innerNextLine();
//    }
//
//    public String next() {
//        hasNext();
//        return tokenizer.nextToken();
//    }
//
//    public int nextInt() {
//        return Integer.parseInt(next());
//    }
//
//    public long nextLong() {
//        return Long.parseLong(next());
//    }
//}
//
//class QWriter implements Closeable {
//    private BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));
//
//    public void print(Object object) {
//        try {
//            writer.write(object.toString());
//        } catch (IOException e) {
//            return;
//        }
//    }
//
//    public void println(Object object) {
//        try {
//            writer.write(object.toString());
//            writer.write("\n");
//        } catch (IOException e) {
//            return;
//        }
//    }
//
//    @Override
//    public void close() {
//        try {
//            writer.close();
//        } catch (IOException e) {
//            return;
//        }
//    }
//}
