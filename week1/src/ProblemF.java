import java.util.*;
public class ProblemF {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        scanner.nextLine();

        String[] Line = new String[n];
        Mahhjong[] mj = new Mahhjong[n];
        for(int i = 0; i < n; i++){
            Line[i] = scanner.nextLine();
            mj[i] = new Mahhjong(Line[i]);
            mj[i].HandlerMsg();
        }

//        for(int i = 0; i < n; i++){
//            if(mj[i].iswin){
//                System.out.print("Blessing of Heaven");
//            }else{
//                System.out.print("Bad luck");
//            }
//            if(i != n-1){
//                System.out.println();
//            }
//        }

        for(int i = 0; i < n; i++){
            mj[i].Print();
            System.out.println();
        }
    }
}

class Mahhjong{
    String All;
    String[] single = new String[14];
    int[][] initSortedSingle = new int[4][10];
    int[][] SortedSingle;
    int[] spacialIndex = new int[4];
    boolean iswin;
    Mahhjong(String all){
        this.All = all;
        for (int i = 0; i < 14; i++) {
            int startIndex = i * 2;
            int endIndex = startIndex + 2;
            single[i] = All.substring(startIndex, endIndex);
            single[i] = swapChars(single[i], 0, 1);
        }
        SortedSingle = Sort(single);
        for(int i = 0; i < 4; i++){
            for(int j = 0; j < 10; j++){
                this.initSortedSingle[i][j] = this.SortedSingle[i][j];
            }
        }
    }

    public void HandlerMsg(){
        for(int i = 0; i < 4; i++){
            for(int j = 0; j < 10; j++){
                SortedSingle[i][j] = initSortedSingle[i][j];
            }
        }
        iswin = CheckIfWin(SortedSingle, spacialIndex);
    }

    public static boolean CheckIfWin(int[][] SortedSingle, int[] spacialIndex){
        for(int round = 0; round < 4; ++round) {
            for(int i = 0; i < 4; i++){
                for(int j = 1; j < 10; j++){
                    if((j == 1 && SortedSingle[i][j] == 2 && SortedSingle[i][j + 1] == 0) ||
                            (j == 9 && SortedSingle[i][j] == 2 && SortedSingle[i][j - 1] == 0) ||
                            (j > 1 && j < 9 && SortedSingle[i][j] == 2 && SortedSingle[i][j + 1] == 0 && SortedSingle[i][j - 1] == 0)
                    && j != spacialIndex[0] && j != spacialIndex[1] && j != spacialIndex[2] && j != spacialIndex[3]){
                        SortedSingle[i][0] -= 2;
                        SortedSingle[i][j] = 0;
                        spacialIndex[round] = j;
                    }else if(SortedSingle[i][j] > 2
                            && (SortedSingle[i][Math.min(j + 1, 9)] != 0 || SortedSingle[i][Math.max(j - 1, 1)] != 0)
                            && j != spacialIndex[0] && j != spacialIndex[1] && j != spacialIndex[2] && j != spacialIndex[3]){
                        SortedSingle[i][0] -= 2;
                        SortedSingle[i][j] -= 2;
                        spacialIndex[round] = j;
                    }
                }
            }

            for(int tick = 0; tick < 10; tick++) {//run 10 times
                for (int i = 0; i < 4; i++) {
                    for (int j = 1; j < 8; j++) {
                        if (SortedSingle[i][j] != 0 && SortedSingle[i][j + 1] != 0 && SortedSingle[i][j + 2] != 0) {
                            SortedSingle[i][j]--;
                            SortedSingle[i][j + 1]--;
                            SortedSingle[i][j + 2]--;
                            SortedSingle[i][0] -= 3;
                        }

                    }
                }

                for (int i = 0; i < 4; i++) {
                    for (int j = 1; j < 10; j++) {
                        if (SortedSingle[i][j] == 3) {
                            SortedSingle[i][j] -= 3;
                            SortedSingle[i][0] -= 3;
                        }
                    }
                }
            }
            if((SortedSingle[0][0] == 0) && (SortedSingle[1][0] == 0) && (SortedSingle[2][0] == 0) && (SortedSingle[3][0] == 0)){
                return true;
            }
        }
        return false;
    }

    public static int[][] Sort(String[] smallword){
        int[][] index = new int[4][10];
        for(int i = 0; i < smallword.length; i++){
            switch(smallword[i].charAt(0)){
                case 'w' : index[0][0]++;HandleNum(index, smallword[i].charAt(1), 0); break;
                case 'b' : index[1][0]++;HandleNum(index, smallword[i].charAt(1), 1); break;
                case 's' : index[2][0]++;HandleNum(index, smallword[i].charAt(1), 2); break;
                case 'z' : index[3][0]++;HandleNum(index, smallword[i].charAt(1), 3); break;
            }
        }
        return index;
    }

    public static void HandleNum(int[][]index, char Num, int No){
        int num = Num - '0';
        index[No][num]++;
    }

    public void Print(){
        for(int i = 0; i < 4; i++){
            for(int j = 0; j < 10; j++){
                System.out.print(SortedSingle[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static String swapChars(String str, int index1, int index2) {
        char[] charArray = str.toCharArray();
        char temp = charArray[index1];
        charArray[index1] = charArray[index2];
        charArray[index2] = temp;

        return new String(charArray);
    }
}

//1
//1s2s3s2s3s4s3s4s5s9s9s9s8s8s
