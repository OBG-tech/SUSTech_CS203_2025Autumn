import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.StringTokenizer;

public class ProblemE {
    public static void main(String[] args) {
        QReader in = new QReader();
        QWriter out = new QWriter();

        int n = in.nextInt();
        int[] arr1 = new int[n - 1];
        int[] arr2 = new int[n - 1];
        Node[] a = new Node[n];
        for (int i = 0; i < n; i++) {
            a[i] = new Node();
        }
        for (int i = 0; i < n - 1; i++) {
            arr1[i] = in.nextInt();
            arr2[i] = in.nextInt();
        }

        int m = in.nextInt();
        int[] giants = new int[m];
        for (int i = 0; i < m; i++) {
            giants[i] = in.nextInt();
        }
        giants = Sort(giants);

        for (int i = 0; i < n - 1; i++) {
            int u = arr1[i];
            int v = arr2[i];
            a[u - 1].children.add(a[v - 1]);
            a[v - 1].children.add(a[u - 1]);
            a[v - 1].value = v;
            if (BinarySearch(giants, v) != -1) {
                a[v - 1].isGiant = true;
            }
        }
        int[] AllMax = new int[a[0].children.size()];
        a[0].isVisited = true;

        for (int k = 0; k < AllMax.length; k++) {
            int[] maxs = new int[m];
            Node[] queue = new Node[n];
            int right = 1;
            int left = 0;
            a[0].children.get(k).isVisited = true;
            queue[0] = a[0].children.get(k);
            int index = 0;
            Node father;
            while (left < right) {
                father = queue[left++];
                for (int j = 0; j < father.children.size(); j++) {
                    if (!father.children.get(j).isVisited) {
                        queue[right++] = father.children.get(j);
                        father.children.get(j).isVisited = true;
                        father.children.get(j).length = father.length + 1;
                    }
                }
                if (father.isGiant) maxs[index++] = father.length;
            }
//            System.out.println(Arrays.toString(maxs));

            int max = 0;
            for (int i = 0; i < index; i++) {
                if (maxs[i] != 0) {
                    if (maxs[i] <= max) {
                        max = max + 1;
                    } else {
                        max = maxs[i];
                    }
                }
            }
            AllMax[k] = max + 1;
        }

        int max = 0;
        for (int i = 0; i < AllMax.length; i++) {
            if (max < AllMax[i]) {
                max = AllMax[i];
            }
        }
//        System.out.println(Arrays.toString(AllMax));

        out.print(max);
        out.close();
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

    public static int BinarySearch(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (target == arr[mid]) {
                return mid;
            }
            if (target > arr[mid]) {
                low = mid + 1;
            }
            if (target < arr[mid]) {
                high = mid - 1;
            }

        }
        return -1;
    }
}

class Node {
    ArrayList<Node> children = new ArrayList<>();
    int value;
    int length = 0;
    boolean isGiant = false;
    boolean isVisited = false;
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
