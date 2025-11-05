import java.util.Scanner;
public class ProblemA {
    public static void main(String[] args) {
        Scanner in =  new Scanner(System.in);
        int n = in.nextInt();
        for(int i = 0; i < n; i++){
            String s = in.next();
            char[] arr = s.toCharArray();
            int l = arr.length;
            int num = (1 + l)*l /2;
            System.out.println(num);
        }
    }
}
