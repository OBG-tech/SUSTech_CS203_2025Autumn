# 快读快写
```java
QReader in = new QReader();
QWriter out = new QWriter();

class QReader {
   private BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
   private StringTokenizer tokenizer = new StringTokenizer("");

   private String innerNextLine() {
       try {
           return reader.readLine();
       } catch (IOException e) {
           return null;
       }
   }

   public boolean hasNext() {
       while (!tokenizer.hasMoreTokens()) {
           String nextLine = innerNextLine();
           if (nextLine == null) {
               return false;
           }
           tokenizer = new StringTokenizer(nextLine);
       }
       return true;
   }

   public String nextLine() {
       tokenizer = new StringTokenizer("");
       return innerNextLine();
   }

   public String next() {
       hasNext();
       return tokenizer.nextToken();
   }

   public int nextInt() {
       return Integer.parseInt(next());
   }

   public long nextLong() {
       return Long.parseLong(next());
   }
}

class QWriter implements Closeable {
   private BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

   public void print(Object object) {
       try {
           writer.write(object.toString());
       } catch (IOException e) {
           return;
       }
   }

   public void println(Object object) {
       try {
           writer.write(object.toString());
           writer.write("\n");
       } catch (IOException e) {
           return;
       }
   }

   @Override
   public void close() {
       try {
           writer.close();
       } catch (IOException e) {
           return;
       }
   }
}
```

# 二分查找
```java
public class Main{
    public static void main(String[] args) {

    }

    public static int BinarySearch(long[] arr, long target) {
        int low = 0;
        int high = arr.length - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (target == arr[mid]) {
                return mid;
            }
            if (target > arr[mid]) {
                low = mid + 1;
            }
            if (target < arr[mid]) {
                high = mid - 1;
            }

        }
        return -1;
    }

    // 1) 最大的 < target
    public static int maxLessThan(long[] a, long target) {
        int l = 0, r = a.length - 1, ans = -1;
        while (l <= r) {
            int mid = l + (r - l) / 2;
            if (a[mid] < target) {
                ans = mid;
                l = mid + 1;
            } else {
                r = mid - 1;
            }
        }
        return ans;
    }

    // 2) 最大的 <= target
    public static int maxLessOrEqual(long[] a, long target) {
        int l = 0, r = a.length - 1, ans = -1;
        while (l <= r) {
            int mid = l + (r - l) / 2;
            if (a[mid] <= target) {
                ans = mid;
                l = mid + 1;
            } else {
                r = mid - 1;
            }
        }
        return ans;
    }

    // 3) 最小的 > target
    public static int minGreaterThan(long[] a, long target) {
        int l = 0, r = a.length - 1, ans = -1;
        while (l <= r) {
            int mid = l + (r - l) / 2;
            if (a[mid] > target) {
                ans = mid;
                r = mid - 1;
            } else {
                l = mid + 1;
            }
        }
        return ans;
    }

    // 4) 最小的 >= target
    public static int minGreaterOrEqual(long[] a, long target) {
        int l = 0, r = a.length - 1, ans = -1;
        while (l <= r) {
            int mid = l + (r - l) / 2;
            if (a[mid] >= target) {
                ans = mid;
                r = mid - 1;
            } else {
                l = mid + 1;
            }
        }
        return ans;
    }
}
```

# 排序
```java
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        QReader in = new QReader();
        QWriter out = new QWriter();
    }

    static long[] Sort(long[] arr) {
        if (arr == null || arr.length <= 1) return arr; // 兼容 null / 空数组 / 单元素

        int mid = arr.length / 2;
        long[] left = Arrays.copyOfRange(arr, 0, mid);
        long[] right = Arrays.copyOfRange(arr, mid, arr.length);

        return merge(Sort(left), Sort(right));
    }

    static long[] merge(long[] arr1, long[] arr2) {
        int n = arr1.length;
        int m = arr2.length;
        long[] sortedArr = new long[n + m];

        int j = 0; // arr1
        int k = 0; // arr2

        for (int i = 0; i < n + m; i++) {
            if (j == n) {
                sortedArr[i] = arr2[k++];
                continue;
            } else if (k == m) {
                sortedArr[i] = arr1[j++];
                continue;
            }

            if (arr1[j] > arr2[k]) {
                sortedArr[i] = arr2[k++];
            } else {
                sortedArr[i] = arr1[j++];
            }
        }
        return sortedArr;
    }
}
```

