import java.util.*;
public class Main {
    public static void main(String[] args) {
        int n = 60 * 1048576 + 2353423 + 50 + 1000 + 10000000;
        System.out.println(n);
    }
    static void fun(int n) {
        n++;
    }

//    static public int[] Sort(int[] sourceArray) {
//        // 对 arr 进行拷贝，不改变参数内容
//        int[] arr = Arrays.copyOf(sourceArray, sourceArray.length);
//
//        long count = 0;
//
//        for (int i = 1; i < arr.length; i++) {
//            // 设定一个标记，若为true，则表示此次循环没有进行交换，也就是待排序列已经有序，排序已经完成。
//            boolean flag = true;
//
//            for (int j = 0; j < arr.length - i; j++) {
//                if (arr[j] > arr[j + 1]) {
//                    int tmp = arr[j];
//                    arr[j] = arr[j + 1];
//                    arr[j + 1] = tmp;
//                    count++;
//                    flag = false;
//                }
//            }
//
//            if (flag) {
//                break;
//            }
//        }
//        System.out.println(count);
//        return arr;
//    }
}
//4851133121
//4999950000