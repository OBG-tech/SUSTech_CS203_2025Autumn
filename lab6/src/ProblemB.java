//import java.io.*;
//import java.util.ArrayList;
//import java.util.StringTokenizer;
//
//public class ProblemB {
//    public static void main(String[] args) {
//        QReader in = new QReader();
//        QWriter out = new QWriter();
//
//        int n = in.nextInt();
//        int num = in.nextInt();
//        Node[] a = new Node[n];
//        for (int i = 0; i < n; i++) {
//            a[i] = new Node();
//        }
//        for (int i = 0; i < n - 1; i++) {
//            int u = in.nextInt();
//            int v = in.nextInt();
//            int w = in.nextInt();
//            a[u - 1].children.add(a[v - 1]);
//            a[u - 1].path.add(w);
//            a[v - 1].children.add(a[u - 1]);
//            a[v - 1].path.add(w);
//        }
//
//        Node[] queue = new Node[n];
//        int right = 1;
//        int left = 0;
//        a[0].isVisited = true;
//        queue[0] = a[0];
//        int count = 0;
//        Node father;
//        for (int i = 1; i <= n; i++) {
//            father = queue[left++];
//            for (int j = 0; j < father.children.size(); j++) {
//                if (!father.children.get(j).isVisited) {
//                    queue[right++] = father.children.get(j);
//                    father.children.get(j).isVisited = true;
//                    father.children.get(j).length = father.length + father.path.get(j);
//                }
//            }
////            if (father.length == num && father.children.size() == 1) {
////                count++;
////            }
//            out.print(father.length + " ");
//        }
////        out.print(count);
//        out.close();
//    }
//}
//
//class Node {
//    ArrayList<Node> children = new ArrayList<>();
//    boolean isVisited = false;
//    ArrayList<Integer> path = new ArrayList<>();
//    int length = 0;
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
