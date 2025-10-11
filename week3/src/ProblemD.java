//import java.io.*;
//import java.util.*;
//
//public class ProblemD {
//    public static void main(String[] args) {
//        QReader in = new QReader();
//        QWriter out = new QWriter();
//
//        int n = in.nextInt();
//        int k = in.nextInt();
//        int[] arr = new int[n];
//        for (int i = 0; i < n; i++) {
//            arr[i] = in.nextInt();
//        }
//        int[] Sorted = Sort(arr);
//        out.print(Sorted[k - 1]);
//
//        out.close();
//    }
//
//    static int[] Sort(int[] arr){
//        if(arr.length == 1) return arr;
//
//        int mid = arr.length / 2;
//        int[] left = Arrays.copyOfRange(arr, 0, mid);
//        int[] right = Arrays.copyOfRange(arr, mid, arr.length);
//
//        return merge(Sort(left), Sort(right));
//    }
//
//    static int[] merge(int[] arr1, int[] arr2){
//        int n = arr1.length;
//        int m = arr2.length;
//        int[] sortedArr = new int[n + m];
//        int j = 0;//arr1
//        int k = 0;//arr2
//        for(int i = 0; i < m + n; i++) {
//            if(j == n){
//                sortedArr[i] = arr2[k];
//                k++;
//                continue;
//            }else if(k == m){
//                sortedArr[i] = arr1[j];
//                j++;
//                continue;
//            }
//            if(arr1[j] > arr2[k]){
//                sortedArr[i] = arr2[k];
//                k++;
//            }else{
//                sortedArr[i] = arr1[j];
//                j++;
//            }
//        }
//        return sortedArr;
//    }
//}
//
//
