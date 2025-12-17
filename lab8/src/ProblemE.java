//import java.util.Arrays;
//import java.util.Scanner;
//
//public class ProblemE {
//    public static void main(String[] args) {
//        Scanner in = new Scanner(System.in);
//
//        int T = in.nextInt();
//        for (int i = 0; i < T; i++) {
//            int m = in.nextInt();
//            int n = in.nextInt();
//            int[][] matrix = new int[m][n];
//            for (int j = 0; j < m; j++) {
//                for (int k = 0; k < n; k++) {
//                    matrix[j][k] = in.nextInt();
//                }
//            }
//            int[] max = new int[1];
//            Node start = new Node(0);
//            start.Selected = new int[0];
//            Select(matrix, 0, start, max);
//            System.out.println(max[0]);
//        }
//    }
//
//    static void Select(int[][] matrix, int pos, Node root, int[] max) {
//        boolean leftFlag = true;
//        if (pos >= matrix.length * matrix[0].length) {
//            if (root.value > max[0]) {
//                max[0] = root.value;
//            }
//            return;
//        }
//        int cols = matrix[0].length;
//        for (int i = 0; i < root.Selected.length; i++) {
//            if (isNearbyPos(root.Selected[i], pos, cols)) {
//                leftFlag = false;
//                break;
//            }
//        }
//        int[] index = posToIndex(pos,matrix);
//        if (leftFlag) {
//            Node Left = new Node(root.value + matrix[index[0]][index[1]]);
//            root.left = Left;
//            Left.Selected = Arrays.copyOf(root.Selected, root.Selected.length + 1);
//            Left.Selected[root.Selected.length] = pos;
//            Select(matrix, pos + 1, Left, max);
//        }
//
//        Node Right = new Node(root.value);
//        root.right = Right;
//        Right.Selected = Arrays.copyOf(root.Selected, root.Selected.length);
//        Select(matrix, pos + 1, Right, max);
//    }
//
//    static boolean isNearbyPos(int selPos, int curPos, int cols) {
//        int sr = selPos / cols, sc = selPos % cols;
//        int cr = curPos / cols, cc = curPos % cols;
//        return Math.abs(sr - cr) <= 1 && Math.abs(sc - cc) <= 1;
//    }
//
//
//    static int[] posToIndex(int pos, int[][] matrix) {
//        int cols = matrix[0].length;
//        return new int[] { pos / cols, pos % cols };
//    }
//
//
//}
//
//class Node {
//    int[] Selected;
//    int value;
//    Node left;//select
//    Node right;//no select
//
//    public Node(int value) {
//        this.value = value;
//    }
//}
