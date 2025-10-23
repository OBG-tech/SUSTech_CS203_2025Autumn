import java.io.*;
import java.util.*;

public class ProblemF {
    public static void main(String[] args) {
        QReader in = new QReader();
        QWriter out = new QWriter();
//        Random in = new Random();

        int T = in.nextInt();
        for (int t = 0; t < T; t++) {
            int n = in.nextInt();
            Node head = new Node((int) -2e9);
            Node tail = new Node((int) 2e9);
            head.next = tail;
            tail.pre = head;
            Node cur = tail;

            Node[][] SepcNodes = new Node[n][2];//0:left 1:right

            for (int i = 0; i < n; i++) {
                Node temp = new Node(in.nextInt());
                temp.pre = cur.pre;
                cur.pre.next = temp;
                temp.next = cur;
                cur.pre = temp;
            }

            int index = 0;
            cur = head.next;

            for (int i = 0; i < n; i++) {
                if (cur.value > cur.next.value) {
                    if (!cur.tailFlag) {
                        SepcNodes[index][0] = cur.pre;
                    }
                    cur.next.tailFlag = true;
                } else if (cur.tailFlag) {
                    SepcNodes[index++][1] = cur.next;
                }
                cur = cur.next;
            }

            Node[][] tempSepcNodes = new Node[n][2];
            while (index > 0) {
                int count = 0;
                for (int i = 0; i < index; i++) {
                    Node left = SepcNodes[i][0];
                    Node right = SepcNodes[i][1];

                    if(left.tailFlag){
                        left = SepcNodes[i - 1][0];
                    }
                    left.next = right;
                    right.pre = left;

                    if (left.value > right.value) {
                        left.tailFlag = true;
                        right.tailFlag = true;
                        tempSepcNodes[count][0] = left.pre;
                        tempSepcNodes[count][1] = right.next;
                        count++;
                    }
                }
                index = count;
                SepcNodes = tempSepcNodes;
            }

//            while (index > 0) {
//                int count = 0;
//                Node[][] tempSepcNodes = new Node[n][2];//0:left 1:right
//                for (int i = 0; i < index; i++) {
//                    Node left = SepcNodes[i][0];
//                    Node right = SepcNodes[i][1];
//
//                    left.next = right;
//                    right.pre = left;
//
//                    if (left.value > right.value) {
//                        tempSepcNodes[count][0] = left.pre;
//                        tempSepcNodes[count][1] = right.next;
//                        count++;
//                    }
//                }
//                index = count;
//                SepcNodes = tempSepcNodes;
//            }

            PrintNode(head, tail, out);
        }
        out.close();
    }

    static void PrintNode(Node head, Node tail, QWriter out) {
        Node cur = head.next;
        while (cur != tail) {
            out.print(cur.value + " ");
            cur = cur.next;
        }
        out.println("");
    }
}

class Node {
    int value;
    Node pre;
    Node next;
    boolean tailFlag;

    public Node(int value) {
        this.value = value;
        tailFlag = false;
    }
}

class QReader {
    private BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    private StringTokenizer tokenizer = new StringTokenizer("");

    private String innerNextLine() {
        try {
            return reader.readLine();
        } catch (IOException e) {
            return null;
        }
    }

    public boolean hasNext() {
        while (!tokenizer.hasMoreTokens()) {
            String nextLine = innerNextLine();
            if (nextLine == null) {
                return false;
            }
            tokenizer = new StringTokenizer(nextLine);
        }
        return true;
    }

    public String nextLine() {
        tokenizer = new StringTokenizer("");
        return innerNextLine();
    }

    public String next() {
        hasNext();
        return tokenizer.nextToken();
    }

    public int nextInt() {
        return Integer.parseInt(next());
    }

    public long nextLong() {
        return Long.parseLong(next());
    }
}

class QWriter implements Closeable {
    private BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

    public void print(Object object) {
        try {
            writer.write(object.toString());
        } catch (IOException e) {
            return;
        }
    }

    public void println(Object object) {
        try {
            writer.write(object.toString());
            writer.write("\n");
        } catch (IOException e) {
            return;
        }
    }

    @Override
    public void close() {
        try {
            writer.close();
        } catch (IOException e) {
            return;
        }
    }
}