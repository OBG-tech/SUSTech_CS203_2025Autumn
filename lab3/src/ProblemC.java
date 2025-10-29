//import java.io.*;
//import java.util.*;
//
//public class ProblemC{
//    public static void main(String[] args) {
//        QReader in = new QReader();
//        QWriter out = new QWriter();
//
//        int T = in.nextInt();
//
//        for (int i = 0; i < T; i++) {
//            int m = in.nextInt();//numbers
//            int n = in.nextInt();//change times
//            Node head = new Node((int) 2e9);
//            Node tail = new Node((int) 2e9);
//            head.next = tail;
//            tail.pre = head;
//            Node[] AllNodes = new Node[m];
//
//            for (int j = 0; j < m; j++) {
//                Node temp = new Node(in.nextInt());
//                temp.pre = tail.pre;
//                tail.pre.next = temp;
//                temp.next = tail;
//                tail.pre = temp;
//                AllNodes[j] = temp;
//            }
//            AllNodes = Sort(AllNodes,0,AllNodes.length - 1);
//
//            for (int j = 0; j < n; j++) {
//                int x1 = in.nextInt();
//                int x2 = in.nextInt();
//                int x3 = in.nextInt();
//                int x4 = in.nextInt();
//
//                Node nodeX1 = BinarySearch(AllNodes, x1);
//                Node nodeX2 = BinarySearch(AllNodes, x2);
//                Node nodeX3 = BinarySearch(AllNodes, x3);
//                Node nodeX4 = BinarySearch(AllNodes, x4);
//
//                boolean spacialFlag = false;
//                Node X1pre = nodeX1.pre;
//                Node X2next = nodeX2.next;
//                Node X3pre = nodeX3.pre;
//                Node X4next = nodeX4.next;
//                if(nodeX2.next == nodeX3) spacialFlag = true;
//
//                X1pre.next = nodeX3;
//                nodeX3.pre = X1pre;
//                X4next.pre = nodeX2;
//                nodeX2.next = X4next;
//
//                if (spacialFlag) {
//                    nodeX4.next = nodeX1;
//                    nodeX1.pre = nodeX4;
//                } else {
//                    nodeX4.next = X2next;
//                    X2next.pre = nodeX4;
//                    nodeX1.pre = X3pre;
//                    X3pre.next = nodeX1;
//                }
//            }
//            PrintLink(head, tail, out);
//        }
//        out.close();
//    }
//
//    static public void PrintLink(Node head, Node tail, QWriter out) {
//        Node cur = head.next;//false
//        while (cur != tail) {
//            System.out.print(cur.value + " ");
//            cur = cur.next;
//        }
//        System.out.println();
//    }
//
//    static Node[] Sort(Node[] arr,int l, int r){
//        if(l >= r) return arr;
//
//        int mid = (l + r) / 2;
//        Sort(arr, l, mid);
//        Sort(arr, mid + 1, r);
//
//        return merge(arr, l, mid, r);
//    }
//
//
//    static Node[] merge(Node[]arr,int l, int mid,int r){
//        int n1 = mid - l + 1;
//        int n2 = r - mid;
//        Node[] left = new Node[n1];
//        Node[] right = new Node[n2];
//        for(int i = 0; i < n1; i++) left[i] = arr[l + i];
//        for(int j = 0; j < n2; j++) right[j] = arr[mid + 1 + j];
//
//        int i = 0, j = 0, k = l;
//
//        while(i < n1 && j < n2){
//            if(left[i].value <= right[j].value){
//                arr[k++] = left[i++];
//            }else{
//                arr[k++] = right[j++];
//            }
//        }
//        while(i < n1) arr[k++] = left[i++];
//        while(j < n2) arr[k++] = right[j++];
//
//        return arr;
//    }
//
//    public static Node BinarySearch(Node[] arr, int target) {
//        int low = 0;
//        int high = arr.length - 1;
//        while (low <= high) {
//            int mid = (low + high) / 2;
//            if (target == arr[mid].value) {
//                return arr[mid];
//            }
//            if (target > arr[mid].value) {
//                low = mid + 1;
//            }
//            if (target < arr[mid].value) {
//                high = mid - 1;
//            }
//
//        }
//        return null;
//    }
//}
//
//class Node {
//    int value;
//    Node next;
//    Node pre;
//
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