//import java.io.*;
//import java.util.Arrays;
//import java.util.StringTokenizer;
//
//public class ProblemC {
//    public static void main(String[] args) {
//        QReader in = new QReader();
//        QWriter out = new QWriter();
//
//        int T = in.nextInt();
//        for (int t = 0; t < T; t++) {
//            int N = in.nextInt();
//            int[] preOrder = new int[N];
//            int[] inOrder = new int[N];
//            for (int i = 0; i < N; i++) {
//                preOrder[i] = in.nextInt();
//            }
//            for (int i = 0; i < N; i++) {
//                inOrder[i] = in.nextInt();
//            }
//            getPostOrder(preOrder, inOrder,out);
//            out.println("");
//        }
//        out.close();
//    }
//
//    static void getPostOrder(int[] preOrder, int[] inOrder, QWriter out) {
//        Node root = Divide(preOrder, inOrder, null);
////        System.out.println(root.value);
//        Traverse(root, out);
//    }
//
//    static Node Divide(int[] preOrder, int[] inOrder, Node preRoot) {
//        if(inOrder.length == 1) return new Node(inOrder[0]);
//        else if(inOrder.length == 0) return null;
//
//        int root = preOrder[0];
//        Node cur = new Node(root);
//        if (preRoot != null) cur.father = preRoot;
//        int index = 0;
//        for (index = 0; index < inOrder.length; index++) {
//            if (inOrder[index] == root) break;
//        }
//        int[] preLeft = Arrays.copyOfRange(preOrder, 1, index + 1);
//        int[] inLeft = Arrays.copyOfRange(inOrder, 0, index);
//        int[] preRight = Arrays.copyOfRange(preOrder, index + 1, preOrder.length);
//        int[] inRight = Arrays.copyOfRange(inOrder, index + 1, inOrder.length);
//
//        Node left = Divide(preLeft, inLeft, preRoot);
//        Node right = Divide(preRight, inRight, preRoot);
//        if(left != null) cur.left = left;
//        if(right != null) cur.right = right;
//        return cur;
//    }
//
//    static void Traverse(Node root, QWriter out) {
//        if(root.left!=null)Traverse(root.left,out);
//        if(root.right!=null)Traverse(root.right,out);
//        out.print(root.value + " ");
//    }
//}
//
//class Node {
//    Node left, right;
//    Node father;
//    int value;
//
//    Node(int value) {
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