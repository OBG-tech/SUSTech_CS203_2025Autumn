//import java.util.Scanner;
//
//public class Main2 {
//    public static void main(String[] args) {
//        Scanner in = new Scanner(System.in);
//        int a = in.nextInt();
//        int d = in.nextInt();
//        int[]c = new int[a];
//
//        for (int i = 0; i < a; i++) {
//            c[i] = in.nextInt();
//        }
//        for (int i = 0; i < c.length -1; i++) {
//            for (int j = 0; j < c.length - 1 - i; j++) {
//                if(c[j] > c[j + 1]){
//                    int tem = c[j];
//                    c[j] = c[j + 1];
//                    c[j + 1] = tem;
//                }
//            }
//        }
//        String[]e = new String[d];
//        for (int i = 0; i < d; i++) {
//            int f = in.nextInt();
//            int g = in.nextInt();
//            int h = chaZhaoMin(c , f);
//            int l = chaZhaoMax(c , g);
//            if(l-h-1 > 0){
//                e[i] = "YES" + " ";
//                e[i] += l-h-1;
//            }
//            else {
//                e[i] = "NO";
//            }
//        }
//        for (int i = 0; i < d; i++) {
//            System.out.println(e[i]);
//        }
//    }
//
//    public static int chaZhaoMin(int[]shuzu , int n) {
//        int l = 0;
//        int r = shuzu.length - 1;
//        int x = 0;
//        if (n < shuzu[l]){
//            return -1;
//        }
//        if (n > shuzu[r]){
//            return r+1;
//        }
//        while (l<=r) {
//            int m = l + (r - l + 1)/2;
//            if (r == l) {
//                x = r;
//                return x;
//            }
//            else {
//                if (shuzu[m] == n) {
//                    x = m;
//                    return x;
//                } else if (shuzu[m] > n) r = m - 1;
//                else l = m;
//            }
//        }
//        return x;
//    }
//    public static int chaZhaoMax(int[]shuzu , int n) {
//        int l = 0;
//        int r = shuzu.length - 1;
//        int x = 0;
//        if (n < shuzu[l]){
//            return -1;
//        }
//        if (n > shuzu[r]){
//            return r+1;
//        }
//        while (l<=r){
//            int m = l + (r-l)/2 ;
//            if(r == l) {
//                x = r;
//                return x;
//            }
//            else {
//                if (shuzu[m] == n) {
//                    x = m;
//                    return x;
//                } else if (shuzu[m] > n) r = m;
//                else l = m + 1;
//            }
//        }
//        return x;
//    }
//}
//
