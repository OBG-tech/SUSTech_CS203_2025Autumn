//import java.io.*;
//import java.util.StringTokenizer;
//
//public class ProblemF {
//    public static void main(String[] args) {
//        QReader in = new QReader();
//        QWriter out = new QWriter();
//
//        int n = in.nextInt();
//        AVL pets = new AVL();
//        AVL adopters = new AVL();
//        long sum = 0;
//
//        for (int i = 0; i < n; i++) {
//            int type = in.nextInt();
//            int value = in.nextInt();
//
//            if (type == 0) {
//                if (adopters.size != 0) {
//                    int nearest = adopters.nearest(value);
//                    adopters.Delete(nearest);
//                    adopters.size--;
//                    sum += Math.abs((long)nearest - value);
//                } else {
//                    pets.Insert(value);
//                    pets.size++;
//                }
//            } else {
//                if (pets.size != 0) {
//                    int nearest = pets.nearest(value);
//                    pets.Delete(nearest);
//                    pets.size--;
//                    sum += Math.abs((long)nearest - value);
//                } else {
//                    adopters.Insert(value);
//                    adopters.size++;
//                }
//            }
//        }
//        out.println(sum);
//        out.close();
//    }
//}
//
//class Node {
//    int value;
//    int bf;
//    int size;
//    int count;
//    Node father;
//    Node left;
//    Node right;
//
//    public Node(int value) {
//        this.value = value;
//        this.count = 1;
//        this.size = 1;
//        this.father = null;
//        this.left = null;
//        this.right = null;
//    }
//}
//
//class AVL {
//    private Node root;
//    public int size;
//
//    public Node getRoot() {
//        return root;
//    }
//
//    public int kthSmallest(int k) {
//        Node res = kthSmallest(this.root, k);
//        return res == null ? 0 : res.value;
//    }
//
//    private Node kthSmallest(Node node, int k) {
//        if (node == null) return null;
//
//        int leftSize = size(node.left);
//
//        if (k <= leftSize) {
//            return kthSmallest(node.left, k);
//        } else if (k <= leftSize + node.count) {
//            return node;
//        } else {
//            return kthSmallest(node.right, k - leftSize - node.count);
//        }
//    }
//
//    public Node floorNode(int target) {
//        Node cur = root;
//        Node res = null;
//        while (cur != null) {
//            if (cur.value == target) {
//                return cur;
//            } else if (cur.value < target) {
//                res = cur;
//                cur = cur.right;
//            } else {
//                cur = cur.left;
//            }
//        }
//        return res;
//    }
//
//    public Node ceilNode(int target) {
//        Node cur = root;
//        Node res = null;
//        while (cur != null) {
//            if (cur.value == target) {
//                return cur;
//            } else if (cur.value > target) {
//                res = cur;
//                cur = cur.left;
//            } else {
//                cur = cur.right;
//            }
//        }
//        return res;
//    }
//
//    public int nearest(int target) {
//        Node low = floorNode(target);
//        Node high = ceilNode(target);
//
//        if (low == null) return high.value;
//        if (high == null) return low.value;
//
//        if (low.value == target) return low.value;
//
//        int deltaLo = target - low.value;
//        int deltaHi = high.value - target;
//
//        if (deltaLo <= deltaHi) return low.value;
//        return high.value;
//    }
//
//    public Node find(int value) {
//        Node cur = root;
//        while (cur != null) {
//            if (value < cur.value) {
//                cur = cur.left;
//            } else if (value > cur.value) {
//                cur = cur.right;
//            } else {
//                return cur;
//            }
//        }
//        return null;
//    }
//
//    private void UpdateSize(Node node) {
//        node.size = node.count + size(node.left) + size(node.right);
//    }
//
//    private void UpdateSizeUpwards(Node node) {
//        while (node != null) {
//            UpdateSize(node);
//            node = node.father;
//        }
//    }
//
//    private int size(Node node) {
//        return node == null ? 0 : node.size;
//    }
//
//    public void Delete(int value) {
//        Node cur = find(value);
//        if (cur == null) {
//            return;
//        }
//        if (cur.count > 1) {
//            cur.count--;
//            UpdateSizeUpwards(cur);
//            return;
//        }
//        Node father = cur.father;
//        Node delnode = cur;
//        Node delfather = cur.father;
//        Node sizeStart = null;
//
//        if (cur.left == null && cur.right == null) {
//            if (cur == root) {
//                root = null;
//            } else {
//                UpdateBF(father, cur);
//                father = delnode.father;
//                if (father.left == delnode) {
//                    father.left = null;
//                } else {
//                    father.right = null;
//                }
//                sizeStart = father;
//                delnode = null;
//            }
//        } else if (cur.left != null && cur.right == null) {
//            if (cur == root) {
//                root = cur.left;
//                root.father = null;
//                sizeStart = root;
//                delnode = null;
//            } else {
//                Node curL = cur.left;
//                UpdateBF(father, cur);
//                curL.father = delnode.father;
//                if (father.left == delnode) {
//                    father.left = curL;
//                } else {
//                    father.right = curL;
//                }
//                sizeStart = father;
//                delnode = null;
//            }
//        } else if (cur.left == null && cur.right != null) {
//            if (cur == root) {
//                root = cur.right;
//                root.father = null;
//                sizeStart = root;
//                delnode = null;
//            } else {
//                father = cur.father;
//                Node curR = cur.right;
//                UpdateBF(father, cur);
//                curR.father = delfather;
//                if (delfather.left == delnode) {
//                    delfather.left = curR;
//                } else {
//                    delfather.right = curR;
//                }
//                sizeStart = delfather;
//                delnode = null;
//            }
//        } else {
//            Node mostleft = cur.left;
//            while (mostleft != null && mostleft.right != null) {
//                mostleft = mostleft.right;
//            }
//            Node curr = mostleft.left;
//
//            cur.value = mostleft.value;
//            cur.count = mostleft.count;
//            father = mostleft.father;
//
//            UpdateBF(father, mostleft);
//
//            if (mostleft == cur.left) {
//                if (curr != null) {
//                    curr.father = cur;
//                    cur.left = curr;
//                }
//                cur.left = curr;
//                sizeStart = cur;
//            } else {
//                father = mostleft.father;
//                father.right = curr;
//                if (curr != null) {
//                    curr.father = father;
//                }
//                sizeStart = father;
//                mostleft = null;
//            }
//        }
//
//        if (sizeStart != null) {
//            UpdateSizeUpwards(sizeStart);
//        }
//    }
//
//    private void UpdateBF(Node father, Node cur) {
//        while (father != null) {
//            if (father.left == cur) {
//                father.bf++;
//            } else {
//                father.bf--;
//            }
//
//            if (father.bf == 1 || father.bf == -1) {
//                break;
//            } else if (father.bf == 0) {
//                cur = father;
//                father = father.father;
//            } else if (father.bf == 2) {
//                if (father.right.bf == 0) {
//                    Node fatherR = father.right;
//                    RotateL(father);
//                    father.bf = 1;
//                    fatherR.bf = -1;
//                    break;
//                } else if (father.right.bf == 1) {
//                    RotateL(father);
//                } else {
//                    RotateRL(father);
//                }
//                cur = father.father;
//                father = cur.father;
//            } else if (father.bf == -2) {
//                if (father.left.bf == 0) {
//                    Node fatherL = father.left;
//                    RotateR(father);
//                    father.bf = -1;
//                    fatherL.bf = 1;
//                    break;
//                } else if (father.left.bf == -1) {
//                    RotateR(father);
//                } else {
//                    RotateLR(father);
//                }
//                cur = father.father;
//                father = cur.father;
//            } else {
//                return;
//            }
//        }
//    }
//
//    public void Insert(int value) {
//        boolean isLeft = false;
//        if (root == null) {
//            root = new Node(value);
//            return;
//        }
//        Node cur = root;
//        Node father = null;
//        while (cur != null) {
//            if (value < cur.value) {
//                father = cur;
//                cur = cur.left;
//                isLeft = true;
//            } else if (value > cur.value) {
//                father = cur;
//                cur = cur.right;
//                isLeft = false;
//            } else {
//                cur.count++;
//                UpdateSizeUpwards(cur);
//                return;
//            }
//        }
//        cur = new Node(value);
//        Node inserted = cur;
//        if (isLeft) {
//            father.left = cur;
//        } else {
//            father.right = cur;
//        }
//        cur.father = father;
//
//        while (father != null) {
//            if (cur == father.left) {
//                father.bf--;
//            } else {
//                father.bf++;
//            }
//
//            if (father.bf == 0) {
//                break;
//            } else if (father.bf == -1 || father.bf == 1) {
//                cur = father;
//                father = father.father;
//            } else if (father.bf == -2 || father.bf == 2) {
//                if (father.bf == 2 && cur.bf == 1) {
//                    RotateL(father);
//                } else if (father.bf == -2 && cur.bf == -1) {
//                    RotateR(father);
//                } else if (father.bf == -2 && cur.bf == 1) {
//                    RotateLR(father);
//                } else if (father.bf == 2 && cur.bf == -1) {
//                    RotateRL(father);
//                }
//                break;
//            }
//        }
//        UpdateSizeUpwards(inserted);
//    }
//
//    private void RotateR(Node DisB) {
//        Node root = DisB.father;
//        Node NodeL = DisB.left;
//        Node NodeY = NodeL.right;
//
//        if (NodeY != null) {
//            NodeY.father = DisB;
//        }
//        DisB.left = NodeY;
//
//        NodeL.right = DisB;
//        DisB.father = NodeL;
//        if (root == null) {
//            this.root = NodeL;
//            NodeL.father = null;
//        } else {
//            boolean isLeft = (DisB == root.left);
//            if (isLeft) {
//                root.left = NodeL;
//            } else {
//                root.right = NodeL;
//            }
//            NodeL.father = root;
//        }
//        NodeL.right = DisB;
//
//        NodeL.bf = 0;
//        DisB.bf = 0;
//        UpdateSize(DisB);
//        UpdateSize(NodeL);
//    }
//
//    private void RotateL(Node DisB) {
//        Node root = DisB.father;
//        Node NodeR = DisB.right;
//        Node NodeY = NodeR.left;
//
//        if (NodeY != null) {
//            NodeY.father = DisB;
//        }
//        DisB.right = NodeY;
//
//        NodeR.left = DisB;
//        DisB.father = NodeR;
//        if (root == null) {
//            this.root = NodeR;
//            NodeR.father = null;
//        } else {
//            boolean isLeft = (DisB == root.left);
//            if (isLeft) {
//                root.left = NodeR;
//            } else {
//                root.right = NodeR;
//            }
//            NodeR.father = root;
//        }
//        NodeR.left = DisB;
//
//        NodeR.bf = 0;
//        DisB.bf = 0;
//
//        UpdateSize(DisB);
//        UpdateSize(NodeR);
//    }
//
//    private void RotateLR(Node DisB) {
//        Node NodeL = DisB.left;
//        Node NodeLR = NodeL.right;
//        int lrbf = NodeLR.bf;
//
//        RotateL(NodeL);
//
//        RotateR(DisB);
//
//        if (lrbf == 0) {
//            DisB.bf = 0;
//            NodeL.bf = 0;
//            NodeLR.bf = 0;
//        } else if (lrbf == -1) {
//            NodeL.bf = NodeLR.bf = 0;
//            DisB.bf = 1;
//        } else if (lrbf == 1) {
//            NodeL.bf = -1;
//            NodeLR.bf = DisB.bf = 0;
//        } else {
//            return;
//        }
//    }
//
//    private void RotateRL(Node DisB) {
//        Node NodeR = DisB.right;
//        Node NodeRL = NodeR.left;
//        int rlbf = NodeRL.bf;
//        RotateR(NodeR);
//        RotateL(DisB);
//        if (rlbf == 0) {
//            DisB.bf = 0;
//            NodeR.bf = 0;
//            NodeRL.bf = 0;
//        } else if (rlbf == -1) {
//            NodeRL.bf = DisB.bf = 0;
//            NodeR.bf = 1;
//        } else if (rlbf == 1) {
//            DisB.bf = -1;
//            NodeRL.bf = NodeR.bf = 0;
//        } else {
//            return;
//        }
//    }
//}
//
//class QReader {
//    private BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
//    private StringTokenizer tokenizer = new StringTokenizer("");
//
//    private String innerNextLine() {
//        try {
//            return reader.readLine();
//        } catch (IOException e) {
//            return null;
//        }
//    }
//
//    public boolean hasNext() {
//        while (!tokenizer.hasMoreTokens()) {
//            String nextLine = innerNextLine();
//            if (nextLine == null) {
//                return false;
//            }
//            tokenizer = new StringTokenizer(nextLine);
//        }
//        return true;
//    }
//
//    public String nextLine() {
//        tokenizer = new StringTokenizer("");
//        return innerNextLine();
//    }
//
//    public String next() {
//        hasNext();
//        return tokenizer.nextToken();
//    }
//
//    public int nextInt() {
//        return Integer.parseInt(next());
//    }
//
//    public long nextLong() {
//        return Long.parseLong(next());
//    }
//}
//
//class QWriter implements Closeable {
//    private BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));
//
//    public void print(Object object) {
//        try {
//            writer.write(object.toString());
//        } catch (IOException e) {
//            return;
//        }
//    }
//
//    public void println(Object object) {
//        try {
//            writer.write(object.toString());
//            writer.write("\n");
//        } catch (IOException e) {
//            return;
//        }
//    }
//
//    @Override
//    public void close() {
//        try {
//            writer.close();
//        } catch (IOException e) {
//            return;
//        }
//    }
//}