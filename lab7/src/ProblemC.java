//import java.io.*;
//import java.util.Arrays;
//import java.util.StringTokenizer;
//
////A排序，B排序
////小顶堆存放
//public class ProblemC {
//    public static void main(String[] args) {
//        QReader in = new QReader();
//        QWriter out = new QWriter();
//
//        int m = in.nextInt();
//        int n = in.nextInt();
//        int k = in.nextInt();
//
//        int[] A = new int[m];
//        int[] B = new int[n];
//        for (int i = 0; i < m; i++) {
//            A[i] = in.nextInt();
//        }
//        for (int i = 0; i < n; i++) {
//            B[i] = in.nextInt();
//        }
//        A = Sort(A);
//        B = Sort(B);
//    }
//
//    static void Insert(int[] heap, int[] size, int value) {
//        heap[++size[0]] = value;
//        int cur = size[0];
//        while (cur > 1) {
//            if (heap[cur] > heap[cur / 2]) {
//                int temp = heap[cur];
//                heap[cur] = heap[cur / 2];
//                heap[cur / 2] = temp;
//                cur = cur / 2;
//            } else {
//                break;
//            }
//        }
//    }
//
//    static void delete(int[] heap, int[] size){
//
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
