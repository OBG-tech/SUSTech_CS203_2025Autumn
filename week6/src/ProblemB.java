//import java.io.*;
//import java.util.StringTokenizer;
//
//public class ProblemB {
//    public static void main(String[] args) {
//        QReader in = new QReader();
//        QWriter out = new QWriter();
//
//        int T = in.nextInt();
//        for (int t = 0; t < T; t++) {
//            int n = in.nextInt();
//            String input = in.next();
//            HandlerMsg(input, out);
//        }
//        out.close();
//    }
//
//    static int HandlerMsg(String str, QWriter out) {
//        char[] msg = str.toCharArray();
//
//        Node head = new Node((int) 2e9);
//        Node tail = new Node((int) 2e9);
//        head.next = tail;
//        tail.pre = head;
//        Node cur = tail;
//
//        for (int i = 0; i < msg.length; i++) {
//            char c = msg[i];
//
//            if (c >= '0' && c <= '9') {
//                Node temp = new Node(c - '0');
//                temp.pre = cur.pre;
//                cur.pre.next = temp;
//                temp.next = cur;
//                cur.pre = temp;
//            }
//
//            else if (c == 'r') {
//                if (i + 1 < msg.length) {
//                    i++;
//                    char nextC = msg[i];
//                    if (cur == tail) {
//                        Node temp = new Node(nextC - '0');
//                        temp.pre = cur.pre;
//                        cur.pre.next = temp;
//                        temp.next = cur;
//                        cur.pre = temp;
//                        cur = temp;
//                    } else {
//                        cur.value = nextC - '0';
//                    }
//                }
//            }
//
//            else if (c == 'I') {
//                cur = head.next;
//            }
//
//            else if (c == 'H') {
//                if (cur != head.next) {
//                    cur = cur.pre;
//                }
//            }
//
//            else if (c == 'L') {
//                if (cur != tail) {
//                    cur = cur.next;
//                }
//            }
//
//            else if (c == 'x') {
//                if (cur != tail && cur != head) {
//                    cur.pre.next = cur.next;
//                    cur.next.pre = cur.pre;
//                    cur = cur.next;
//                }
//            }
//        }
//
//        PrintLink(head, tail, out);
//        return 0;
//    }
//
//    static public void PrintLink(Node head, Node tail, QWriter out) {
//        Node cur = head.next;
//        while (cur != tail) {
//            out.print(cur.value);
//            cur = cur.next;
//        }
//        out.println("");
//    }
//}
//
//class Node {
//    int value;
//    Node next;
//    Node pre;
//    public Node(int value) {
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
