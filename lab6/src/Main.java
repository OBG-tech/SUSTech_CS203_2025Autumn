//import java.util.ArrayList;
//import java.util.Arrays;
//
//public class Main {
//    class Node {
//        Node left, right;
//        Node father;
//        int value;
//
//        Node(int value) {
//            this.value = value;
//        }
//    }
//
//    static void getPostOrder(int[] preOrder, int[] inOrder, QWriter out) {
//        Node root = Divide(preOrder, inOrder, null);
//        //        System.out.println(root.value);
//        Traverse(root, out);
//    }
//
//    static Node Divide(int[] preOrder, int[] inOrder, Node preRoot) {
//        if (inOrder.length == 1) return new Node(inOrder[0]);
//        else if (inOrder.length == 0) return null;
//
//        int root = preOrder[0];
//        Node cur = new Node(root);
//        if (preRoot != null) cur.father = preRoot;
//        int index = 0;
//        for (index = 0; index < inOrder.length; index++) {
//            if (inOrder[index] == root) break;
//        }
//        int[] preLeft = Arrays.copyOfRange(preOrder, 1, index + 1);
//        int[] inLeft = Arrays.copyOfRange(inOrder, 0, index);
//        int[] preRight = Arrays.copyOfRange(preOrder, index + 1, preOrder.length);
//        int[] inRight = Arrays.copyOfRange(inOrder, index + 1, inOrder.length);
//
//        Node left = Divide(preLeft, inLeft, preRoot);
//        Node right = Divide(preRight, inRight, preRoot);
//        if (left != null) cur.left = left;
//        if (right != null) cur.right = right;
//        return cur;
//    }
//
//    static void Traverse(Node root, QWriter out) {
//        if (root.left != null) Traverse(root.left, out);
//        if (root.right != null) Traverse(root.right, out);
//        out.print(root.value + " ");
//    }
//}
//
//class BFS{
//    class Node {
//        ArrayList<Node> children = new ArrayList<>();
//        boolean isVisited = false;
//        ArrayList<Integer> path = new ArrayList<>();
//        int length = 0;
//    }
//
//    static void BFS(Main.Node[] a, int n) {
//        Main.Node[] queue = new Main.Node[n];
//        int left = 0;
//        int right = 1;
//
//        a[0].isVisited = true;
//        queue[0] = a[0];
//
//        for (int i = 1; i <= n; i++) {
//            Main.Node father = queue[left++];
//
//            for (int j = 0; j < father.children.size(); j++) {
//                Main.Node child = father.children.get(j);
//                if (!child.isVisited) {
//                    queue[right++] = child;
//                    child.isVisited = true;
//                    child.length = father.length + father.path.get(j);
//                }
//            }
//
//            System.out.println(father.length + " ");
//        }
//    }
//}
//
//class LongMinHeap {
//    private long[] heap; // 1-based
//    private int size;
//
//    public LongMinHeap() {
//        this(16);
//    }
//
//    public LongMinHeap(int initialCapacity) {
//        if (initialCapacity < 1) initialCapacity = 1;
//        this.heap = new long[initialCapacity + 1]; // +1 for 1-based
//        this.size = 0;
//    }
//
//    /**
//     * 插入元素（O(log n)）
//     */
//    public void insert(long value) {
//        ensureCapacity(size + 1);
//        heap[++size] = value;
//        siftUp(size);
//    }
//
//    /**
//     * 删除并返回堆顶最小值（O(log n)）
//     */
//    public long delete() {
//        if (size == 0) throw new IllegalStateException("Heap is empty");
//
//        long root = heap[1];
//        heap[1] = heap[size];
//        heap[size] = 0L; // 可选：清空尾部
//        size--;
//
//        if (size > 0) siftDown(1);
//        return root;
//    }
//
//    /**
//     * 查看堆顶（最小值）
//     */
//    public long peek() {
//        if (size == 0) throw new IllegalStateException("Heap is empty");
//        return heap[1];
//    }
//
//    public int size() {
//        return size;
//    }
//
//    public boolean isEmpty() {
//        return size == 0;
//    }
//
//    public void clear() {
//        size = 0;
//    }
//
//    // ====== 标准上浮 ======
//    private void siftUp(int idx) {
//        int cur = idx;
//        while (cur > 1) {
//            int parent = cur / 2;
//            if (heap[cur] < heap[parent]) { //if (heap[cur] > heap[parent])  大顶堆
//                swap(cur, parent);
//                cur = parent;
//            } else {
//                break;
//            }
//        }
//    }
//
//    // ====== 标准下沉 ======
//    private void siftDown(int idx) {
//        int cur = idx;
//        while (true) {
//            int left = cur * 2;
//            if (left > size) break; // 没有孩子
//
//            int right = left + 1;
//            int smallest = left; // 先假设左孩子更小
//            if (right <= size && heap[right] < heap[left]) {
//                smallest = right;
//            }
//            //int largest = left;
//            //if (right <= size && heap[right] > heap[left]) largest = right;
//            // 大顶堆
//
//            if (heap[smallest] < heap[cur]) { //if (heap[largest] > heap[cur]) { swap... } 大顶堆
//                swap(cur, smallest);
//                cur = smallest;
//            } else {
//                break;
//            }
//        }
//    }
//
//    private void swap(int i, int j) {
//        long t = heap[i];
//        heap[i] = heap[j];
//        heap[j] = t;
//    }
//
//    // 不用 Arrays.copyOf：手动扩容
//    private void ensureCapacity(int needSize) {
//        if (needSize <= heap.length - 1) return;
//
//        int newCap = (heap.length - 1) * 2;
//        while (newCap < needSize) newCap *= 2;
//
//        long[] newHeap = new long[newCap + 1];
//        for (int i = 1; i <= size; i++) newHeap[i] = heap[i];
//        heap = newHeap;
//    }
//}
