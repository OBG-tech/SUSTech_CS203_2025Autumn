import java.util.Arrays;

//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
public class Main {
    public static void main(String[] args) {
        long[] heap = {0, 4, 5, 5, 10, 0, 0, 0, 0, 0, 0, 0, 0};
        int[] size = {4};
        System.out.println(Delete(heap,size));
        System.out.println(Arrays.toString(heap));
    }

    static long Delete(long[] heap, int[] size){
        long root = heap[1];
        heap[1] = heap[size[0]];
        heap[size[0]] = 0;
        size[0]--;

        //down
        int cur = 1;
        while(2*cur < size[0] && (heap[cur] > heap[2*cur] || heap[cur] > heap[2*cur+1])){
            if(heap[2*cur] <= heap[2*cur+1]){
                swap(heap, cur, 2*cur);
                cur = cur*2;
            }else if(heap[2*cur] > heap[2*cur+1]){
                swap(heap, cur, 2*cur+1);
                cur = cur*2+1;
            }
        }
        if(2*cur == size[0] && heap[cur] > heap[2*cur]){
            swap(heap, cur, 2*cur);
            cur = cur*2;
        }
        return root;
    }

    static void swap(long[] heap, int a, int b) {
        long temp = heap[a];
        heap[a] = heap[b];
        heap[b] = temp;
    }

}