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

