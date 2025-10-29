import java.io.*;
import java.util.*;

public class Main{
    public static void main(String[] args) {
        QReader in = new QReader();
        QWriter out = new QWriter();
        // Scanner in = new Scanner(System.in);

        int[] Neko = new int[2];
        int[] Eve = new int[2];
        int Sequence;
        String S;
        for (int i = 0; i < 2; i++) {
            Eve[i] = in.nextInt();
        }
        for (int i = 0; i < 2; i++) {
            Neko[i] = in.nextInt();
        }
        Sequence = in.nextInt();
        S = in.next();
        char arr[] = S.toCharArray();

        Neko[0] -= Eve[0];
        Neko[1] -= Eve[1];
        long process = ProcessMsg(Neko, Sequence, arr);
        out.println(process);
        out.close();
    }

    static long ProcessMsg(int[] Neko, int Sequence, char[] S) {
        int[] initNeko = new int[2];
        for (int i = 0; i < 2; i++) {
            initNeko[i] = Neko[i];
        }
        int[][] direction = new int[S.length][2];
        int[] periodDirection = new int[2];
        for (int i = 0; i < S.length; i++) {
            if (S[i] == 'U') {
                direction[i][0] = 0;
                direction[i][1] = 1;
            } else if (S[i] == 'D') {
                direction[i][0] = 0;
                direction[i][1] = -1;
            } else if (S[i] == 'L') {
                direction[i][0] = -1;
                direction[i][1] = 0;
            } else if (S[i] == 'R') {
                direction[i][0] = 1;
                direction[i][1] = 0;
            }
            Neko[0] += direction[i][0];
            Neko[1] += direction[i][1];

            periodDirection[0] += direction[i][0];
            periodDirection[1] += direction[i][1];

            if (Math.abs(Neko[0]) + Math.abs(Neko[1]) == i + 1) {
                return (long) (i + 1);
            }
        }

        int[] cha = new int[2];
        cha[0] = Neko[0] - initNeko[0];
        cha[1] = Neko[1] - initNeko[1];
        if (Math.abs(cha[0]) + Math.abs(cha[1]) >= Sequence
                && Math.abs(Neko[0]) + Math.abs(Neko[1]) >= Math.abs(initNeko[0]) + Math.abs(initNeko[1])) {
            return (long) -1;
        }

        if (Math.abs(periodDirection[0]) + Math.abs(periodDirection[1]) < Sequence
                || Math.abs(Neko[0]) + Math.abs(Neko[1]) < Math.abs(initNeko[0]) +
                Math.abs(initNeko[1])) {
            long right = Integer.MAX_VALUE;
            return FindMid(Neko, initNeko, periodDirection, direction, 1, right,Sequence);
        }

        return -1;
        // int i = 0;
        // while (true) {
        // Neko[0] += direction[i % Sequence][0];
        // Neko[1] += direction[i % Sequence][1];
        // int times = i + Sequence + 1;
        // System.out.println(times + " " + Neko[0] + " " + Neko[1]);
        // if (Math.abs(Neko[0]) + Math.abs(Neko[1]) <= times) {
        // return times;
        // }
        // }
    }

    static long FindMid(int[] Neko, int[] initNeko, int[] periodDirection, int[][] direction, long left, long right,
                        int Sequence) {
        while (left < right) {
            Neko[0] = initNeko[0];
            Neko[1] = initNeko[1];

            long mid = (left + right) / 2;
            long beishu = mid / Sequence;
            long yushu = (mid % Sequence);

            Neko[0] += beishu * periodDirection[0];
            Neko[1] += beishu * periodDirection[1];

            for (int i = 0; i < yushu; i++) {
                Neko[0] += direction[i][0];
                Neko[1] += direction[i][1];
            }

            if (Math.abs(Neko[0]) + Math.abs(Neko[1]) <= mid) {
                right = mid;
            } else {
                left = mid + 1;
            }
            // System.out.println(left + " " + right);
        }
        return left;
    }
}