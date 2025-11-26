//import java.io.*;
//import java.util.StringTokenizer;
//
////root=i
////left=i*2
////right=2*i+1
//public class ProblemB {
//    public static void main(String[] args) {
//        QReader in = new QReader();
//        QWriter out = new QWriter();
//
//        int n = in.nextInt();
//        int[] heap =  new int[n+1];
//        int size = 0;
//
//        for(int i = 1; i <= n; i++){
//            heap[++size] = in.nextInt();
//            int cur = size;
//            int count = 0;
//            while (cur > 1) {
//                if(heap[cur]>heap[cur/2]){
//                    int temp = heap[cur];
//                    heap[cur] = heap[cur/2];
//                    heap[cur/2] = temp;
//                    cur = cur/2;
//                    count++;
//                }else{
//                    break;
//                }
//            }
//            System.out.print(count + " ");
//        }
//    }
//
////    static void insert(int[] heap, int size, int value) {
////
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
//
