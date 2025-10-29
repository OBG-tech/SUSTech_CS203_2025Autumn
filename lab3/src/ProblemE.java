//import java.io.*;
//import java.util.Arrays;
//import java.util.StringTokenizer;
//
//class ProblemE {
//    public static void main(String[] args) {
//        QReader in = new QReader();
//        QWriter out = new QWriter();
//
//        int n = in.nextInt();
//        int[] arr = new int[n];
//        for (int i = 0; i < n; i++) {
//            arr[i] = in.nextInt();
//        }
//
//        int[] SortedArr = Sort(arr);
//        int[] output = new int[n - 1];
//
//        Node head = new Node((int) -2e9);
//        Node tail = new Node((int) -2e9);
//        Node[] AllNodes = new Node[n];
//        Node cur = head;
//        head.next = tail;
//        tail.pre = head;
//        for (int j = 0; j < n; j++) {
//            Node temp = new Node(SortedArr[j]);
//            temp.pre = tail.pre;
//            tail.pre.next = temp;
//            temp.next = tail;
//            tail.pre = temp;
//            AllNodes[j] = temp;
//        }
//
//        for (int i = 0; i < n - 1; i++) {
//            cur = AllNodes[SearchLeft(AllNodes, arr[i])];
//            while(cur.flag){
//                cur = cur.next;
//            }
//
//            Node minNode = null;
//            if (Math.abs(cur.value - cur.next.value) > Math.abs(cur.value - cur.pre.value)) {
//                minNode = cur.pre;
//            } else {
//                minNode = cur.next;
//            }
//            output[i] = Math.abs(minNode.value - cur.value);
//            cur.pre.next = cur.next;
//            cur.next.pre = cur.pre;
//            cur.flag = true;
//        }
//
//        for (int i = 0; i < n - 1; i++) {
//            out.print(output[i] + " ");
//        }
//        out.close();
//    }
//
//    public static int SearchLeft(Node[] arr, int target) {
//        int l = 0;
//        int r = arr.length;
//        while (l < r) {
//            int mid = (l + r) / 2;
//            if (arr[mid].value < target) {
//                l = mid + 1;
//            } else {
//                r = mid;
//            }
//        }
//        return l;
//    }
//
//    static int[] Sort(int[] arr) {
//        if (arr.length == 1) return arr;
//
//        int mid = arr.length / 2;
//        int[] left = Arrays.copyOfRange(arr, 0, mid);
//        int[] right = Arrays.copyOfRange(arr, mid, arr.length);
//
//        return merge(Sort(left), Sort(right));
//    }
//
//    static int[] merge(int[] arr1, int[] arr2) {
//        int n = arr1.length;
//        int m = arr2.length;
//        int[] sortedArr = new int[n + m];
//        int j = 0;//arr1
//        int k = 0;//arr2
//        for (int i = 0; i < m + n; i++) {
//            if (j == n) {
//                sortedArr[i] = arr2[k];
//                k++;
//                continue;
//            } else if (k == m) {
//                sortedArr[i] = arr1[j];
//                j++;
//                continue;
//            }
//            if (arr1[j] > arr2[k]) {
//                sortedArr[i] = arr2[k];
//                k++;
//            } else {
//                sortedArr[i] = arr1[j];
//                j++;
//            }
//        }
//        return sortedArr;
//    }
//}
//
//class Node {
//    int value;
//    Node pre;
//    Node next;
//    boolean flag;
//
//    public Node(int value) {
//        this.value = value;
//        flag = false;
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