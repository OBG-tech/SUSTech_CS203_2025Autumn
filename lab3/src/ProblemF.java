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
//            System.out.println(n);
            Node head = new Node((int) -2e9);
            Node tail = new Node((int) 2e9);
            head.next = tail;
            tail.pre = head;
            Node cur = tail;

            Node[][] SepcNodes = new Node[n][2];//0:left 1:right
            Node[] compareNodes = new Node[n];

            for (int i = 0; i < n; i++) {
                Node temp = new Node(in.nextInt());
                temp.pre = cur.pre;
                cur.pre.next = temp;
                temp.next = cur;
                cur.pre = temp;
            }
//            PrintNode(head, tail, out);

            int index = 0;
            int count = 0;
            cur = head.next;

            for (int i = 0; i < n; i++) {
                if (cur.value > cur.next.value) {
                    if (!cur.tailFlag) {
                        SepcNodes[index][0] = cur;
                    }
                    cur.next.tailFlag = true;
                } else if (cur.tailFlag) {
                    SepcNodes[index++][1] = cur;
                }
                cur = cur.next;
            }
            for (int i = 0; i < index; i++) {
                Node left = SepcNodes[i][0];
                Node right = SepcNodes[i][1];
                boolean isRightEmpty = false;
                boolean isLeftEmpty = false;
                if(i + 1 < index && right.next == SepcNodes[i + 1][0]){
                    isRightEmpty = true;
                }
                if(i > 0 && left.next == SepcNodes[i - 1][0]){
                    isLeftEmpty = true;
                }

                left.pre.next = right.next;
                right.next.pre = left.pre;

                if (!left.pre.isPicked && !isLeftEmpty) {
                    compareNodes[count++] = left.pre;
                    left.pre.isPicked = true;
                }
                if(!right.next.isPicked && !isRightEmpty && right.next != tail){
                    compareNodes[count++] = right.next;
                    right.next.isPicked = true;
                }
            }
//            PrintNode(head, tail, out);
            index = count;//12 34 52 23 62 63 51 55 53 53 57
            for(int i = 0; i < index; i++){
                compareNodes[i].isPicked = false;
            }
            while(index > 0){
                count = 0;
                for(int i = 0; i < index; i++){
                    cur = compareNodes[i];
                    if (cur.value > cur.next.value) {
                        if (!cur.tailFlag) {
                            SepcNodes[count][0] = cur;
                        }
                        cur.next.tailFlag = true;
                    } else if (cur.tailFlag) {
                        SepcNodes[count++][1] = cur;
                    }
                }

                index = 0;
                for (int i = 0; i < count; i++) {
                    Node left = SepcNodes[i][0];
                    Node right = SepcNodes[i][1];
                    boolean isRightEmpty = false;
                    boolean isLeftEmpty = false;
                    if(i + 1 < count && right.next == SepcNodes[i + 1][0]){
                        isRightEmpty = true;
                    }
                    if(i > 0 && left.next == SepcNodes[i - 1][0]){
                        isLeftEmpty = true;
                    }

                    left.pre.next = right.next;
                    right.next.pre = left.pre;

                    if (!left.pre.isPicked && !isLeftEmpty) {
                        compareNodes[index++] = left.pre;
                        left.pre.isPicked = true;
                    }
                    if(!right.next.isPicked && !isRightEmpty && right.next != tail){
                        compareNodes[index++] = right.next;
                        right.next.isPicked = true;
                    }
//                    PrintNode(head, tail, out);
                }
                for(int i = 0; i < index; i++){
                    compareNodes[i].isPicked = false;
                }
            }


//            PrintArr(compareNodes);
            PrintNode(head, tail, out);
        }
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

    static void PrintArr(Node[] arr){
        for(Node node : arr){
            if(node != null){
                System.out.print(node.value + " ");
            }
        }
        System.out.println();
    }
}

class Node {
    int value;
    Node pre;
    Node next;
    boolean tailFlag;
    boolean isPicked;

    public Node(int value) {
        this.value = value;
        tailFlag = false;
        isPicked = false;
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