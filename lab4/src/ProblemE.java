//import java.io.*;
//import java.util.*;
//
//public class ProblemE {
//    public static void main(String[] args) {
//        QReader in = new QReader();
//        QWriter out = new QWriter();
//        Node[] AllNodes = new Node[2000001];
////        Random in = new Random();
////        int l = in.nextInt(100000);
////        int[] arr = new int[l+1];
////        for(int i = 0; i < l; i++){
////            arr[i] = in.nextInt(1000000000);
////        }
////        arr[l] = -1;
////        int r = 0;
//
//        int t = in.nextInt();
//        int count = 0;
//        int a1 = 0;
//        while (a1 != -1) {
//            a1 = in.nextInt();
////            a1 = arr[r++];
//            Node temp = new Node(a1, count);
//            AllNodes[count++] = temp;
//        }
//        int length = count;
//        count = 0;
//        int[] maxs = new int[length - t];//store max number
//
//        Node head = new Node((int) 2e9, -1);
//        Node tail = AllNodes[length - 1];
//        head.next = tail;
//        tail.pre = head;
//        Node cur;
//
//        //first time
//        for (; count < t; count++) {
//            while (AllNodes[count].value > tail.pre.value) {//
//                cur = tail.pre;
//                cur.pre.next = cur.next;
//                cur.next.pre = cur.pre;
//            }
//            AllNodes[count].pre = tail.pre;
//            tail.pre.next = AllNodes[count];
//            AllNodes[count].next = tail;
//            tail.pre = AllNodes[count];
//        }
//        maxs[0] = head.next.value;
//
//        for (int i = 1; i < length - t; i++) {
//            if (AllNodes[count].index - head.next.index >= t) {
//                head.next.next.pre = head;
//                head.next = head.next.next;
//            }
//            while (AllNodes[count].value > tail.pre.value) {//
//                cur = tail.pre;
//                cur.pre.next = cur.next;
//                cur.next.pre = cur.pre;
//            }
//            AllNodes[count].pre = tail.pre;
//            tail.pre.next = AllNodes[count];
//            AllNodes[count].next = tail;
//            tail.pre = AllNodes[count];
//            maxs[i] = head.next.value;
//            count++;
////            PrintNode(head, tail);
//        }
//
//        int result = maxs[0];
//        for (int i = 1; i < length - t; i++) {
//            result ^= maxs[i];
//        }
//        out.println(result);
//        out.close();
//    }
//
//    static void PrintNode(Node head, Node tail) {
//        Node cur = head.next;
//        while (cur != tail) {
//            System.out.print(cur.value + " ");
//            cur = cur.next;
//        }
//        System.out.println("");
//    }
//}
//
//class Node {
//    int value;
//    int index;
//    Node pre;
//    Node next;
//
//    public Node(int value, int index) {
//        this.value = value;
//        this.index = index;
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