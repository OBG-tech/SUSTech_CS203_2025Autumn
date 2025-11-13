//import java.io.*;
//import java.util.*;
//
//public class ProblemF {
//    static void main(String[] args) {
//        QReader in = new QReader();
//        QWriter out = new QWriter();
//
//        char[] key = new char[26];
//        for(int i = 0; i < 26; i++){
//            key[i] = in.next().charAt(0);
//        }
//
//        String str = in.nextLine();
//        char[] s = str.toCharArray();
//
//        char[] cipherS = getCiphertext(key,s);
//        char[] spliceText = new char[s.length*2];
//        for(int i = 0; i < s.length;i++){
//            spliceText[i] = s[i];
//        }
//        for(int i = s.length; i < s.length*2;i++){
//            spliceText[i] = cipherS[i - s.length];
//        }
//
//        PrintChar(spliceText);
//
//        int[] next = getNext(spliceText);
//        for(int i = 0; i < next.length; i++){
//            System.out.print(next[i] + " ");
//        }
//        System.out.println();
//        int index = next.length-1;
//        while(next[index] > s.length/2){
//            index = next[index]-1;
//        }
//
//        out.print(s.length - next[index]);// n/2
//        out.close();
//    }
//
//    static void PrintChar(char[] arr){
//        for(int i = 0; i < arr.length; i++){
//            System.out.print(arr[i] + " ");
//        }
//        System.out.println();
//    }
//
//    static int[] getNext(char[] arr){
//        int[] next = new int[arr.length];
//
//        next[0] = 0;
//        int i = 1;
//        int j = 0;
//
//        while (i < arr.length) {
//            if(arr[i]==arr[j]){
//                next[i] = j+1;
//                i++;
//                j++;
//            }else if(j==0){
//                next[i] = 0;
//                i++;
//            }else{
//                j=next[j-1];
//            }
//        }
//        return next;
//    }
//
//    static char[] getCiphertext(char[] key, char[] plaintext) {
//        char[] ciphertext = new char[plaintext.length];
//        for(int i = 0; i < plaintext.length; i++){
//            ciphertext[i] = key[plaintext[i] - 'a'];
//        }
//        return ciphertext;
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
