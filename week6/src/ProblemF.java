import java.io.*;
import java.util.StringTokenizer;

public class ProblemF {
    public static void main(String[] args) {
        QReader in = new QReader();
        QWriter out = new QWriter();

        int T = in.nextInt();
        for (int t = 0; t < T; t++) {//dan xiang lie biao
            int n = in.nextInt();
            Node head = new Node((int) 2e9);
            Node tail = new Node((int) 2e9);
            head.next = tail;
            tail.pre = head;
            Node cur = tail;
            Node SpecNodes[] = new Node[n];

            for (int i = 0; i < n; i++) {
                Node temp = new Node(in.nextInt());
                temp.pre = cur.pre;
                cur.pre.next = temp;
                temp.next = cur;
                cur.pre = temp;
            }

            int index = 0;
            cur = head.next;
            while (cur != tail) {
                if (cur.value > cur.next.value) {
                    if (!cur.tailFlag) {
                        SpecNodes[index] = cur.pre;
                        index++;
                    }
                    cur.pre.next = cur.next;
                    cur.next.pre = cur.pre;
                    cur.next.tailFlag = true;
                } else if (cur.tailFlag) {
                    cur.pre.next = cur.next;
                    cur.next.pre = cur.pre;
                    SpecNodes[index] = cur.next;
                    index++;
                }
                cur = cur.next;
            }
            index = 0;
            int count;
            do {
                count = 0;
                index = 0;
                Node[] tempSpecNodes = new Node[n];
                while(SpecNodes[index] != null){
                    if(SpecNodes[index].next == null){
                        break;
                    }
                    cur = SpecNodes[index];
                    if (cur.value > cur.next.value) {
                        if (!cur.tailFlag) {
                            tempSpecNodes[count] = cur.pre;
                            count++;
                        }
                        cur.pre.next = cur.next;
                        cur.next.pre = cur.pre;
                        cur.next.tailFlag = true;
                    } else if (cur.tailFlag) {
                        cur.pre.next = cur.next;
                        cur.next.pre = cur.pre;
                        tempSpecNodes[count] = cur.next;
                        count++;
                    }
                    index++;
                }
                SpecNodes = tempSpecNodes;
            } while (count != 0);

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