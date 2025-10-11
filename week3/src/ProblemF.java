import java.io.*;
import java.util.StringTokenizer;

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

        long many2 = pow(HightNum);
        long[][] cha = new long[n][2];
        for (int i = 0; i < n; i++) {
            cha[i][0] = planets[i][1] - planets[i][0];
            cha[i][1] = i;
        }
        long[][] SortedCha = new long[n][2];
        SortedCha = copyRange(cha, 0, n);
        Sort(SortedCha, 0, cha.length - 1);
        long count = 0;

        long[] UpdatePlanets = new long[n];
        boolean[] UpdatePlanetFlag = new boolean[n];
        for (int i = 0; i < n; i++) {
            if (i < StrengthNum && SortedCha[i][0] < 0) {
                UpdatePlanets[(int) SortedCha[i][1]] = planets[(int) SortedCha[i][1]][0];//
                UpdatePlanetFlag[(int) SortedCha[i][1]] = true;
                count++;
            } else {
                UpdatePlanets[(int) SortedCha[i][1]] = planets[(int) SortedCha[i][1]][1];//
            }
        }
        if (HightNum == 0) {
            for (int i = 0; i < n; i++) {
                StrengthSum += UpdatePlanets[i];
            }
            out.println(StrengthSum);
            out.close();
            return;
        }

        long[][] SuperCha = new long[n][2];
        for (int i = 0; i < n; i++) {
            if (UpdatePlanetFlag[i] || count == 0) {
                SuperCha[i][0] = planets[i][0] * many2 - UpdatePlanets[i];
            } else {
                SuperCha[i][0] = planets[i][0] * many2 - UpdatePlanets[i] - cha[(int) count - 1][0];
            }
            SuperCha[i][1] = i;
        }
        long[] MaxSuperCha = SuperCha[0];
        for (int i = 1; i < n; i++) {
            if (SuperCha[i][0] > MaxSuperCha[0]) {
                MaxSuperCha = SuperCha[i];
            }
        }

        if (planets[(int)MaxSuperCha[1]][0] * many2 > UpdatePlanets[(int) MaxSuperCha[1]]) {
            if (count != StrengthNum || UpdatePlanetFlag[(int) MaxSuperCha[1]]) {
                UpdatePlanets[(int) MaxSuperCha[1]] = planets[(int) MaxSuperCha[1]][0] * many2;
            } else {
                UpdatePlanets[(int) SortedCha[(int) count - 1][1]] = planets[(int) SortedCha[(int) count - 1][1]][1];
                UpdatePlanets[(int) MaxSuperCha[1]] = planets[(int) MaxSuperCha[1]][0] * many2;
            }
        }

        for (int i = 0; i < n; i++) {
            StrengthSum += UpdatePlanets[i];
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

    static long pow(int a) {
        long res = 1;
        for (int i = 0; i < a; i++) {
            res *= 2;
        }
        return res;
    }

    static long[][] copyRange(long[][] arr, int from, int to) {
        long[][] result = new long[to - from][2];
        for (int i = from; i < to; i++) {
            result[i - from] = arr[i];
        }
        return result;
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