import java.io.*;
import java.util.*;

public class Main{
    public static void main(String[] args) {
        QReader in = new QReader();
        QWriter out = new QWriter();

        int[] arr = {2,4,6,8,10,12,14,16,18,20};
        int target = 5;
        System.out.println(SearchLeft(arr, target));
    }
    public static int BinarySearch(long[] arr, long target) {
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

    public static int SearchLeft(int[] arr, int target) {
        int l = 0;
        int r = arr.length;
        while (l < r) {
            int mid = (l + r) / 2;
            if (arr[mid] < target) {
                l = mid + 1;
            } else {
                r = mid;
            }
        }
        return l;
    }

    public static int SearchRight(int[] arr, int target) {
        int l = 0;
        int r = arr.length;
        while (l < r) {
            int mid = (l + r) / 2;
            if (arr[mid] <= target) {
                l = mid + 1;
            } else {
                r = mid;
            }
        }
        return l;
    }
}