//import java.io.*;
//import java.util.*;
//倒着写
//public class problemD {
//    public static void main(String[] args) {
//        QReader in = new QReader();
//        QWriter out = new QWriter();
//
//        int n = in.nextInt();
//        int S = in.nextInt();
//        long[] arr = new long[n];
//        int count = 0;
//        for (int i = 0; i < n; i++) {
//            arr[i] = in.nextLong();
//        }
//
//        for (int i = 0; i < n; i++) {
//            for (int j = i + 1; j < n; j++) {
//                long target = S - (arr[i] + arr[j]);
//                long[] finalArr = Arrays.copyOfRange(arr, j + 1, n);
//                if(BinarySearch(finalArr, target) != -1){
//                    count++;
//                }
//            }
//        }
//        System.out.print(count);
//    }
//
//    public static int BinarySearch(long[] arr, long target) {
//        int low = 0;
//        int high = arr.length - 1;
//        while (low <= high) {
//            int mid = (low + high) / 2;
//            if (target == arr[mid]) {
//                return mid;
//            }
//            if (target > arr[mid]) {
//                low = mid + 1;
//            }
//            if (target < arr[mid]) {
//                high = mid - 1;
//            }
//
//        }
//        return -1;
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
