//1、有向/无向
//2、带权/不带权
//3、有环/无环
//4、是否联通
import  java.util.*;
public class Main {
    public static void main(String[] args) {
        int[] arr = new int[0];
        int[][] matrix = new int[3][4];

        int[] arr1 = new int[]{1,2,3,4,5,6,7,8,9,10};
        int[] arr2 = new int[10];
        arr2 = Arrays.copyOf(arr1, 15);
//        System.out.print(matrix[0].length);
        for (int i = 0; i < arr2.length; i++) {
            System.out.print(arr2[i] + " ");
        }
    }

}