# 环形队列和栈
```java
class Main {
    public static void main(String[] args) {

    }

}

class LongStack {
    private long[] data;
    private int size; // 当前元素个数（栈顶在 size-1）

    // 默认容量
    public LongStack() {
        this(16);
    }

    public LongStack(int initialCapacity) {
        if (initialCapacity < 1) initialCapacity = 1;
        this.data = new long[initialCapacity];
        this.size = 0;
    }

    // 入栈
    public void push(long x) {
        ensureCapacity(size + 1);
        data[size++] = x;
    }

    // 出栈：空栈抛异常
    public long pop() {
        if (size == 0) throw new IllegalStateException("Stack is empty");
        long v = data[--size];
        // 可选：清理位置（对 long 没必要，但保留习惯）
        // data[size] = 0L;
        return v;
    }

    // 看栈顶：不弹出
    public long peek() {
        if (size == 0) throw new IllegalStateException("Stack is empty");
        return data[size - 1];
    }

    // 栈是否为空
    public boolean isEmpty() {
        return size == 0;
    }

    // 当前栈大小
    public int size() {
        return size;
    }

    // 清空栈
    public void clear() {
        size = 0;
    }

    // 扩容（翻倍）
    private void ensureCapacity(int need) {
        if (need <= data.length) return;
        int newCap = data.length * 2;
        while (newCap < need) newCap *= 2;

        long[] newData = new long[newCap];
        for (int i = 0; i < size; i++) newData[i] = data[i];
        data = newData;
    }
}

class LongCircularQueue {
    private long[] data;
    private int head; // 队首下标
    private int tail; // 下一个入队位置
    private int size; // 当前元素个数

    public LongCircularQueue() {
        this(16);
    }

    public LongCircularQueue(int initialCapacity) {
        if (initialCapacity < 1) initialCapacity = 1;
        data = new long[initialCapacity];
        head = 0;
        tail = 0;
        size = 0;
    }

    // 入队
    public void offer(long x) {
        ensureCapacity(size + 1);
        data[tail] = x;
        tail = (tail + 1) % data.length;
        size++;
    }

    // 出队：空队列抛异常
    public long poll() {
        if (size == 0) throw new IllegalStateException("Queue is empty");
        long v = data[head];
        head = (head + 1) % data.length;
        size--;
        return v;
    }

    // 查看队首
    public long peek() {
        if (size == 0) throw new IllegalStateException("Queue is empty");
        return data[head];
    }

    // 查看队尾（最后一个元素）
    public long peekLast() {
        if (size == 0) throw new IllegalStateException("Queue is empty");
        int lastIdx = (tail - 1 + data.length) % data.length;
        return data[lastIdx];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    public int capacity() {
        return data.length;
    }

    public void clear() {
        head = 0;
        tail = 0;
        size = 0;
    }

    // 扩容：把队列按逻辑顺序拷贝到新数组 [0..size-1]
    private void ensureCapacity(int need) {
        if (need <= data.length) return;

        int newCap = data.length * 2;
        while (newCap < need) newCap *= 2;

        long[] newData = new long[newCap];
        for (int i = 0; i < size; i++) {
            newData[i] = data[(head + i) % data.length];
        }

        data = newData;
        head = 0;
        tail = size;
    }
}
```

# 字符串与next数组
```java
import java.util.Arrays;
import java.util.Random;

/*FSA:
自动匹配算法
  a a b a a a b b 匹配状态
a 1 2 2 4 5 6
b 0 0 3 0 0 3 7 8

KMP:求next[]数组：最长真公共前后缀
abacaba 最长真公共前后缀=aba length=3
abacab l=2
abaca l=1
abac l=0
aba l=1
ab l=0
a l=0

curi
curj

 */
class Main{
    public static void main(String[] args) {

    }

    static int[] getNext(char[] arr){
        int[] next = new int[arr.length];

        next[0] = 0;
        int i = 1;
        int j = 0;

        while (i < arr.length) {
            if(arr[i]==arr[j]){
                next[i] = j+1;
                i++;
                j++;
            }else if(j==0){
                next[i] = 0;
                i++;
            }else{
                j=next[j-1];
            }
        }
        return next;
    }
}
```

