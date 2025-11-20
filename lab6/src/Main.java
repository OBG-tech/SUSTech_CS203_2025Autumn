import java.util.*;

//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
public class Main {
    public static void main(String[] args) {
//        int[] arr = {1,2,3,4,5};
//        int[] arr1 = Arrays.copyOfRange(arr,0,0);
//        System.out.println(Arrays.toString(arr1));

        int[] maxs = {0,1,1,0};
        int max = 0;
        for (int i = 0; i < 3; i++) {
            if (maxs[i] != 0) {
                if (maxs[i] <= max) {
                    max = max + 1;
                } else {
                    max = maxs[i];
                }
            }
        }
    }
}