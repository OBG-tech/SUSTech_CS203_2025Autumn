//import java.io.*;
//import java.util.Arrays;
//import java.util.Random;
//import java.util.StringTokenizer;
//
//public class ProblemE {
//    public static void main(String[] args) {
//        QReader in = new QReader();
//        QWriter out = new QWriter();
////        Random rand = new Random();
//
//        String S1 = in.nextLine();
//        String S2 = in.nextLine();
////        String S1 = getRandomString(rand.nextInt(100000) + 1);
////        String S2 = getRandomString(rand.nextInt(100000) + 1);
//        char[] arr1;
//        char[] arr2;
//        if (S1.length() > S2.length()) {
//            arr1 = S1.toCharArray();
//            arr2 = S2.toCharArray();
//        }else{
//            arr1 = S2.toCharArray();
//            arr2 = S1.toCharArray();
//        }
////        System.out.println(S1);
////        System.out.println(S2);
//        //arr1 is longer
//
//        int left = 0;
//        int right = arr2.length;
//
//        while (left <= right) {
//            int mid = (left + right) / 2;
//            if (left == right) {
//                out.println(mid);
//                break;
//            } else if (CheckSucs(arr1, arr2, mid)) {
//                left = mid + 1;
////                out.println(left + " " + mid + " " + right);
//            } else {
//                right = mid - 1;
////                out.println(left + " " + mid + " " + right);
//            }
//        }
////        out.println(0);
//        out.close();
//    }
//
//    static boolean CheckSucs(char[] S1, char[] S2, long subLen) {
//        int radix = 139;
//        int length1 = S1.length;
//        int length2 = S2.length;
////        System.out.println(S1.length + " " + S2.length + " " + subLen);
//        long[] hashMap = new long[length1 - (int) subLen + 1];
//        long preHash = 0;
//        long hash = 0;
//        for (int i = 0; i < subLen; i++) {
//            preHash += (S1[i] * pow(radix, subLen - 1 - i));
//            hashMap[0] = preHash;
//        }
//        for (int i = 1; i < length1 - subLen; i++) {
//            hash = (hashMap[i - 1] - S1[i - 1] * pow(radix, subLen - 1)) * radix + S1[(int) (i + subLen - 1)];
//            hashMap[i] = hash;
//        }
//
//        long[] SortedHash = Sort(hashMap);
//        preHash = 0;
//        for (int i = 0; i < subLen; i++) {
//            preHash += (S2[i] * pow(radix, subLen - 1 - i));
//            int result = BinarySearch(SortedHash, preHash);
//            if (result != -1) {
//                return true;
//            }
//        }
//        for (int i = 1; i < length2 - subLen; i++) {
//            preHash = (preHash - S2[i - 1] * pow(radix, subLen - 1)) * radix + S2[(int) (i + subLen - 1)];
//            int result = BinarySearch(SortedHash, preHash);
//            if (result != -1) {
//                return true;
//            }
//        }
//        return false;
//    }
//
//    public static int BinarySearch(long[] arr, long target) {
//        int low = 0;
//        int high = arr.length - 1;
//        while (low <= high) {
//            int mid = (low + high) / 2;
//            if (target == arr[mid]) {
//                return mid;
//            }
//            if (target > arr[mid]) {
//                low = mid + 1;
//            }
//            if (target < arr[mid]) {
//                high = mid - 1;
//            }
//
//        }
//        return -1;
//    }
//
//    static long pow(long a, long b){
//        long rel = 1;
//        for(int i = 0; i < b; i++){
//            rel *= a;
//        }
//        return rel;
//    }
//
//    static long[] Sort(long[] arr) {
//        if (arr.length == 1) return arr;
//
//        int mid = arr.length / 2;
//        long[] left = Arrays.copyOfRange(arr, 0, mid);
//        long[] right = Arrays.copyOfRange(arr, mid, arr.length);
//
//        return merge(Sort(left), Sort(right));
//    }
//
//    static long[] merge(long[] arr1, long[] arr2) {
//        int n = arr1.length;
//        int m = arr2.length;
//        long[] sortedArr = new long[n + m];
//        int j = 0;//arr1
//        int k = 0;//arr2
//        for (int i = 0; i < m + n; i++) {
//            if (j == n) {
//                sortedArr[i] = arr2[k];
//                k++;
//                continue;
//            } else if (k == m) {
//                sortedArr[i] = arr1[j];
//                j++;
//                continue;
//            }
//            if (arr1[j] > arr2[k]) {
//                sortedArr[i] = arr2[k];
//                k++;
//            } else {
//                sortedArr[i] = arr1[j];
//                j++;
//            }
//        }
//        return sortedArr;
//    }
//
//    public static String getRandomString(int length) {
//        String str = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
//        Random random = new Random();
//        StringBuffer sb = new StringBuffer();
//        for (int i = 0; i < length; i++) {
//            int number = random.nextInt(52);
//            sb.append(str.charAt(number));
//        }
//        return sb.toString();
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
