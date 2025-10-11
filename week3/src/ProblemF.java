import java.io.*;
import java.util.*;

public class ProblemF {
    public static void main(String[] args) {
        QReader in = new QReader();
        QWriter out = new QWriter();

        int n = in.nextInt();
        int HightNum = in.nextInt();
        int StrengthNum = in.nextInt();
        long[][] planets = new long[n][2];
        long StrengthSum = 0;
        for (int i = 0; i < n; i++) {
            planets[i][0] = in.nextInt();
            planets[i][1] = in.nextInt();
        }

        if (StrengthNum == 0) {
            for (int i = 0; i < n; i++) {
                StrengthSum += planets[i][1];
            }
            out.println(StrengthSum);
            out.close();
            return;
        }

        long[][] chaMax = new long[n][2];
        long[] Max = new long[2];
        long many2 = (long) Math.pow(2, HightNum);
        long[][] cha = new long[n][2];

        for (int i = 0; i < n; i++) {
            cha[i][0] = planets[i][1] - planets[i][0];
            cha[i][1] = i;
        }
        long[][] tempCha = Arrays.copyOfRange(cha, 0, n);
        Sort(tempCha, 0, tempCha.length - 1);
        long[] AllCha = new long[n + 1];
        AllCha[0] = 0;
        for(int i = 1; i <= n; i++){
            AllCha[i] += AllCha[i - 1] - tempCha[i - 1][0];
        }

        for(int i = 0; i < n; i++){

            chaMax[i][0] = planets[i][0] * many2 - planets[i][1];
            chaMax[i][1] = i;
        }

        Max = chaMax[0];
        for (int i = 0; i < n; i++) {
            if (Max[0] < chaMax[i][0]) {
                Max = chaMax[i];
            }
        }

        if (planets[(int) Max[1]][1] < planets[(int) Max[1]][0] * many2 && HightNum != 0) {
            planets[(int) Max[1]][1] = planets[(int) Max[1]][0] * many2;
            planets[(int) Max[1]][0] = 0;
            StrengthNum--;
            cha[(int) Max[1]][0] = Integer.MAX_VALUE;
        }

        long[][] SortedCha = Sort(cha, 0, cha.length - 1);
        for (int i = 0; i < StrengthNum && i < n - 1; i++) {
            if (planets[(int) SortedCha[i][1]][0] > planets[(int) SortedCha[i][1]][1]) {
                planets[(int) SortedCha[i][1]][1] = planets[(int) SortedCha[i][1]][0];
            }
        }

        for (int i = 0; i < n; i++) {
            StrengthSum += planets[i][1];
        }
        out.println(StrengthSum);
        out.close();
    }

    static long[][] Sort(long[][] arr, int l, int r) {
        if (l >= r) return arr;

        int mid = (l + r) / 2;
        Sort(arr, l, mid);
        Sort(arr, mid + 1, r);

        return merge(arr, l, mid, r);
    }


    static long[][] merge(long[][] arr, int l, int mid, int r) {
        int n1 = mid - l + 1;
        int n2 = r - mid;
        long[][] left = new long[n1][2];
        long[][] right = new long[n2][2];
        for (int i = 0; i < n1; i++) left[i] = arr[l + i];
        for (int j = 0; j < n2; j++) right[j] = arr[mid + 1 + j];

        int i = 0, j = 0, k = l;

        while (i < n1 && j < n2) {
            if (left[i][0] <= right[j][0]) {
                arr[k++] = left[i++];
            } else {
                arr[k++] = right[j++];
            }
        }
        while (i < n1) arr[k++] = left[i++];
        while (j < n2) arr[k++] = right[j++];

        return arr;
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