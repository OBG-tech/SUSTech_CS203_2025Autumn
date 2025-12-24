import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        QReader in = new QReader();
        QWriter out = new QWriter();
    }

    static long[] Sort(long[] arr) {
        if (arr == null || arr.length <= 1) return arr; // 兼容 null / 空数组 / 单元素

        int mid = arr.length / 2;
        long[] left = Arrays.copyOfRange(arr, 0, mid);
        long[] right = Arrays.copyOfRange(arr, mid, arr.length);

        return merge(Sort(left), Sort(right));
    }

    static long[] merge(long[] arr1, long[] arr2) {
        int n = arr1.length;
        int m = arr2.length;
        long[] sortedArr = new long[n + m];

        int j = 0; // arr1
        int k = 0; // arr2

        for (int i = 0; i < n + m; i++) {
            if (j == n) {
                sortedArr[i] = arr2[k++];
                continue;
            } else if (k == m) {
                sortedArr[i] = arr1[j++];
                continue;
            }

            if (arr1[j] > arr2[k]) {
                sortedArr[i] = arr2[k++];
            } else {
                sortedArr[i] = arr1[j++];
            }
        }
        return sortedArr;
    }


}