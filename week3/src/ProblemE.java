import java.io.*;
import java.util.Arrays;
import java.util.StringTokenizer;

public class ProblemE {
    public static void main(String[] args) {
        QReader in = new QReader();
        QWriter out = new QWriter();

        int n = in.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = in.nextInt();
        }
        int[] SortedArr = Sort(arr);
        int[] result = new int[n + 1];
        switch (n % 3) {
            case 0:
                result = Handle0(n, SortedArr);
                break;
            case 1:
                result = Handle1(n, SortedArr);
                break;
            case 2:
                result = Handle2(n, SortedArr);
                break;
            default:
                break;
        }
        out.println(result[0]);
        for (int i = 1; i < result.length; i++) {
            out.print(result[i] + " ");
        }

        out.close();
    }

    static int[] Handle0(int n, int[] arr) {
        int[] res = new int[n + 1];
        int times = n / 3;
        res[0] = arr[times];
        int index = 0;
        for (int i = 0; i < times; i++) {
            res[1 + 3 * i] = arr[index];
            index++;
        }
        int count = 0;
        int indexArr = 2;
        while ((arr[index - 1] == arr[times])) {
            if(index - 1 == 0){
                break;
            }
            index--;
            count++;
        }
        for (; indexArr < n + 1; ) {
            res[indexArr] = arr[index];
            index++;
            if (indexArr % 3 == 0) {
                if (Check(count, arr, indexArr, times)) {
                    indexArr++;
                } else {
                    indexArr += 2;
                }
            } else {
                indexArr++;
            }
        }
        return res;
    }

    static int[] Handle1(int n, int[] arr) {
        int[] res = new int[n + 1];
        int times = n / 3;
        res[0] = arr[times];
        int index = 0;
        for (int i = 0; i < times; i++) {
            res[1 + 3 * i] = arr[index];
            index++;
        }
        int count = 0;
        int indexArr = 2;
        while ((arr[index - 1] == arr[times])) {
            if(index - 1 == 0){
                break;
            }
            index--;
            count++;
        }
        for (; indexArr < n + 1;) {
            res[indexArr] = arr[index];
            index++;
            if (indexArr % 3 == 0) { //200000
                if (Check(count, arr, indexArr, times) || indexArr == n - 1) {
                    indexArr++;
                } else {
                    indexArr += 2;
                }
            } else {
                indexArr++;
            }
        }
        return res;
    }

    static int[] Handle2(int n, int[] arr) {
        int[] res = new int[n + 1];
        int times = n / 3;
        res[0] = arr[times];
        int index = 0;
        for (int i = 0; i < times; i++) {
            res[1 + 3 * i] = arr[index];
            index++;
        }
        int count = 0;
        int indexArr = 2;
        while ((arr[index - 1] == arr[times])) {
            if(index - 1 == 0){
                break;
            }
            index--;
            count++;
        }
        for (; indexArr < n + 1; ) {
            res[indexArr] = arr[index];
            index++;
            if (indexArr % 3 == 0) {
                if (Check(count, arr, indexArr, times) || indexArr == n - 2) {
                    indexArr++;
                } else {
                    indexArr += 2;
                }
            } else {
                indexArr++;
            }
        }
        return res;
    }

    static boolean Check(int count, int[] arr, int indexArr, int times) {
        if (count <= 0) return false;
        int minPos = 3 * (times - count);
        int maxPos = 3 * (times - 1);
        return (indexArr % 3 == 0) && (indexArr >= minPos) && (indexArr <= maxPos);
    }

    static int[] Sort(int[] arr) {
        if (arr.length == 1) return arr;

        int mid = arr.length / 2;
        int[] left = Arrays.copyOfRange(arr, 0, mid);
        int[] right = Arrays.copyOfRange(arr, mid, arr.length);

        return merge(Sort(left), Sort(right));
    }

    static int[] merge(int[] arr1, int[] arr2) {
        int n = arr1.length;
        int m = arr2.length;
        int[] sortedArr = new int[n + m];
        int j = 0;//arr1
        int k = 0;//arr2
        for (int i = 0; i < m + n; i++) {
            if (j == n) {
                sortedArr[i] = arr2[k];
                k++;
                continue;
            } else if (k == m) {
                sortedArr[i] = arr1[j];
                j++;
                continue;
            }
            if (arr1[j] > arr2[k]) {
                sortedArr[i] = arr2[k];
                k++;
            } else {
                sortedArr[i] = arr1[j];
                j++;
            }
        }
        return sortedArr;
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