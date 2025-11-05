import java.io.*;
import java.util.StringTokenizer;

public class ProblemF {
    public static void main(String[] args) {
        QReader in = new QReader();
        QWriter out = new QWriter();

        int k = in.nextInt();
        int n = in.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = in.nextInt();
        }

        Node maxHead = new Node((int) 2e9, -1);
        Node maxTail = new Node((int) -2e9, (int) 2e9);
        maxHead.next = maxTail;
        maxTail.pre = maxHead;
        Node minHead = new Node((int) -2e9, -1);
        Node minTail = new Node((int) 2e9, (int) 2e9);
        minHead.next = minTail;
        minTail.pre = minHead;
        Node cur;
        Node temp;

        for (int i = 0; i < n; i++) {


            while (arr[i] > maxTail.pre.value) {//delete smaller ones
                cur = maxTail.pre;
                cur.pre.next = cur.next;
                cur.next.pre = cur.pre;
            }
            //add
            temp = new Node(arr[i], i);
            temp.pre = maxTail.pre;
            maxTail.pre.next = temp;
            temp.next = maxTail;
            maxTail.pre = temp;
            PrintNode(maxHead, maxTail);

            while (arr[i] < minTail.pre.value) {//delete bigger ones
                cur = minTail.pre;
                cur.pre.next = cur.next;
                cur.next.pre = cur.pre;
            }
            //add
            temp = new Node(arr[i], i);
            temp.pre = minTail.pre;
            minTail.pre.next = temp;
            temp.next = minTail;
            minTail.pre = temp;
            PrintNode(minHead, minTail);

            System.out.println();
        }
    }
    static void PrintNode (Node head, Node tail){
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
    Node next;
    Node pre;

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