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
//        int[] score = new int[100000 + 1];
////        int result = 0;
//        int top = 1;
//        for (int i = 0; i < msg.length; i++) {
//            int thismsg = 0;
//            switch (msg[i]) {
//                case '(':
//                    thismsg = 1;
//                    break;
//                case ')':
//                    thismsg = -1;
//                    break;
//                default:
//                    thismsg = 0;
//                    break;
//            }
//            if (top == 0 || thismsg > 0) {
//                top++;
//            } else if (thismsg == -1) {
//                if (score[top - 1] == 0) {
//                    top--;
//                    score[top - 1] += 1;
//                } else if (score[top - 1] != 0) {
//                    top--;
//                    score[top - 1] += score[top] * 2;
//                    score[top] = 0;
//                }
//            }
//            score[top - 1] %= 514329;
//        }
//        out.println(score[0]);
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
