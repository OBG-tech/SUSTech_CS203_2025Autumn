//import java.io.*;
//import java.util.ArrayList;
//import java.util.StringTokenizer;
//
////是不是二叉树
////是否完全
////大顶堆或小顶堆
//public class ProblemA {
//    public static void main(String[] args) {
//        QReader in = new QReader();
//        QWriter out = new QWriter();
//
//        int T= in.nextInt();
//        outloop:
//        for(int i = 1; i <= T; i++){
//            boolean isSmall = false;
//            boolean flag = false;
//            int n = in.nextInt();
//            Node[] nodes = new Node[n+1];
//            for(int j = 1; j <= n; j++){
//                int val = in.nextInt();
//                Node temp = new Node(val);
//                nodes[j] = temp;
//            }
//            for(int j = 0; j < n - 1; j++){
//                int x = in.nextInt();
//                int y = in.nextInt();
//                if(j == 0){
//                    isSmall = nodes[x].value < nodes[y].value;
//                }else{
//                    if((nodes[x].value>nodes[y].value && isSmall) || (nodes[x].value<nodes[y].value && !isSmall)){
//                        flag =  true;
//                    }
//                }
//                nodes[y].father = nodes[x];
//                nodes[x].sons.add(nodes[y]);
//            }
//            if(flag){
//                out.println("Case #" + i + ": NO");
//                continue;
//            }
//
//            Node root = new Node(0);
//            for(int j = 1; j < n; j++){
//                if(nodes[j].sons.size() > 2){
//                    out.println("Case #" + i + ": NO");
//                    continue outloop;
//                }
//                if(nodes[j].father == null){
//                    root = nodes[j];
//                }
//            }
//
//            int count = 2;
//            int left = 0;
//            int right = 1;
//            Node[] queue = new Node[n+1];
//            queue[0] = root;
//            while(left < right){
//                Node cur = queue[left++];
//                for(int j = 0; j < cur.sons.size(); j++) {
//                    queue[right++] = cur.sons.get(j);
//                }
//                if(count < cur.sons.size()){
//                    out.println("Case #" + i + ": NO");
//                    break outloop;
//                }
//                count = cur.sons.size();
//            }//check full
//
//            out.println("Case #" + i + ": YES");
//        }
//        out.close();
//    }
//}
//
//class Node{
//    int value;
//    Node father;
//    ArrayList<Node> sons = new ArrayList<>();
//    public Node(int value){
//        this.value = value;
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
