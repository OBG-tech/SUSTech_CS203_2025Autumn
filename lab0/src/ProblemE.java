import java.util.*;
public class ProblemE {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Rectangular[] recs = new Rectangular[n];
        int[][] arr = new int[n][3];
        for(int i = 0; i < n; i++){
            arr[i][0] = sc.nextInt();
            arr[i][1] = sc.nextInt();
            arr[i][2] = sc.nextInt();
        }

        for(int i = 0; i < n; i++){
            recs[i] = new Rectangular(arr[i][0], arr[i][1], arr[i][2]);
            recs[i].HandleMsg();
        }

        for(int i = 0; i < n; i++){
            recs[i].Print();
            if(i != n - 1){
                System.out.println();
            }
        }
    }
}

class Rectangular{
    int length;
    int width;
    int height;
    int outlength;
    int outhight;
    int[][] outMatrix; // length * hight
    Rectangular(int length,int width, int height){
        this.length = length;
        this.width = width;
        this.height = height;
        this.outlength = 2 * (length + width) + 1;
        this.outhight = 2 * (width + height) + 1;
        outMatrix = new int[outhight][outlength];
        for(int i = 0; i < outMatrix.length; i++){
            for(int j = 0; j < outMatrix[i].length; j++){
                outMatrix[i][j] = 6;
            }
        }
    }

    public void HandleMsg(){
        for(int i = 0; i < width * 2; i++){//
            for(int j = 0; j < width * 2 - i; j++){
                outMatrix[i][j] = 0;
                outMatrix[outhight - i - 1][outlength - j - 1] = 0;
            }
        }

        for(int i = 0; i < outhight; i = i + 2){//
            for(int j = 0; j < outlength; j = j + 2){
                if(outMatrix[i][j] != 0){
                    outMatrix[i][j] = 1;
                }
            }
        }

        for(int i = 0; i < height; i++){//
            for(int j = 0; j < width; j++){
                outMatrix[2 * i + 2 + j * 2][outlength - 2 - (2 * j)] = 0;
                outMatrix[(2 * i + 2 + j * 2) - 1][(outlength - 2 - (2 * j)) + 1] = 3;
            }
        }

        for(int i = 0; i < outhight; i = i + 2){//
            for(int j = 0; j < outlength; j++){
                if(outMatrix[i][j] == 6){
                    outMatrix[i][j] = 2;
                }
            }
        }

        for(int i = 0; i < height; i++){//
            for(int j = 0; j <= length; j++){
                outMatrix[outhight - 2 - 2 * i][2 * j] = 3;
                if(j != length){
                    outMatrix[outhight - 2 - 2 * i][2 * j + 1] = 0;
                }
            }
        }

        for(int i = 0; i < width; i++){
            for(int j = 0; j < length; j++){
                outMatrix[1 + 2 * i][outlength - 3 - 2 * j - 2 * i] = 0;
            }
        }
    }

    public void Print(){
        for(int i = 0; i < outMatrix.length; i++){
            for(int j = 0; j < outMatrix[i].length; j++){
                String printout;
                switch (outMatrix[i][j]){
                    case 0 : printout = "."; break;
                    case 1 : printout = "+"; break;
                    case 2 : printout = "-"; break;
                    case 3 : printout = "|"; break;
                    case 6 : printout = "/"; break;
                    default: printout = " "; break;
                }
                System.out.print(printout);
//                System.out.print(outMatrix[i][j]);
            }
            if(i != outMatrix.length - 1){
                System.out.println();
            }
        }
    }
}
