import java.io.*;
import java.util.StringTokenizer;

public class ProblemC{
    public static void main(String[] args) {
        QReader in = new QReader();
        QWriter out = new QWriter();

        int T = in.nextInt();

        for (int i = 0; i < T; i++) {
            int m = in.nextInt();//numbers
            int n = in.nextInt();//change times
            Node head = new Node((int) 2e9);
            Node tail = new Node((int) 2e9);
            head.next = tail;
            tail.pre = head;

            for (int j = 0; j < m; j++) {
                Node temp = new Node(in.nextInt());
                temp.pre = tail.pre;
                tail.pre.next = temp;
                temp.next = tail;
                tail.pre = temp;
            }

            for (int j = 0; j < n; j++) {
                int x1 = in.nextInt();
                int x2 = in.nextInt();
                int x3 = in.nextInt();
                int x4 = in.nextInt();
                Node tempCur = head.next;
                Node nodeX1 = head;
                Node nodeX2 = head;
                Node nodeX3 = tail;
                Node nodeX4 = tail;
                while (true) {
                    if (tempCur.value == x1) {
                        nodeX1 = tempCur;
                    }
                    if (tempCur.value == x2) {
                        nodeX2 = tempCur;
                        break;
                    }
                    if(nodeX1.value == x2){
                        nodeX2 = nodeX1;
                        break;
                    }
                    tempCur = tempCur.next;
                }

                tempCur = tail.pre;
                while (true) {
                    if (tempCur.value == x4) {
                        nodeX4 = tempCur;
                    }
                    if (tempCur.value == x3) {
                        nodeX3 = tempCur;
                        break;
                    }
                    if(nodeX4.value == x3) {
                        nodeX3 = nodeX4;
                        break;
                    }
                    tempCur = tempCur.pre;
                }

                boolean spacialFlag = false;
                Node X1pre = nodeX1.pre;
                Node X2next = nodeX2.next;
                Node X3pre = nodeX3.pre;
                Node X4next = nodeX4.next;
                if(nodeX2.next == nodeX3) spacialFlag = true;

                X1pre.next = nodeX3;
                nodeX3.pre = X1pre;
                X4next.pre = nodeX2;
                nodeX2.next = X4next;

                if (spacialFlag) {
                    nodeX4.next = nodeX1;
                    nodeX1.pre = nodeX4;
                } else {
                    nodeX4.next = X2next;
                    X2next.pre = nodeX4;
                    nodeX1.pre = X3pre;
                    X3pre.next = nodeX1;
                }
            }
            PrintLink(head, tail, out);
        }
        out.close();
    }

    static public void PrintLink(Node head, Node tail, QWriter out) {
        Node cur = head.next;//false
        while (cur != tail) {
            System.out.print(cur.value + " ");
            cur = cur.next;
        }
        System.out.println();
    }
}

class Node {
    int value;
    Node next;
    Node pre;

    public Node(int value) {
        this.value = value;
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