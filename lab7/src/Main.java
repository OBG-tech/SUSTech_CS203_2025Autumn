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