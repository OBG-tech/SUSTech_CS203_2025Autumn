public class Main{
    public static void main(String[] args) {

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

    // 1) 最大的 < target
    public static int maxLessThan(long[] a, long target) {
        int l = 0, r = a.length - 1, ans = -1;
        while (l <= r) {
            int mid = l + (r - l) / 2;
            if (a[mid] < target) {
                ans = mid;
                l = mid + 1;
            } else {
                r = mid - 1;
            }
        }
        return ans;
    }

    // 2) 最大的 <= target
    public static int maxLessOrEqual(long[] a, long target) {
        int l = 0, r = a.length - 1, ans = -1;
        while (l <= r) {
            int mid = l + (r - l) / 2;
            if (a[mid] <= target) {
                ans = mid;
                l = mid + 1;
            } else {
                r = mid - 1;
            }
        }
        return ans;
    }

    // 3) 最小的 > target
    public static int minGreaterThan(long[] a, long target) {
        int l = 0, r = a.length - 1, ans = -1;
        while (l <= r) {
            int mid = l + (r - l) / 2;
            if (a[mid] > target) {
                ans = mid;
                r = mid - 1;
            } else {
                l = mid + 1;
            }
        }
        return ans;
    }

    // 4) 最小的 >= target
    public static int minGreaterOrEqual(long[] a, long target) {
        int l = 0, r = a.length - 1, ans = -1;
        while (l <= r) {
            int mid = l + (r - l) / 2;
            if (a[mid] >= target) {
                ans = mid;
                r = mid - 1;
            } else {
                l = mid + 1;
            }
        }
        return ans;
    }
}