import java.io.*;
import java.util.Arrays;
import java.util.StringTokenizer;

public class ProblemD {
    public static void main(String[] args) {
        QReader in = new QReader();
        QWriter out = new QWriter();

        int T = in.nextInt();
        for (int t = 1; t <= T; t++) {
            int n = in.nextInt();
            int count = 0;
            int[] size = new int[1];
            size[0] = 0;
            int[] heap = new int[n + 1];
            for (int i = 0; i < n; i++) {
                Insert(heap, size, in.nextInt());
            }

            while (size[0] > 1) {
//                System.out.print(Arrays.toString(heap));
                int x = Delete(heap, size);
                int y = Delete(heap, size);
                count += x+y;
//                System.out.println(count);
                Insert(heap, size, x + y);
            }
            out.println(count);
        }
        out.close();
    }

    static void Insert(int[] heap, int[] size, int value) {
        heap[++size[0]] = value;
        int cur = size[0];
        while (cur > 1) {
            if (heap[cur] < heap[cur / 2]) {
                swap(heap, cur, cur / 2);
                cur = cur / 2;
            } else {
                break;
            }
        }
    }

    static int Delete(int[] heap, int[] size) {
        int root = heap[1];
        heap[1] = heap[size[0]];
        heap[size[0]] = 0;
        size[0]--;

        //down
        int cur = 1;
        while (2 * cur < size[0] && (heap[cur] > heap[2 * cur] || heap[cur] > heap[2 * cur + 1])) {
            if (heap[2 * cur] <= heap[2 * cur + 1]) {
                swap(heap, cur, 2 * cur);
                cur = cur * 2;
            } else if (heap[2 * cur] > heap[2 * cur + 1]) {
                swap(heap, cur, 2 * cur + 1);
                cur = cur * 2 + 1;
            }
        }
        if (2 * cur == size[0] && heap[cur] > heap[2 * cur]) {
            swap(heap, cur, 2 * cur);
            cur = cur * 2;
        }
        return root;
    }

    static void swap(int[] heap, int a, int b) {
        int temp = heap[a];
        heap[a] = heap[b];
        heap[b] = temp;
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
