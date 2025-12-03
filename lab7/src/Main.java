import java.util.Arrays;
/*
root-fix o(n)建堆
从低向上维护堆
对每个非叶节点下沉操作
1*log2(n)+2*log2(n-1)+4*log2(n-2)+ ...

BST 二叉搜索树 中序有序。left<root<right 插入o(n)
极端链表

AVL树（BBST）
插入，维护子树高度，判断不平衡种类，旋转
*/
//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
public class Main {
    public static void main(String[] args) {
//        AVL avl = new AVL();
//        avl.Insert(10);
//        avl.Insert(20);
//        avl.Insert(30);
//        avl.Insert(40);
//        avl.Insert(50);
//        System.out.println(avl.getRoot().value);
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