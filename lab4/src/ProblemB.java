//import java.io.*;
//import java.util.StringTokenizer;
//
//public class ProblemB {
//    public static void main(String[] args) {
//        QReader in = new QReader();
//        QWriter out = new QWriter();
//
//        int n = in.nextInt();
//        int p = in.nextInt();
//        int q = in.nextInt();
////        int[] hasBuy = new int[100000 + 1];
//        int[] times = new int[n + 1];
//        int[] queue1 = new int[p];
//        int[] queue2 = new int[q];
//        int front1 = 0;
//        int front2 = 0;
//        for (int i = 0; i < p; i++) {
//            queue1[i] = in.nextInt();
//        }
//        for (int i = 0; i < q; i++) {
//            queue2[i] = in.nextInt();
//        }
//        for (int time = 1; time < Math.max(q, p); time++) {
//            int index = 0;
//            if(front1 < p){
//                while(front1 < p && times[queue1[front1]] != 0){
//                    front1++;
//                }
//                if(front1 < p){
//                    times[queue1[front1]] = time;
//                    index = queue1[front1];
//                    front1++;
//                }
//            }
//
//
//            if(front2 < q){
//                while( front2 < q&& times[queue2[front2]] != 0 && queue2[front2] != index){
//                    front2++;
//                }
//                if(front2 < q){
//                    times[queue2[front2]] = time;
//                    front2++;
//                }
//            }
//        }
//        for (int i = 1; i < n + 1; i++) {
//            out.print(times[i]+" ");
//        }
//        out.close();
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
