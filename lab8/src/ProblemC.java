//import java.io.*;
//import java.util.ArrayList;
//import java.util.StringTokenizer;
//
//public class ProblemC {
//    public static void main(String[] args) {
//        QReader in = new QReader();
//        QWriter out = new QWriter();
//
//        int T = in.nextInt();
//        for (int i = 0; i < T; i++) {
//            int n = in.nextInt();
//            int m = in.nextInt();
//
//            Node[] nodes = new Node[n + 1];//nodes[0] unused
//            for (int j = 0; j < m; j++) {
//                int u = in.nextInt();
//                int v = in.nextInt();
//
//                if (nodes[u] == null) {
//                    nodes[u] = new Node(u);
//                }
//                if (nodes[v] == null) {
//                    nodes[v] = new Node(v);
//                }
//
//                nodes[u].children.add(nodes[v]);
//                nodes[v].children.add(nodes[u]);
//            }
//
//            Node root = nodes[1];
//            Node[] queue = new Node[n + 1];
//            int right = 1;
//            int left = 0;
//            queue[0] = root;
//            root.isVisited = true;
//            while (left < right) {
//                root = queue[left++];
//                for (int k = 0; k < root.children.size(); k++) {
//                    if (!root.children.get(k).isVisited) {
//                        queue[right++] = root.children.get(k);
//                        root.children.get(k).isVisited = true;
//                        root.children.get(k).deepth = root.deepth + 1;
//                    }
//                }
//                if(root.deepth % 2 ==0){
//                    root.isSpecial = true;
//                }
//            }
//            int count = 0;
//            for(int j = 1; j <= n; j++){
//                if(nodes[j].isSpecial){
//                    count++;
//                }
//            }
//            if(count <= n/2){
//                out.println(count);
//                for(int j = 1; j <= n; j++){
//                    if(nodes[j].isSpecial){
//                        out.print(nodes[j].val + " ");
//                    }
//                }
//                out.println("");
//            }else{
//                out.println(n - count);
//                for(int j = 1; j <= n; j++){
//                    if(!nodes[j].isSpecial){
//                        out.print(nodes[j].val + " ");
//                    }
//                }
//                out.println("");
//            }
//        }
//        out.close();
//    }
//}
//
//class Node {
//    int val;
//    ArrayList<Node> children;
//    boolean isVisited;
//    int deepth;
//    boolean isSpecial;
//
//    public Node(int val) {
//        this.val = val;
//        this.children = new ArrayList<>();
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
