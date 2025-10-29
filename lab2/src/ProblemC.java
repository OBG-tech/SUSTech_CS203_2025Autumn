//import java.util.*;
//import java.io.*;
//public class ProblemC {
//    public static void main(String[] args) {
//        QReader in = new QReader();
//        QWriter out = new QWriter();
//
//        int n = in.nextInt();
//        for(int i = 0; i < n; i++){
//            int T = in.nextInt();
//            int[] arr = new int[T];
//            for(int j = 0; j < T; j++){
//                arr[j] = in.nextInt();
//            }
//            long count = Bubble(arr);
//            out.println(count);
//        }
//        out.close();
//    }
//
//    static long Bubble(int[] arr){
//        int[][] moreArr = new int[arr.length][2];
//        for(int i = 0; i < arr.length; i++){
//            moreArr[i][0] = arr[i];
//            moreArr[i][1] = i;
//        }
//        long[] count = new long[]{0};
//        int[][] SortedArr = Sort(moreArr,0,moreArr.length - 1, count);
//
////        int mid = SortedArr.length / 2;
////
////        for(int i = 0; i < SortedArr.length; i++){
////            if(i <= mid){
////                if(SortedArr[i][1] < i){
////                    for(int j = i - 1; j >= 0; j--){
////                        if(SortedArr[j][1] < SortedArr[i][1]){
////                            count++;
////                        }
////                    }
////                }else{
////                    for(int j = i - 1; j >= 0; j--){
////                        if(SortedArr[j][1] > SortedArr[i][1]){
////                            count++;
////                        }
////                    }
////                }
////            }else{
////                if(SortedArr[i][1] < i){
////                    for(int j = i + 1; j < SortedArr.length; j++){
////                        if(SortedArr[j][1] < SortedArr[i][1]){
////                            count++;
////                        }
////                    }
////                    count += i - SortedArr[i][1];
////                }else{
////                    for(int j = i + 1; j < SortedArr.length; j++){
////                        if(SortedArr[j][1] > SortedArr[i][1]){
////                            count++;
////                        }
////                    }
////                }
////            }
//
////        }
//
//        return count[0];
//    }
//
//    static int[][] Sort(int[][] arr,int l, int r, long[] count){
//        if(l >= r) return arr;
//
//        int mid = (l + r) / 2;
//        Sort(arr, l, mid, count);
//        Sort(arr, mid + 1, r, count);
//
//        return merge(arr, l, mid, r, count);
//    }
//
//
//    static int[][] merge(int[][]arr,int l, int mid,int r ,long[] count){
//        int n1 = mid - l + 1;
//        int n2 = r - mid;
//        int[][] left = new int[n1][2];
//        int[][] right = new int[n2][2];
//        for(int i = 0; i < n1; i++) left[i] = arr[l + i];
//        for(int j = 0; j < n2; j++) right[j] = arr[mid + 1 + j];
//
//        int i = 0, j = 0, k = l;
//
//        while(i < n1 && j < n2){
//            if(left[i][0] <= right[j][0]){
//                arr[k++] = left[i++];
//            }else{
//                arr[k++] = right[j++];
//                count[0] += (n1 - i);
//            }
//        }
//        while(i < n1) arr[k++] = left[i++];
//        while(j < n2) arr[k++] = right[j++];
//
//        return arr;
//    }
//
//    static int[][] copyOfRange(int[][] arr, int from, int to) {
//        int[][] result = new int[to - from][2];
//        for (int i = from; i < to; i++) {
//            result[i - from] = arr[i];
//        }
//        return result;
//    }
//}
//
//
//
////1
////5
////5 3 8 4 6       3 4 5 6 8
////4
////2147483647
