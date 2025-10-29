//import java.util.*;
//
//public class Sample {
//    public static void main(String[] args) {
//        Random rand = new Random();
//        int S = 1000 + rand.nextInt(1000);
//        int n = rand.nextInt(80);
//        int count = 0;
//        ArrayList<Integer> arr = new ArrayList<>();
//        for (int i = 0; i < n; i++) {
//            arr.add(rand.nextInt(1000));
//        }
//        for (int i = 0; i < 20; i++) {
//            int target1 = rand.nextInt(n - 1);
//            int target2 = rand.nextInt(n - 1);
//            if(target1 != target2 && (S - (arr.get(target1) + arr.get(target2)) > 0)){
//                int target = S - (arr.get(target1) + arr.get(target2));
//                arr.add(target);
//                count++;
//            }
//        }
//        Collections.sort(arr);
//
//        System.out.println(arr.size() + " " + S);
//        for (int i = 0; i < arr.size(); i++) {
//            System.out.print(arr.get(i) + " ");
//        }
//        System.out.println();
//        System.out.print(count);
//    }
//}
