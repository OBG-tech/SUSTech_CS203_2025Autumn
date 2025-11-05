import java.io.*;
import java.util.StringTokenizer;

public class ProblemE {
    public static void main(String[] args) {
        QReader in = new QReader();
        QWriter out = new QWriter();
        Node[] AllNodes = new Node[2000001];


        int t = in.nextInt();
        int count = 0;
        int a1 = 0;
        while (a1 != -1) {
            a1 = in.nextInt();
            Node temp = new Node(a1, count);
            AllNodes[count++] = temp;
        }
        int length = count;
        count = 0;
        int[] maxs = new int[length - t];//store max number

        Node head = new Node((int) 2e9, -1);
        Node tail = AllNodes[length - 1];
        head.next = tail;
        tail.pre = head;
        Node cur = tail;

        //first time
        for (; count < t; count++) {
            if (AllNodes[count].value <= tail.pre.value) {
                AllNodes[count].pre = cur.pre;
                cur.pre.next = AllNodes[count];
                AllNodes[count].next = cur;
                cur.pre = AllNodes[count];
            } else {
                cur.pre.pre.next = AllNodes[count];
                cur.pre = AllNodes[count];
            }
        }
        maxs[0] = head.next.value;

        for (int i = 1; i < length - t; i++) {
            if(AllNodes[count].index - head.next.index >= t){
                head.next.next.pre = head;
                head.next = head.next.next;
            }
            if (AllNodes[count].value <= tail.pre.value) {
                AllNodes[count].pre = cur.pre;
                cur.pre.next = AllNodes[count];
                AllNodes[count].next = cur;
                cur.pre = AllNodes[count];
            } else {
                cur.pre.pre.next = AllNodes[count];//可以是null
                cur.pre = AllNodes[count];
            }
            maxs[i] = head.next.value;
            count++;
        }
        for (int i = 0; i < length - t; i++) {
            out.print(maxs[i] + " ");
        }

//        PrintNode(head, tail, out);
        out.close();
    }

    static void PrintNode(Node head, Node tail, QWriter out) {
        Node cur = head.next;
        while (cur != tail) {
            System.out.print(cur.value + " ");
            cur = cur.next;
        }
        System.out.println("");
    }
}

class Node {
    int value;
    int index;
    Node pre;
    Node next;

    public Node(int value, int index) {
        this.value = value;
        this.index = index;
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