# 小顶堆和大顶堆
```java
class LongMinHeap {
    private long[] heap; // 1-based
    private int size;

    public LongMinHeap() {
        this(16);
    }

    public LongMinHeap(int initialCapacity) {
        if (initialCapacity < 1) initialCapacity = 1;
        this.heap = new long[initialCapacity + 1]; // +1 for 1-based
        this.size = 0;
    }

    /**
     * 插入元素（O(log n)）
     */
    public void insert(long value) {
        ensureCapacity(size + 1);
        heap[++size] = value;
        siftUp(size);
    }

    /**
     * 删除并返回堆顶最小值（O(log n)）
     */
    public long delete() {
        if (size == 0) throw new IllegalStateException("Heap is empty");

        long root = heap[1];
        heap[1] = heap[size];
        heap[size] = 0L; // 可选：清空尾部
        size--;

        if (size > 0) siftDown(1);
        return root;
    }

    /**
     * 查看堆顶（最小值）
     */
    public long peek() {
        if (size == 0) throw new IllegalStateException("Heap is empty");
        return heap[1];
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void clear() {
        size = 0;
    }

    // ====== 标准上浮 ======
    private void siftUp(int idx) {
        int cur = idx;
        while (cur > 1) {
            int parent = cur / 2;
            if (heap[cur] < heap[parent]) { //if (heap[cur] > heap[parent])  大顶堆
                swap(cur, parent);
                cur = parent;
            } else {
                break;
            }
        }
    }

    // ====== 标准下沉 ======
    private void siftDown(int idx) {
        int cur = idx;
        while (true) {
            int left = cur * 2;
            if (left > size) break; // 没有孩子

            int right = left + 1;
            int smallest = left; // 先假设左孩子更小
            if (right <= size && heap[right] < heap[left]) {
                smallest = right;
            }
            //int largest = left;
            //if (right <= size && heap[right] > heap[left]) largest = right;
            // 大顶堆

            if (heap[smallest] < heap[cur]) { //if (heap[largest] > heap[cur]) { swap... } 大顶堆
                swap(cur, smallest);
                cur = smallest;
            } else {
                break;
            }
        }
    }

    private void swap(int i, int j) {
        long t = heap[i];
        heap[i] = heap[j];
        heap[j] = t;
    }

    // 不用 Arrays.copyOf：手动扩容
    private void ensureCapacity(int needSize) {
        if (needSize <= heap.length - 1) return;

        int newCap = (heap.length - 1) * 2;
        while (newCap < needSize) newCap *= 2;

        long[] newHeap = new long[newCap + 1];
        for (int i = 1; i <= size; i++) newHeap[i] = heap[i];
        heap = newHeap;
    }
}
```

# 二叉树排序
```java
public class Main {
    class Node {
        Node left, right;
        Node father;
        int value;

        Node(int value) {
            this.value = value;
        }
    }

    static void getPostOrder(int[] preOrder, int[] inOrder, QWriter out) {
        Node root = Divide(preOrder, inOrder, null);
        //        System.out.println(root.value);
        Traverse(root, out);
    }

    static Node Divide(int[] preOrder, int[] inOrder, Node preRoot) {
        if (inOrder.length == 1) return new Node(inOrder[0]);
        else if (inOrder.length == 0) return null;

        int root = preOrder[0];
        Node cur = new Node(root);
        if (preRoot != null) cur.father = preRoot;
        int index = 0;
        for (index = 0; index < inOrder.length; index++) {
            if (inOrder[index] == root) break;
        }
        int[] preLeft = Arrays.copyOfRange(preOrder, 1, index + 1);
        int[] inLeft = Arrays.copyOfRange(inOrder, 0, index);
        int[] preRight = Arrays.copyOfRange(preOrder, index + 1, preOrder.length);
        int[] inRight = Arrays.copyOfRange(inOrder, index + 1, inOrder.length);

        Node left = Divide(preLeft, inLeft, preRoot);
        Node right = Divide(preRight, inRight, preRoot);
        if (left != null) cur.left = left;
        if (right != null) cur.right = right;
        return cur;
    }

    static void Traverse(Node root, QWriter out) {
        if (root.left != null) Traverse(root.left, out);
        if (root.right != null) Traverse(root.right, out);
        out.print(root.value + " ");
    }
}
```

