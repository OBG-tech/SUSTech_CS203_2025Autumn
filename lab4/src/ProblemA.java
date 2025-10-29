//import java.io.*;
//import java.util.StringTokenizer;
//
//public class ProblemA {
//    public static void main(String[] args) {
//        QReader in = new QReader();
//        QWriter out = new QWriter();
//
//        int t = in.nextInt();
//        for(int i = 0; i < t; i++) {
//            int n = in.nextInt();
//            String str = in.next();
//            int[] stack = new int[n];
//            int top = 0;
//            if(n % 2 == 1) {
//                out.println("NO");
//                continue;
//            }
//
//            char[] msg = str.toCharArray();
//            for(int j = 0; j < n; j++) {
//                int thismsg = 0;
//                switch (msg[j]) {
//                    case '(' : thismsg=1;break;
//                    case ')' : thismsg=-1;break;
//                    case '[' : thismsg=2;break;
//                    case ']' : thismsg=-2;break;
//                    case '{' : thismsg=3;break;
//                    case '}' : thismsg=-3;break;
//                    default : thismsg=0;break;
//                };
//                if(top == 0 || thismsg > 0) {
//                    stack[top++] = thismsg;
//                } else if(thismsg < 0){
//                    if(stack[top - 1] == -thismsg) {
//                        top--;
//                    }
//                }
//            }
//            if(top == 0){
//                out.println("YES");
//            } else {
//                out.println("NO");
//            }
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
