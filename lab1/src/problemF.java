import java.io.*;
import java.util.StringTokenizer;

public class problemF {
    public static void main(String[] args) {
        QReader in = new QReader();
        QWriter out = new QWriter();

        long[] Neko = new long[2];
        long[] Eve = new long[2];
        int Sequence;
        String S;
        for (int i = 0; i < 2; i++) {
            Eve[i] = in.nextInt();
        }
        for (int i = 0; i < 2; i++) {
            Neko[i] = in.nextInt();
        }
        Sequence = in.nextInt();
        S = in.next();
        char arr[] = S.toCharArray();

        Neko[0] -= Eve[0];
        Neko[1] -= Eve[1];
        long process = ProcessMsg(Neko, Sequence, arr);
        out.print(process);
        out.close();
    }

    static long ProcessMsg(long[] Neko, int Sequence, char[] S) {
        long[] initNeko = new long[2];
        for (int i = 0; i < 2; i++) {
            initNeko[i] = Neko[i];
        }
        int[][] direction = new int[S.length][2];
        int[] periodDirection = new int[2];
        for (int i = 0; i < S.length; i++) {
            if (S[i] == 'U') {
                direction[i][0] = 0;
                direction[i][1] = 1;
            } else if (S[i] == 'D') {
                direction[i][0] = 0;
                direction[i][1] = -1;
            } else if (S[i] == 'L') {
                direction[i][0] = -1;
                direction[i][1] = 0;
            } else if (S[i] == 'R') {
                direction[i][0] = 1;
                direction[i][1] = 0;
            }

            periodDirection[0] += direction[i][0];
            periodDirection[1] += direction[i][1];
        }

        long right = Long.MAX_VALUE - Integer.MAX_VALUE;
        return FindMid(Neko, initNeko, periodDirection, direction, 1, right, Sequence);
    }

    static long FindMid(long[] Neko, long[] initNeko, int[] periodDirection, int[][] direction, long left, long right,
                        int Sequence) {
        Neko[0] = initNeko[0];
        Neko[1] = initNeko[1];
        if(!isCatch(right, Neko, periodDirection, Sequence, direction)) return -1;
        while (left < right) {
            Neko[0] = initNeko[0];
            Neko[1] = initNeko[1];

            long mid = left + (right - left) / 2;
            long beishu = mid / Sequence;
            long yushu = (mid % Sequence);

            Neko[0] += beishu * periodDirection[0];
            Neko[1] += beishu * periodDirection[1];

            for (int i = 0; i < yushu; i++) {
                Neko[0] += direction[i][0];
                Neko[1] += direction[i][1];
            }
            if (Math.abs(Neko[0]) + Math.abs(Neko[1]) <= mid) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }

    static boolean isCatch(long right, long[] Neko, int[] periodDirection, int Sequence, int[][] direction) {
        long beishu = right / Sequence;
        long yushu = (right % Sequence);

        Neko[0] += beishu * periodDirection[0];
        Neko[1] += beishu * periodDirection[1];

        for (int i = 0; i < yushu; i++) {
            Neko[0] += direction[i][0];
            Neko[1] += direction[i][1];
        }

        if (Math.abs(Neko[0]) + Math.abs(Neko[1]) <= right) {
            return true;
        } else {
            return false;
        }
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
