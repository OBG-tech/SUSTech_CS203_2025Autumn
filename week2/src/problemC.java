//import java.io.*;
//import java.util.*;
//
//public class problemC {
//    public static void main(String[] args) {
//        QReader in = new QReader();
//        QWriter out = new QWriter();
//
//        int N = in.nextInt();
//        int[] arr1 = new int[N];
//        int Q = in.nextInt();
//        for (int i = 0; i < N; i++) {
//            arr1[i] = in.nextInt();
//        }
//
//        int[] prefix = new int[N + 1];
//        for (int i = 1; i <= N; i++) {
//            prefix[i] = i;
//        }
//
//        for (int i = 0; i < Q; i++) {
//            int x = in.nextInt();
//            int y = in.nextInt();
//
//            int leftIndex = SearchRight(arr1, x);
//            int rightIndex = SearchLeft(arr1, y);
//
//            int cnt = prefix[rightIndex] - prefix[leftIndex];
//
//            if (cnt <= 0) {
//                out.println("NO");
//            } else {
//                out.println("YES " + cnt);
//            }
//        }
//        out.close();
//    }
//
//    public static int SearchLeft(int[] arr, int target) {
//        int l = 0;
//        int r = arr.length;
//        while (l < r) {
//            int mid = (l + r) / 2;
//            if (arr[mid] < target) {
//                l = mid + 1;
//            } else {
//                r = mid;
//            }
//        }
//        return l;
//    }
//
//    public static int SearchRight(int[] arr, int target) {
//        int l = 0;
//        int r = arr.length;
//        while (l < r) {
//            int mid = (l + r) / 2;
//            if (arr[mid] <= target) {
//                l = mid + 1;
//            } else {
//                r = mid;
//            }
//        }
//        return l;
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