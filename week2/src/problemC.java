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
//        for(int i = 0; i < N; i++){
//            arr1[i] = in.nextInt();
//        }
//        for(int i = 0; i < Q; i++){
//            int x = in.nextInt();
//            int y = in.nextInt();
//            Query query = new Query(x, y, arr1);
//            int outprint = query.print();
//            if(outprint <= 0){
//                out.println("NO");
//            } else {
//                out.println("YES " + outprint);
//            }
//        }
//        out.close();
//    }
//}
//
//class Query{
//    int left;
//    int right;
//    int[] arr;
//    int rightIndex;
//    int leftIndex;
//    Query(int x, int y, int[] arr){
//        this.left = x;
//        this.right = y;
//        this.arr = arr;
//    }
//
//    public int print(){
//        leftIndex = SearchLeft(left, arr);
//        rightIndex = SearchRight(right, arr);
//
////        System.out.println(leftIndex);
////        System.out.println(rightIndex);
//
//        return rightIndex - leftIndex - 1;
//    }
//
//    public static int SearchLeft(int target, int[] arr){
//        int l = 0;
//        int r = arr.length - 1;
//        while(l <= r){
//            if(target < arr[l]){
//                return l - 1;
//            }
//
//            int mid = l + (r - l) / 2;
//            if(arr[mid] == target){
//                l = mid;
//                break;
//            }else if(arr[mid] < target){
//                l = mid + 1;
//            }else{
//                r = mid - 1;
//            }
//        }
//        if(target != arr[l]){
//            l -= 1;
//        }else {
//            l = findMax(arr, l);
//        }
//        return l;
//    }
//
//    public static int findMax(int[] arr, int l){
//        if(l == arr.length - 1){
//            return l;
//        }
//        if(arr[l + 1] != arr[l]){
//            return l;
//        } else {
//            l++;
//            l= findMax(arr, l);
//        }
//        return l;
//    }
//
//    public static int SearchRight(int target, int[] arr){
//        int l = 0;
//        int r = arr.length - 1;
//        while(l <= r){
//            if (target > arr[r])
//            {
//                return r + 1;
//            }
//
//            int mid = l + (r - l) / 2;
//            if(arr[mid] == target){
//                r = mid;
//                break;
//            }else if(arr[mid] < target){
//                l = mid + 1;
//            }else{
//                r = mid - 1;
//            }
//
//        }
//        if(target !=  arr[r]){
//            r += 1;
//        }else{
//            r = findMin(arr, r);
//        }
//        return r;
//    }
//
//    public static int findMin(int[] arr, int r){
//        if(r == 0){
//            return 0;
//        }
//        if(arr[r - 1] != arr[r]){
//            return r;
//        } else {
//            r--;
//            r = findMin(arr, r);
//        }
//        return r;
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
