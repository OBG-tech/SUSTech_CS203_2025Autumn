//import java.lang.reflect.Array;
//import java.util.*;
//import java.io.*;
//public class ProblemB {
//    public static void main(String[] args) {
//        QReader in = new QReader();
//        QWriter out = new QWriter();
//
//        int n = in.nextInt();
//        int[] arr = new int[n];
//        for(int i = 0; i < n; i++) {
//           arr[i] = in.nextInt();
//        }
//        int[] SortedArr = Sort(arr);
//
//        if(n % 2 == 0) {
//            out.println(((long)SortedArr[n / 2 - 1] + (long)SortedArr[n / 2]));
//        } else {
//            out.println((long)SortedArr[n / 2] * 2);
//        }
//        out.close();
//    }
//
//    static void quickSort(int[] arr, int start, int end) {
//        if(start >= end){
//            return;
//        }
//        int left = start;
//        int right = end;
//        int base = arr[start];
//
//        while(left < right) {
//            while(left < right && arr[right] >= base) {
//                right--;
//            }
//            arr[left] = arr[right];
//
//            while(left < right && arr[left] <= base) {
//                left++;
//            }
//            arr[right] = arr[left];
//        }
//        arr[left] = base;
//
//        quickSort(arr, start, left - 1);
//        quickSort(arr, left + 1, end);
//    }
//
//    static int[] Sort(int[] arr){
//        if(arr.length == 1) return arr;
//
//        int mid = arr.length / 2;
//        int[] left = Arrays.copyOfRange(arr, 0, mid);
//        int[] right = Arrays.copyOfRange(arr, mid, arr.length);
//
//        return merge(Sort(left), Sort(right));
//    }
//
//    static int[] merge(int[] arr1, int[] arr2){
//        int n = arr1.length;
//        int m = arr2.length;
//        int[] sortedArr = new int[n + m];
//        int j = 0;//arr1
//        int k = 0;//arr2
//        for(int i = 0; i < m + n; i++) {
//            if(j == n){
//                sortedArr[i] = arr2[k];
//                k++;
//                continue;
//            }else if(k == m){
//                sortedArr[i] = arr1[j];
//                j++;
//                continue;
//            }
//            if(arr1[j] > arr2[k]){
//                sortedArr[i] = arr2[k];
//                k++;
//            }else{
//                sortedArr[i] = arr1[j];
//                j++;
//            }
//        }
//        return sortedArr;
//    }
//
////    static int[] copyOfRange(int[] arr, int from, int to) {
////        int[] result = new int[to - from];
////        for (int i = from; i < to; i++) {
////            result[i - from] = arr[i];
////        }
////        return result;
////    }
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
