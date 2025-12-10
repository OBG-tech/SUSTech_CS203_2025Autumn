//import java.io.*;
//import java.util.StringTokenizer;
//import java.util.ArrayList;
//
//public class ProblemB {
//    public static void main(String[] args) {
//        QReader in = new QReader();
//        QWriter out = new QWriter();
//
//        int T = in.nextInt();
//        for(int i = 0; i < T; i++){
//            int n = in.nextInt();
//            int m = in.nextInt();
//            int s = in.nextInt();
//
//            Node[] nodes = new Node[n+1];//nodes[0] unused
//            for(int j = 0; j < m; j++){
//                int u = in.nextInt();
//                int v = in.nextInt();
//
//                if(nodes[u] == null){
//                    nodes[u] = new Node(u);
//                }
//                if(nodes[v] == null){
//                    nodes[v] = new Node(v);
//                }
//
//                nodes[u].children.add(nodes[v]);
//                nodes[v].children.add(nodes[u]);
//            }
//
//            Node root = nodes[s];
//            int[] path = new int[n+1];
//            if(root == null){
//                for(int j = 1; j <= n; j++){
//                    path[j] = -1;
//                }
//                path[s] = 0;
//                for(int j = 1; j <= n; j++){
//                    out.print(path[j] + " ");
//                }
//                out.println("");
//                continue;
//            }
//            Node[] queue = new Node[n+1];
//            int right = 1;
//            int left = 0;
//            queue[0] = root;
//            root.isVisited = true;
//            while(left < right){
//                root = queue[left++];
//                for(int k = 0; k < root.children.size(); k++){
//                    if(!root.children.get(k).isVisited){
//                        queue[right++] = root.children.get(k);
//                        root.children.get(k).isVisited = true;
//                        path[root.children.get(k).val] = path[root.val] + 1;
//                    }
//                }
//            }
//            for(int j = 1; j <= n; j++){
//                if(path[j] == 0){
//                    path[j] = -1;
//                }
//            }
//            path[s] = 0;
//            for(int j = 1; j <= n; j++){
//                out.print(path[j] + " ");
//            }
//            out.println("");
//        }
//        out.close();
//    }
//}
//
//class Node{
//    int val;
//    ArrayList<Node> children;
//    boolean isVisited;
//
//    public Node(int val){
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