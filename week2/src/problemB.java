import java.io.*;
import java.util.*;

public class problemB {
    public static void main(String[] args) {
//        QReader in = new QReader();
//        QWriter out = new QWriter();
//
//        int n = in.nextInt();
//        int[] arr = new int[n];
//        for (int i = 0; i < n; i++) {
//            arr[i] = in.nextInt();
//        }
//        int T = in.nextInt();
//        boolean[] isYes = new boolean[T];
//        for (int i = 0; i < T; i++) {
//            int l = 0;
//            int r = n - 1;
//            boolean isY = false;
//            int newInt = in.nextInt();
//            while (l <= r) {
//                int mid = l + (r - l) / 2;
//                if (newInt == arr[mid]) {
//                    l = mid;
//                    isY = true;
//                    break;
//                } else if (newInt > arr[mid]) {
//                    l = mid + 1;
//                } else {
//                    r = mid - 1;
//                }
//            }
//            if (isY) {
//                out.println("YES");
//            } else {
//                out.println("NO");
//            }
//        }

//        for(int i = 0; i < T; i++){
//            if(isYes[i]){
//                out.println("YES");
//            } else {
//                out.println("NO");
//            }
//        }
//        out.close();
    }
}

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

