import java.io.*;
import java.util.Arrays;
import java.util.StringTokenizer;

public class ProblemE {
    public static void main(String[] args) {
        QReader in = new QReader();
        QWriter out = new QWriter();
        int[] a = new int[2000001];

        int t = in.nextInt();
        int index = 0;
        int a1 = 0;
        while (a1 != -1) {
            a1 = in.nextInt();
            a[index++] = a1;
        }
        a[index - 1] = 0;
        index--;
        int[] SortedArr = new int[t];
        int[] maxs = new int[index - t + 1];

        for (int i = 0; i < t; i++) {
            SortedArr[i] = a[i];
        }
        SortedArr = Sort(SortedArr);
        Node head = new Node((int) -2e9);
        Node tail = new Node((int) -2e9);
        Node cur = head;
        head.next = tail;
        tail.pre = head;
        for (int j = 0; j < t; j++) {
            Node temp = new Node(SortedArr[j]);
            temp.pre = tail.pre;
            tail.pre.next = temp;
            temp.next = tail;
            tail.pre = temp;
        }
        maxs[0] = tail.pre.value;

        int rear = t+1;//not include
        int front = 1;//include
        for(int i = 0; i < index - t; i++){
            Node temp = new Node(a[rear - 1]);//todo:无法快速定位目标节点

        }
        PrintNode(head, tail, out);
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

    static int[] Sort(int[] arr) {
        if (arr.length == 1) return arr;

        int mid = arr.length / 2;
        int[] left = Arrays.copyOfRange(arr, 0, mid);
        int[] right = Arrays.copyOfRange(arr, mid, arr.length);

        return merge(Sort(left), Sort(right));
    }

    static int[] merge(int[] arr1, int[] arr2) {
        int n = arr1.length;
        int m = arr2.length;
        int[] sortedArr = new int[n + m];
        int j = 0;//arr1
        int k = 0;//arr2
        for (int i = 0; i < m + n; i++) {
            if (j == n) {
                sortedArr[i] = arr2[k];
                k++;
                continue;
            } else if (k == m) {
                sortedArr[i] = arr1[j];
                j++;
                continue;
            }
            if (arr1[j] > arr2[k]) {
                sortedArr[i] = arr2[k];
                k++;
            } else {
                sortedArr[i] = arr1[j];
                j++;
            }
        }
        return sortedArr;
    }

    public static int SearchLeft(Node[] arr, int target) {
        int l = 0;
        int r = arr.length;
        while (l < r) {
            int mid = (l + r) / 2;
            if (arr[mid].value < target) {
                l = mid + 1;
            } else {
                r = mid;
            }
        }
        return l;
    }

    public static Node BinarySearch(Node[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (target == arr[mid].value) {
                return arr[mid];
            }
            if (target > arr[mid].value) {
                low = mid + 1;
            }
            if (target < arr[mid].value) {
                high = mid - 1;
            }

        }
        return null;
    }
}

class Node {
    int value;
    Node pre;
    Node next;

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