# BFS遍历
```java
class BFS{
    class Node {
        ArrayList<Node> children = new ArrayList<>();
        boolean isVisited = false;
        ArrayList<Integer> path = new ArrayList<>();
        int length = 0;
    }

    static void BFS(Main.Node[] a, int n) {
        Main.Node[] queue = new Main.Node[n];
        int left = 0;
        int right = 1;

        a[0].isVisited = true;
        queue[0] = a[0];

        for (int i = 1; i <= n; i++) {
            Main.Node father = queue[left++];

            for (int j = 0; j < father.children.size(); j++) {
                Main.Node child = father.children.get(j);
                if (!child.isVisited) {
                    queue[right++] = child;
                    child.isVisited = true;
                    child.length = father.length + father.path.get(j);
                }
            }

            System.out.println(father.length + " ");
        }
    }
}
```

# AVL
```java
//import java.util.Arrays;
//
///*
//root-fix o(n)建堆
//从低向上维护堆
//对每个非叶节点下沉操作
//1*log2(n)+2*log2(n-1)+4*log2(n-2)+ ...
//
//BST 二叉搜索树 中序有序。left<root<right 插入o(n)
//极端链表
//
//AVL树（BBST）
//插入，维护子树高度，判断不平衡种类，旋转
//*/
public class Main {
    public static void main(String[] args) {

    }
}

/**
 * AVL树节点类
 */
class Node {
    int value; // 节点存储的值
    int bf; // 平衡因子 (Balance Factor): 右子树高度 - 左子树高度
    int size; // 以该节点为根的子树大小（包含自身）
    int count; // 相同值的节点计数（支持重复元素）
    Node father, left, right; // 父节点、左子节点、右子节点

    public Node(int value) {
        this.value = value;
        this.count = 1;
        this.size = 1;
    }
}

/**
 * AVL树 - 自平衡二叉搜索树
 * 特性：任意节点的左右子树高度差不超过1
 * 时间复杂度：插入、删除、查找均为 O(logn)
 */
class AVL {
    private Node root;

    public Node getRoot() {
        return root;
    }

    // 获取节点的子树大小，空节点返回0
    private int size(Node node) {
        return node == null ? 0 : node.size;
    }

    // 更新单个节点的size
    private void updateSize(Node node) {
        node.size = node.count + size(node.left) + size(node.right);
    }

    // 从当前节点向上更新所有祖先节点的size
    private void updateSizeUp(Node node) {
        while (node != null) {
            updateSize(node);
            node = node.father;
        }
    }

    /**
     * 查找第k小的元素
     *
     * @param k 排名（从1开始）
     * @return 第k小元素的值，不存在返回0
     */
    public int kthSmallest(int k) {
        Node node = root;
        while (node != null) {
            int leftSize = size(node.left);
            if (k <= leftSize) {
                // 第k小在左子树中
                node = node.left;
            } else if (k <= leftSize + node.count) {
                // 当前节点就是第k小
                return node.value;
            } else {
                // 第k小在右子树中，更新k值
                k -= leftSize + node.count;
                node = node.right;
            }
        }
        return 0;
    }

    /**
     * 查找指定值的节点
     *
     * @return 找到的节点，不存在返回null
     */
    public Node find(int value) {
        Node cur = root;
        while (cur != null) {
            if (value < cur.value)
                cur = cur.left;
            else if (value > cur.value)
                cur = cur.right;
            else
                return cur;
        }
        return null;
    }

    /**
     * 插入一个值
     */
    public void Insert(int value) {
        if (root == null) {
            root = new Node(value);
            return;
        }
        // 查找插入位置
        Node cur = root, father = null;
        while (cur != null) {
            father = cur;
            if (value < cur.value)
                cur = cur.left;
            else if (value > cur.value)
                cur = cur.right;
            else {
                // 值已存在，增加计数
                cur.count++;
                updateSizeUp(cur);
                return;
            }
        }
        // 创建新节点并连接
        cur = new Node(value);
        cur.father = father;
        if (value < father.value)
            father.left = cur;
        else
            father.right = cur;

        Node inserted = cur;
        // 向上更新平衡因子并在需要时旋转
        while (father != null) {
            // 更新父节点的平衡因子
            father.bf += (cur == father.left) ? -1 : 1;

            if (father.bf == 0)
                break; // 高度未变，停止
            if (father.bf == 1 || father.bf == -1) {
                // 高度增加，继续向上
                cur = father;
                father = father.father;
            } else {
                // |bf| == 2，需要旋转恢复平衡
                if (father.bf == 2 && cur.bf == 1)
                    RotateL(father); // RR型：左旋
                else if (father.bf == -2 && cur.bf == -1)
                    RotateR(father); // LL型：右旋
                else if (father.bf == -2 && cur.bf == 1)
                    RotateLR(father); // LR型：先左旋后右旋
                else if (father.bf == 2 && cur.bf == -1)
                    RotateRL(father); // RL型：先右旋后左旋
                break;
            }
        }
        updateSizeUp(inserted);
    }

    /**
     * 删除指定值的节点
     */
    public void Delete(int value) {
        Node cur = find(value);
        if (cur == null) return;

        // 有重复：只减count
        if (cur.count > 1) {
            cur.count--;
            updateSizeUp(cur);
            return;
        }

        Node target = cur;

        // 情况4：两个子树 -> 用前驱替代，然后删除前驱节点（前驱最多只有一个孩子）
        if (target.left != null && target.right != null) {
            Node pred = target.left;
            while (pred.right != null) pred = pred.right;

            // 把 pred 的 value/count 搬到 target 上（删除的是原 target 的那一个）
            target.value = pred.value;
            target.count = pred.count;

            // 现在真正要“物理删除”的节点变成 pred
            target = pred;
        }

        // target 至多一个孩子
        Node child = (target.left != null) ? target.left : target.right;
        Node parent = target.father;

        // 物理删除/替换（先做这一步！）
        if (parent == null) {
            // 删除的是根
            root = child;
            if (child != null) child.father = null;

            // size更新
            if (root != null) updateSizeUp(root);
            return;
        }

        // 判断删的是 parent 的哪一侧：用来更新 bf（bf = rightHeight - leftHeight）
        boolean deletedFromLeft = (parent.left == target);

        if (deletedFromLeft) parent.left = child;
        else parent.right = child;

        if (child != null) child.father = parent;

        // 先 rebalance（只用 bf，不依赖 size）
        rebalanceAfterDelete(parent, deletedFromLeft ? 1 : -1);

        // 最后再把 size 从 parent 往上补齐（旋转后的 father 指针已更新，链路正确）
        updateSizeUp(parent);
    }

    /**
     * 删除后向上更新平衡因子并旋转
     */
    private void rebalanceAfterDelete(Node node, int delta) {
        Node cur = node;
        int d = delta;

        while (cur != null) {
            cur.bf += d;

            // bf 变成 ±1：高度不再变化，停止
            if (cur.bf == 1 || cur.bf == -1) break;

            // bf 变成 0：高度减少，继续向上
            if (cur.bf == 0) {
                Node p = cur.father;
                if (p == null) break;
                d = (p.left == cur) ? 1 : -1;
                cur = p;
                continue;
            }

            // bf == 2：右子树过高
            if (cur.bf == 2) {
                Node r = cur.right;
                if (r == null) return; // 理论不该发生，防御一下

                if (r.bf >= 0) {
                    // RR（或删除特殊 r.bf==0）
                    RotateL(cur);

                    if (r.bf == 0) {
                        // 删除特例：旋转后高度不变，停止
                        cur.bf = 1;   // cur 是原来的 node（旋转后成为左孩子）
                        r.bf = -1;    // r 成为子树根
                        break;
                    } else {
                        // r.bf == 1：旋转后高度减少，继续向上
                        cur.bf = 0;
                        r.bf = 0;

                        Node newRoot = r;
                        Node p = newRoot.father;
                        if (p == null) break;
                        d = (p.left == newRoot) ? 1 : -1;
                        cur = p;
                        continue;
                    }
                } else {
                    // RL
                    Node rl = r.left;
                    int bf = rl.bf;

                    RotateRL(cur);

                    // 删除用的标准 bf 修正（旋转函数里那套更偏插入，我们这里覆盖成删除版）
                    rl.bf = 0;
                    if (bf == 0) {
                        cur.bf = 0;
                        r.bf = 0;
                    } else if (bf == 1) {
                        cur.bf = -1;
                        r.bf = 0;
                    } else { // bf == -1
                        cur.bf = 0;
                        r.bf = 1;
                    }

                    Node newRoot = rl;
                    Node p = newRoot.father;
                    if (p == null) break;
                    d = (p.left == newRoot) ? 1 : -1;
                    cur = p;
                    continue;
                }
            }

            // bf == -2：左子树过高
            if (cur.bf == -2) {
                Node l = cur.left;
                if (l == null) return;

                if (l.bf <= 0) {
                    // LL（或删除特殊 l.bf==0）
                    RotateR(cur);

                    if (l.bf == 0) {
                        // 删除特例：旋转后高度不变，停止
                        cur.bf = -1;
                        l.bf = 1;
                        break;
                    } else {
                        // l.bf == -1：旋转后高度减少，继续向上
                        cur.bf = 0;
                        l.bf = 0;

                        Node newRoot = l;
                        Node p = newRoot.father;
                        if (p == null) break;
                        d = (p.left == newRoot) ? 1 : -1;
                        cur = p;
                        continue;
                    }
                } else {
                    // LR
                    Node lr = l.right;
                    int bf = lr.bf;

                    RotateLR(cur);

                    // 删除用标准修正
                    lr.bf = 0;
                    if (bf == 0) {
                        cur.bf = 0;
                        l.bf = 0;
                    } else if (bf == 1) {
                        cur.bf = 0;
                        l.bf = -1;
                    } else { // bf == -1
                        cur.bf = 1;
                        l.bf = 0;
                    }

                    Node newRoot = lr;
                    Node p = newRoot.father;
                    if (p == null) break;
                    d = (p.left == newRoot) ? 1 : -1;
                    cur = p;
                    continue;
                }
            }

            // 其他情况理论不会出现
            break;
        }
    }

    /**
     * 右旋（LL型失衡）
     * node l
     * / \ / \
     * l T3 => T1 node
     * / \ / \
     * T1 lr lr T3
     */
    private void RotateR(Node node) {
        Node p = node.father, l = node.left, lr = l.right;

        // 将l的右子树挂到node的左边
        node.left = lr;
        if (lr != null)
            lr.father = node;

        // 将node挂到l的右边
        l.right = node;
        node.father = l;
        l.father = p;

        // 更新父节点的子节点指针
        if (p == null)
            root = l;
        else if (p.left == node)
            p.left = l;
        else
            p.right = l;

        l.bf = node.bf = 0;
        updateSize(node);
        updateSize(l);
    }

    /**
     * 左旋（RR型失衡）
     * node r
     * / \ / \
     * T1 r => node T3
     * / \ / \
     * rl T3 T1 rl
     */
    private void RotateL(Node node) {
        Node p = node.father, r = node.right, rl = r.left;

        // 将r的左子树挂到node的右边
        node.right = rl;
        if (rl != null)
            rl.father = node;

        // 将node挂到r的左边
        r.left = node;
        node.father = r;
        r.father = p;

        // 更新父节点的子节点指针
        if (p == null)
            root = r;
        else if (p.left == node)
            p.left = r;
        else
            p.right = r;

        r.bf = node.bf = 0;
        updateSize(node);
        updateSize(r);
    }

    /**
     * 先左旋后右旋（LR型失衡）
     * 先对l左旋，再对node右旋
     */
    private void RotateLR(Node node) {
        Node l = node.left, lr = l.right;
        int bf = lr.bf; // 保存lr的平衡因子，用于旋转后调整

        RotateL(l);
        RotateR(node);

        // 根据lr原来的平衡因子调整旋转后的平衡因子
        if (bf == 0) {
            node.bf = l.bf = lr.bf = 0;
        } else if (bf == -1) {
            l.bf = lr.bf = 0;
            node.bf = 1;
        } else {
            l.bf = -1;
            lr.bf = node.bf = 0;
        }
    }

    /**
     * 先右旋后左旋（RL型失衡）
     * 先对r右旋，再对node左旋
     */
    private void RotateRL(Node node) {
        Node r = node.right, rl = r.left;
        int bf = rl.bf; // 保存rl的平衡因子，用于旋转后调整

        RotateR(r);
        RotateL(node);

        // 根据rl原来的平衡因子调整旋转后的平衡因子
        if (bf == 0) {
            node.bf = r.bf = rl.bf = 0;
        } else if (bf == -1) {
            rl.bf = node.bf = 0;
            r.bf = 1;
        } else {
            node.bf = -1;
            rl.bf = r.bf = 0;
        }
    }
}
```

