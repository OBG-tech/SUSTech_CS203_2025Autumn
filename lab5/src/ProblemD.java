<<<<<<< HEAD
=======
<<<<<<< HEAD
>>>>>>> d5ae9d0ca6752018e304cb7fc7d8a52c5978bba2
//import java.io.*;
//import java.util.StringTokenizer;
//
//public class ProblemD {
//    public static void main(String[] args) {
//        QReader in = new QReader();
//        QWriter out = new QWriter();
//
//        int n = in.nextInt();
//        for (int i = 0; i < n; i++) {
//            String str = in.nextLine();
//            char[] msg = str.toCharArray();
//            int[] next = getNext(msg);
//            int m = msg.length;
//            if (m % (m - next[m - 1]) == 0 && next[m - 1] != 0) {
//                out.println(0);
//            } else {
//                int a = m/(m - next[m - 1]);
//                int b = (a+1) * (m - next[m - 1]);
//                out.println(b - m);
//            }
//
//        }
//        out.close();
//    }
//
//    static int[] getNext(char[] arr) {
//        int[] next = new int[arr.length];
//
//        next[0] = 0;
//        int i = 1;
//        int j = 0;
//
//        while (i < arr.length) {
//            if (arr[i] == arr[j]) {
//                next[i] = j + 1;
//                i++;
//                j++;
//            } else if (j == 0) {
//                next[i] = 0;
//                i++;
//            } else {
//                j = next[j - 1];
//            }
//        }
//        return next;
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
<<<<<<< HEAD
=======
=======
import java.io.*;
import java.util.StringTokenizer;

public class ProblemD {
    public static void main(String[] args) {
        QReader in = new QReader();
        QWriter out = new QWriter();

        int n = in.nextInt();
        for (int i = 0; i < n; i++) {
            String str = in.nextLine();
            char[] msg = str.toCharArray();
            int[] next = getNext(msg);
            int m = msg.length;
            if (m % (m - next[m - 1]) == 0 && next[m - 1] != 0) {
                out.println(0);
            } else {
                int a = m/(m - next[m - 1]);
                int b = (a+1) * (m - next[m - 1]);
                out.println(b - m);
            }

        }
        out.close();
    }

    static int[] getNext(char[] arr) {
        int[] next = new int[arr.length];

        next[0] = 0;
        int i = 1;
        int j = 0;

        while (i < arr.length) {
            if (arr[i] == arr[j]) {
                next[i] = j + 1;
                i++;
                j++;
            } else if (j == 0) {
                next[i] = 0;
                i++;
            } else {
                j = next[j - 1];
            }
        }
        return next;
    }
}

class QReader {
    private BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    private StringTokenizer tokenizer = new StringTokenizer("");

    private String innerNextLine() {
        try {
            return reader.readLine();
        } catch (IOException e) {
            return null;
        }
    }

    public boolean hasNext() {
        while (!tokenizer.hasMoreTokens()) {
            String nextLine = innerNextLine();
            if (nextLine == null) {
                return false;
            }
            tokenizer = new StringTokenizer(nextLine);
        }
        return true;
    }

    public String nextLine() {
        tokenizer = new StringTokenizer("");
        return innerNextLine();
    }

    public String next() {
        hasNext();
        return tokenizer.nextToken();
    }

    public int nextInt() {
        return Integer.parseInt(next());
    }

    public long nextLong() {
        return Long.parseLong(next());
    }
}

class QWriter implements Closeable {
    private BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

    public void print(Object object) {
        try {
            writer.write(object.toString());
        } catch (IOException e) {
            return;
        }
    }

    public void println(Object object) {
        try {
            writer.write(object.toString());
            writer.write("\n");
        } catch (IOException e) {
            return;
        }
    }

    @Override
    public void close() {
        try {
            writer.close();
        } catch (IOException e) {
            return;
        }
    }
}
>>>>>>> 8ac34fb3379fc0452c59581b3d7f16c3e23ff5bf
>>>>>>> d5ae9d0ca6752018e304cb7fc7d8a52c5978bba2
