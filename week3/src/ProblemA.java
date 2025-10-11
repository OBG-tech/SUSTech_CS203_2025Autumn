//import java.util.*;
//import java.io.*;
//
//public class ProblemA {
//    public static void main(String[] args) {
//        QReader in = new QReader();
//        QWriter out = new QWriter();
//
//        int T = in.nextInt();
//        for (int t = 0; t < T; t++) {
//            int n = in.nextInt();
//            int m = in.nextInt();
//            int[] arr1 = new int[n];
//            int[] arr2 = new int[m];
//            for (int i = 0; i < n; i++) {
//                arr1[i] = in.nextInt();
//            }
//            for (int i = 0; i < m; i++) {
//                arr2[i] = in.nextInt();
//            }
//            int[] sortedArr = new int[n + m];
//            int j = 0;//arr1
//            int k = 0;//arr2
//            for(int i = 0; i < m + n; i++) {
//                if(j == n){
//                    sortedArr[i] = arr2[k];
//                    k++;
//                    continue;
//                }else if(k == m){
//                    sortedArr[i] = arr1[j];
//                    j++;
//                    continue;
//                }
//                if(arr1[j] > arr2[k]){
//                    sortedArr[i] = arr2[k];
//                    k++;
//                }else{
//                    sortedArr[i] = arr1[j];
//                    j++;
//                }
//            }
//
//            for(int i = 0; i < m + n; i++) {
//                out.print(sortedArr[i] + " ");
//            }
//            out.println("");
//        }
//        out.close();
//    }
//}
//
////class QReader {
////    private BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
////    private StringTokenizer tokenizer = new StringTokenizer("");
////
////    private String innerNextLine() {
////        try {
////            return reader.readLine();
////        } catch (IOException e) {
////            return null;
////        }
////    }
////
////    public boolean hasNext() {
////        while (!tokenizer.hasMoreTokens()) {
////            String nextLine = innerNextLine();
////            if (nextLine == null) {
////                return false;
////            }
////            tokenizer = new StringTokenizer(nextLine);
////        }
////        return true;
////    }
////
////    public String nextLine() {
////        tokenizer = new StringTokenizer("");
////        return innerNextLine();
////    }
////
////    public String next() {
////        hasNext();
////        return tokenizer.nextToken();
////    }
////
////    public int nextInt() {
////        return Integer.parseInt(next());
////    }
////
////    public long nextLong() {
////        return Long.parseLong(next());
////    }
////}
////
////class QWriter implements Closeable {
////    private BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));
////
////    public void print(Object object) {
////        try {
////            writer.write(object.toString());
////        } catch (IOException e) {
////            return;
////        }
////    }
////
////    public void println(Object object) {
////        try {
////            writer.write(object.toString());
////            writer.write("\n");
////        } catch (IOException e) {
////            return;
////        }
////    }
////
////    @Override
////    public void close() {
////        try {
////            writer.close();
////        } catch (IOException e) {
////            return;
////        }
////    }
////}