# DFS
```java
//1、有向/无向
//2、带权/不带权
//3、有环/无环
//4、是否联通
import  java.util.*;
public class Main {
    public static void main(String[] args) {

    }

    static void DFS(Node node, int[] tick, Node[] stack, int[] cur) {
        stack[cur[0]++] = node;
        node.isVisited = true;
        node.inTick = ++tick[0];

        for (int i = 0; i < node.children.size(); i++) {
            if (!node.children.get(i).isVisited) {
                DFS(node.children.get(i), tick, stack, cur);
            }
        }

        cur[0]--;
        stack[cur[0]].outTick = ++tick[0];
        stack[cur[0]] = null;
    }
}

class Node {
    int value;
    int inTick;
    int outTick;
    ArrayList<Node> father;
    ArrayList<Node> children;
    boolean isVisited = false;

    public Node(int value) {
        this.value = value;
        this.children = new ArrayList<>();
        this.father = new ArrayList<>();
    }
}
```

# Graph
```java
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {


    }

    //迪杰斯特拉算法
    static final long INF = Long.MAX_VALUE / 4;
    static long dijkstra(Graph g, int n) {
        long[] dist = new long[n + 1];
        boolean[] vis = new boolean[n + 1];
        Arrays.fill(dist, INF);
        dist[1] = 0;

        MinHeap heap = new MinHeap(2 * g.m + 5);
        heap.push(1, 0);

        while (!heap.isEmpty()) {
            long[] top = heap.pop();
            int u = (int) top[0];
            long du = top[1];

            if (vis[u]) continue;
            vis[u] = true;
            if (u == n) return du;

            for (int e = g.head[u]; e != -1; e = g.next[e]) {
                int v = g.to[e];
                long w = g.w[e];
                if (!vis[v] && du + w < dist[v]) {
                    dist[v] = du + w;
                    heap.push(v, dist[v]);
                }
            }
        }

        return dist[n];
    }
}

class Graph {
    int n, m;
    int[] head, to, next;
    int idx = 0;
    int[] w;

    Graph(int n, int m) {
        this.n = n;
        this.m = m;
        head = new int[n + 1];
        Arrays.fill(head, -1);
        to = new int[m + 5];
        w = new int[m + 5];
        next = new int[m + 5];
    }

    void addEdge(int u, int v, int weight) {
        to[idx] = v;
        w[idx] = weight;
        next[idx] = head[u];
        head[u] = idx++;
    }
}

class MinHeap {
    int size = 0;
    int[] node;
    long[] dist;

    MinHeap(int cap) {
        node = new int[cap];
        dist = new long[cap];
    }

    boolean isEmpty() {
        return size == 0;
    }

    void push(int u, long d) {
        int i = ++size;
        node[i] = u;
        dist[i] = d;
        siftUp(i);
    }

    long[] pop() {
        long[] res = new long[]{node[1], dist[1]};
        node[1] = node[size];
        dist[1] = dist[size];
        size--;
        siftDown(1);
        return res;
    }

    void siftUp(int i) {
        while (i > 1) {
            int p = i >> 1;
            if (dist[p] <= dist[i]) break;
            swap(i, p);
            i = p;
        }
    }

    void siftDown(int i) {
        while (true) {
            int l = i << 1, r = l + 1, s = i;
            if (l <= size && dist[l] < dist[s]) s = l;
            if (r <= size && dist[r] < dist[s]) s = r;
            if (s == i) break;
            swap(i, s);
            i = s;
        }
    }

    void swap(int a, int b) {
        int tn = node[a];
        node[a] = node[b];
        node[b] = tn;
        long td = dist[a];
        dist[a] = dist[b];
        dist[b] = td;
    }
}
```
