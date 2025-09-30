import java.util.*;

public class ProblemC {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        scanner.nextLine();

        String[] Line = new String[n];
        Words[] words = new Words[n];

        for(int i = 0; i < n; i++){
            Line[i] = scanner.nextLine();
            words[i] = new Words(Line[i]);
            words[i].HandlerMsg();
        }

        scanner.close();

        for(int i = 0; i < n; i++){
            words[i].printout();
            if(i != n-1){
                System.out.println();
            }
        }
    }
}

class Words{
    String AllWord;
    String[] smallword = new String[13];
    public int[][] index = new int[10][10];
    Words(String word){
        this.AllWord = word;
    }

    public void HandlerMsg(){
        smallword = AllWord.split("\\s+");
        for(int i = 0; i < smallword.length; i++){
            switch(smallword[i].charAt(0)){
                case 'W' :
                    try {
                        smallword[i].charAt(1);
                    }catch (Exception e) {
                        index[5][0]++;
                        break;
                    }
                    index[0][0]++;
                    HandleNum(smallword[i].charAt(1), 0);
                    break;
                case 'T' : index[1][0]++;HandleNum(smallword[i].charAt(1), 1); break;
                case 'Y' : index[2][0]++;HandleNum(smallword[i].charAt(1), 2); break;
                case 'E' : index[3][0]++; break;
                case 'S' : index[4][0]++; break;
                case 'N' : index[6][0]++; break;
                case 'B' : index[7][0]++; break;
                case 'F' : index[8][0]++; break;
                case 'Z' : index[9][0]++; break;
            }
        }
    }

    public void HandleNum(char Num, int No){
        int num = Num - '0';
        index[No][num]++;
    }

    public void printout(){
        for(int i = 0; i < 10; i++){
            char firstword = 0;
            switch (i){
                case 0 : firstword = 'W'; break;
                case 1 : firstword = 'T'; break;
                case 2 : firstword = 'Y'; break;
                case 3 : firstword = 'E'; break;
                case 4 : firstword = 'S'; break;
                case 5 : firstword = 'W'; break;
                case 6 : firstword = 'N'; break;
                case 7 : firstword = 'B'; break;
                case 8 : firstword = 'F'; break;
                case 9 : firstword = 'Z'; break;
                default: break;

            }
            if(i < 3){
                for(int j = 1; j < 10; j++){
                    for(int k = 0; k < index[i][j]; k++){
                        System.out.print(firstword + "" + j + " ");
                    }
                }
            }else{
                for(int k = 0; k < index[i][0]; k++){
                    System.out.print(firstword + " ");
                }
            }
        }
    }
}
