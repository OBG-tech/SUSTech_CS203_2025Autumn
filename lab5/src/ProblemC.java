//import java.io.*;
//import java.util.StringTokenizer;
//
//public class ProblemC {
//    public static void main(String[] args) {
//        QReader in = new QReader();
//        QWriter out = new QWriter();
//
//        String str = in.next();
//        char[] msg = str.toCharArray();
//        char[] back = new char[msg.length];
//        int len = msg.length;
//        int[][] matrix = new int[len][26];
//        int count = 0;
//
//        for(int i = 0; i < len; i++){
//            matrix[i][msg[i]-'a'] = i + 1;
//        }
//
//        for(int i = 2; i < len; i++){
//            if(msg[i-1] == msg[count]){
//                count++;
//            }else{
//                count = 0;
//            }
//            for(int j = 0; j < 26; j++){
//                if(j != msg[i]-'a'){
//                    matrix[i][j] = matrix[count][j];
//                }
//            }
//        }
//
//        for(int i = 0; i < len; i++){
//            for(int j = 0; j < 26; j++){
//                out.print(matrix[i][j]+" ");
//            }
//            out.println("");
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
