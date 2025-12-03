////import java.util.Arrays;
////
/////*
////root-fix o(n)建堆
////从低向上维护堆
////对每个非叶节点下沉操作
////1*log2(n)+2*log2(n-1)+4*log2(n-2)+ ...
////
////BST 二叉搜索树 中序有序。left<root<right 插入o(n)
////极端链表
////
////AVL树（BBST）
////插入，维护子树高度，判断不平衡种类，旋转
////*/
//public class Main {
//    public static void main(String[] args) {
//        // AVL avl = new AVL();
//        // avl.Insert(10);
//        // avl.Insert(20);
//        // avl.Insert(30);
//        // avl.Insert(40);
//        // avl.Insert(50);
//        // System.out.println(avl.getRoot().value);
//    }
//
//    public static int BinarySearch(long[] arr, long target) {
//        int low = 0;
//        int high = arr.length - 1;
//        while (low <= high) {
//            int mid = (low + high) / 2;
//            if (target == arr[mid]) {
//                return mid;
//            }
//            if (target > arr[mid]) {
//                low = mid + 1;
//            }
//            if (target < arr[mid]) {
//                high = mid - 1;
//            }
//
//        }
//        return -1;
//    }
//
//    static long Delete(long[] heap, int[] size) {
//        long root = heap[1];
//        heap[1] = heap[size[0]];
//        heap[size[0]] = 0;
//        size[0]--;
//
//        // down
//        int cur = 1;
//        while (2 * cur < size[0] && (heap[cur] > heap[2 * cur] || heap[cur] > heap[2 * cur + 1])) {
//            if (heap[2 * cur] <= heap[2 * cur + 1]) {
//                swap(heap, cur, 2 * cur);
//                cur = cur * 2;
//            } else if (heap[2 * cur] > heap[2 * cur + 1]) {
//                swap(heap, cur, 2 * cur + 1);
//                cur = cur * 2 + 1;
//            }
//        }
//        if (2 * cur == size[0] && heap[cur] > heap[2 * cur]) {
//            swap(heap, cur, 2 * cur);
//            cur = cur * 2;
//        }
//        return root;
//    }
//
//    static void Insert(long[] heap, int[] size, int value) { //大顶堆
//        heap[++size[0]] = value;
//        int cur = size[0];
//        int count = 0;
//        while (cur > 1) {
//            if(heap[cur]>heap[cur/2]){
//                long temp = heap[cur];
//                heap[cur] = heap[cur/2];
//                heap[cur/2] = temp;
//                cur = cur/2;
//                count++;
//            }else{
//                break;
//            }
//        }
//        System.out.print(count + " ");
//    }
//
//    static void swap(long[] heap, int a, int b) {
//        long temp = heap[a];
//        heap[a] = heap[b];
//        heap[b] = temp;
//    }
//}
////
/////**
//// * AVL树节点类
//// */
////class Node {
////    int value; // 节点存储的值
////    int bf; // 平衡因子 (Balance Factor): 右子树高度 - 左子树高度
////    int size; // 以该节点为根的子树大小（包含自身）
////    int count; // 相同值的节点计数（支持重复元素）
////    Node father, left, right; // 父节点、左子节点、右子节点
////
////    public Node(int value) {
////        this.value = value;
////        this.count = 1;
////        this.size = 1;
////    }
////}
////
/////**
//// * AVL树 - 自平衡二叉搜索树
//// * 特性：任意节点的左右子树高度差不超过1
//// * 时间复杂度：插入、删除、查找均为 O(logn)
//// */
////class AVL {
////    private Node root;
////
////    public Node getRoot() {
////        return root;
////    }
////
////    // 获取节点的子树大小，空节点返回0
////    private int size(Node node) {
////        return node == null ? 0 : node.size;
////    }
////
////    // 更新单个节点的size
////    private void updateSize(Node node) {
////        node.size = node.count + size(node.left) + size(node.right);
////    }
////
////    // 从当前节点向上更新所有祖先节点的size
////    private void updateSizeUp(Node node) {
////        while (node != null) {
////            updateSize(node);
////            node = node.father;
////        }
////    }
////
////    /**
////     * 查找第k小的元素
////     *
////     * @param k 排名（从1开始）
////     * @return 第k小元素的值，不存在返回0
////     */
////    public int kthSmallest(int k) {
////        Node node = root;
////        while (node != null) {
////            int leftSize = size(node.left);
////            if (k <= leftSize) {
////                // 第k小在左子树中
////                node = node.left;
////            } else if (k <= leftSize + node.count) {
////                // 当前节点就是第k小
////                return node.value;
////            } else {
////                // 第k小在右子树中，更新k值
////                k -= leftSize + node.count;
////                node = node.right;
////            }
////        }
////        return 0;
////    }
////
////    /**
////     * 查找指定值的节点
////     *
////     * @return 找到的节点，不存在返回null
////     */
////    public Node find(int value) {
////        Node cur = root;
////        while (cur != null) {
////            if (value < cur.value)
////                cur = cur.left;
////            else if (value > cur.value)
////                cur = cur.right;
////            else
////                return cur;
////        }
////        return null;
////    }
////
////    /**
////     * 插入一个值
////     */
////    public void Insert(int value) {
////        if (root == null) {
////            root = new Node(value);
////            return;
////        }
////        // 查找插入位置
////        Node cur = root, father = null;
////        while (cur != null) {
////            father = cur;
////            if (value < cur.value)
////                cur = cur.left;
////            else if (value > cur.value)
////                cur = cur.right;
////            else {
////                // 值已存在，增加计数
////                cur.count++;
////                updateSizeUp(cur);
////                return;
////            }
////        }
////        // 创建新节点并连接
////        cur = new Node(value);
////        cur.father = father;
////        if (value < father.value)
////            father.left = cur;
////        else
////            father.right = cur;
////
////        Node inserted = cur;
////        // 向上更新平衡因子并在需要时旋转
////        while (father != null) {
////            // 更新父节点的平衡因子
////            father.bf += (cur == father.left) ? -1 : 1;
////
////            if (father.bf == 0)
////                break; // 高度未变，停止
////            if (father.bf == 1 || father.bf == -1) {
////                // 高度增加，继续向上
////                cur = father;
////                father = father.father;
////            } else {
////                // |bf| == 2，需要旋转恢复平衡
////                if (father.bf == 2 && cur.bf == 1)
////                    RotateL(father); // RR型：左旋
////                else if (father.bf == -2 && cur.bf == -1)
////                    RotateR(father); // LL型：右旋
////                else if (father.bf == -2 && cur.bf == 1)
////                    RotateLR(father); // LR型：先左旋后右旋
////                else if (father.bf == 2 && cur.bf == -1)
////                    RotateRL(father); // RL型：先右旋后左旋
////                break;
////            }
////        }
////        updateSizeUp(inserted);
////    }
////
////    /**
////     * 删除指定值的节点
////     */
////    public void Delete(int value) {
////        Node cur = find(value);
////        if (cur == null)
////            return;
////
////        // 如果计数大于1，只减少计数
////        if (cur.count > 1) {
////            cur.count--;
////            updateSizeUp(cur);
////            return;
////        }
////
////        Node father = cur.father, sizeStart = null;
////
////        if (cur.left == null && cur.right == null) {
////            // 情况1：叶子节点，直接删除
////            if (cur == root) {
////                root = null;
////            } else {
////                updateBFAfterDelete(father, cur);
////                if (father.left == cur)
////                    father.left = null;
////                else
////                    father.right = null;
////                sizeStart = father;
////            }
////        } else if (cur.right == null) {
////            // 情况2：只有左子树，用左子树替代
////            if (cur == root) {
////                root = cur.left;
////                root.father = null;
////                sizeStart = root;
////            } else {
////                updateBFAfterDelete(father, cur);
////                cur.left.father = father;
////                if (father.left == cur)
////                    father.left = cur.left;
////                else
////                    father.right = cur.left;
////                sizeStart = father;
////            }
////        } else if (cur.left == null) {
////            // 情况3：只有右子树，用右子树替代
////            if (cur == root) {
////                root = cur.right;
////                root.father = null;
////                sizeStart = root;
////            } else {
////                updateBFAfterDelete(father, cur);
////                cur.right.father = father;
////                if (father.left == cur)
////                    father.left = cur.right;
////                else
////                    father.right = cur.right;
////                sizeStart = father;
////            }
////        } else {
////            // 情况4：有两个子树，找前驱节点（左子树最右节点）替代
////            Node pred = cur.left;
////            while (pred.right != null)
////                pred = pred.right;
////
////            // 用前驱节点的值替换当前节点
////            cur.value = pred.value;
////            cur.count = pred.count;
////            father = pred.father;
////
////            updateBFAfterDelete(father, pred);
////
////            // 删除前驱节点
////            if (pred == cur.left) {
////                cur.left = pred.left;
////                if (pred.left != null)
////                    pred.left.father = cur;
////                sizeStart = cur;
////            } else {
////                father.right = pred.left;
////                if (pred.left != null)
////                    pred.left.father = father;
////                sizeStart = father;
////            }
////        }
////
////        if (sizeStart != null)
////            updateSizeUp(sizeStart);
////    }
////
////    /**
////     * 删除后向上更新平衡因子并旋转
////     */
////    private void updateBFAfterDelete(Node father, Node cur) {
////        while (father != null) {
////            // 删除后更新平衡因子（与插入相反）
////            father.bf += (father.left == cur) ? 1 : -1;
////
////            if (father.bf == 1 || father.bf == -1)
////                break; // 高度未变，停止
////            if (father.bf == 0) {
////                // 高度减少，继续向上
////                cur = father;
////                father = father.father;
////            } else if (father.bf == 2) {
////                // 右子树过高
////                Node r = father.right;
////                if (r.bf == 0) {
////                    RotateL(father);
////                    father.bf = 1;
////                    r.bf = -1;
////                    break; // 高度未变，停止
////                } else if (r.bf == 1) {
////                    RotateL(father);
////                } else {
////                    RotateRL(father);
////                }
////                cur = father.father;
////                father = cur.father;
////            } else if (father.bf == -2) {
////                // 左子树过高
////                Node l = father.left;
////                if (l.bf == 0) {
////                    RotateR(father);
////                    father.bf = -1;
////                    l.bf = 1;
////                    break; // 高度未变，停止
////                } else if (l.bf == -1) {
////                    RotateR(father);
////                } else {
////                    RotateLR(father);
////                }
////                cur = father.father;
////                father = cur.father;
////            } else {
////                return;
////            }
////        }
////    }
////
////    /**
////     * 右旋（LL型失衡）
////     * node l
////     * / \ / \
////     * l T3 => T1 node
////     * / \ / \
////     * T1 lr lr T3
////     */
////    private void RotateR(Node node) {
////        Node p = node.father, l = node.left, lr = l.right;
////
////        // 将l的右子树挂到node的左边
////        node.left = lr;
////        if (lr != null)
////            lr.father = node;
////
////        // 将node挂到l的右边
////        l.right = node;
////        node.father = l;
////        l.father = p;
////
////        // 更新父节点的子节点指针
////        if (p == null)
////            root = l;
////        else if (p.left == node)
////            p.left = l;
////        else
////            p.right = l;
////
////        l.bf = node.bf = 0;
////        updateSize(node);
////        updateSize(l);
////    }
////
////    /**
////     * 左旋（RR型失衡）
////     * node r
////     * / \ / \
////     * T1 r => node T3
////     * / \ / \
////     * rl T3 T1 rl
////     */
////    private void RotateL(Node node) {
////        Node p = node.father, r = node.right, rl = r.left;
////
////        // 将r的左子树挂到node的右边
////        node.right = rl;
////        if (rl != null)
////            rl.father = node;
////
////        // 将node挂到r的左边
////        r.left = node;
////        node.father = r;
////        r.father = p;
////
////        // 更新父节点的子节点指针
////        if (p == null)
////            root = r;
////        else if (p.left == node)
////            p.left = r;
////        else
////            p.right = r;
////
////        r.bf = node.bf = 0;
////        updateSize(node);
////        updateSize(r);
////    }
////
////    /**
////     * 先左旋后右旋（LR型失衡）
////     * 先对l左旋，再对node右旋
////     */
////    private void RotateLR(Node node) {
////        Node l = node.left, lr = l.right;
////        int bf = lr.bf; // 保存lr的平衡因子，用于旋转后调整
////
////        RotateL(l);
////        RotateR(node);
////
////        // 根据lr原来的平衡因子调整旋转后的平衡因子
////        if (bf == 0) {
////            node.bf = l.bf = lr.bf = 0;
////        } else if (bf == -1) {
////            l.bf = lr.bf = 0;
////            node.bf = 1;
////        } else {
////            l.bf = -1;
////            lr.bf = node.bf = 0;
////        }
////    }
////
////    /**
////     * 先右旋后左旋（RL型失衡）
////     * 先对r右旋，再对node左旋
////     */
////    private void RotateRL(Node node) {
////        Node r = node.right, rl = r.left;
////        int bf = rl.bf; // 保存rl的平衡因子，用于旋转后调整
////
////        RotateR(r);
////        RotateL(node);
////
////        // 根据rl原来的平衡因子调整旋转后的平衡因子
////        if (bf == 0) {
////            node.bf = r.bf = rl.bf = 0;
////        } else if (bf == -1) {
////            rl.bf = node.bf = 0;
////            r.bf = 1;
////        } else {
////            node.bf = -1;
////            rl.bf = r.bf = 0;
////        }
////    }
////}