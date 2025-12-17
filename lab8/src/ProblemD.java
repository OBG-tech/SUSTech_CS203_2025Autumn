//import java.io.*;
//import java.util.ArrayList;
//import java.util.StringTokenizer;
//
//public class ProblemD {
//    public static void main(String[] args) {
//        QReader in = new QReader();
//        QWriter out = new QWriter();
//
//        int T = in.nextInt();
//        for (int i = 0; i < T; i++) {
//            int n = in.nextInt();
//            int m = in.nextInt();
////            int q = in.nextInt();
//            Node[] nodes = new Node[n + 1];
//            int[][] target = new int[m][2];
//            for (int j = 0; j < n-1; j++) {
//                int x = in.nextInt();
//                int y = in.nextInt();
//                if (nodes[x] == null) {
//                    nodes[x] = new Node(x);
//                }
//                if (nodes[y] == null) {
//                    nodes[y] = new Node(y);
//                }
//                nodes[x].father.add(nodes[y]);
//                nodes[y].children.add(nodes[x]);
//            }
//            for (int j = 0; j < m; j++) {
//                target[j][0] = in.nextInt();
//                target[j][1] = in.nextInt();
//            }
//            int[] tick = new int[1];
//            tick[0] = 0;
//            Node[] stack = new Node[n + 1];
//            int[] cur = new int[1];
//            cur[0] = 1;
//            for (int k = 1; k <= n; k++) {
//                if (nodes[k].father.isEmpty()) {
//                    DFS(nodes[k], tick, stack, cur);
//                }
//            }
//            for(int k = 0; k < m; k++){
//                if(nodes[target[k][0]].inTick > nodes[target[k][1]].inTick &&
//                   nodes[target[k][0]].outTick < nodes[target[k][1]].outTick){
//                    out.println("Yes");
//                }else{
//                    out.println("No");
//                }
//            }
////            for(int k = 1; k <= n; k++){
////                out.println(k + " " + nodes[k].inTick + " " + nodes[k].outTick);
////            }
//        }
//        out.close();
//    }
//
//    static void DFS(Node node, int[] tick, Node[] stack, int[] cur) {
//        stack[cur[0]++] = node;
//        node.isVisited = true;
//        node.inTick = ++tick[0];
//
//        for (int i = 0; i < node.children.size(); i++) {
//            if (!node.children.get(i).isVisited) {
//                DFS(node.children.get(i), tick, stack, cur);
//            }
//        }
//
//        cur[0]--;
//        stack[cur[0]].outTick = ++tick[0];
//        stack[cur[0]] = null;
//    }
//}
//
//class Node {
//    int value;
//    int inTick;
//    int outTick;
//    ArrayList<Node> father;
//    ArrayList<Node> children;
//    boolean isVisited = false;
//
//    public Node(int value) {
//        this.value = value;
//        this.children = new ArrayList<>();
//        this.father = new ArrayList<>();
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
