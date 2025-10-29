import java.util.*;
public class ProblemD {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int cases = scanner.nextInt();
        Arr[] arrs = new Arr[cases];
        for(int i = 0; i < cases; i++){
            arrs[i] = new Arr(scanner.nextInt());
            for(int j = 0; j < arrs[i].size; j++){
                arrs[i].arr[j] = scanner.nextInt();
            }
        }
        for(int i = 0; i < cases; i++){
            System.out.print(arrs[i].findmax());
            if(i != cases -1){
                System.out.println();
            }
        }
    }
}

class Arr{
    int[] arr;
    public int size;
    int[] proarr;
    Arr(int size){
        this.size = size;
        arr = new int[size];
        proarr = new int[size];
    }

    public int findmax(){
        int max = arr[0] - arr[1];
        proarr[0] = arr[0];
        for(int i = 1; i < size-1; i++){
            if(arr[i] > proarr[i - 1]){
                proarr[i] = arr[i];
            }else{
                proarr[i] = proarr[i - 1];
            }
            if(proarr[i] - arr[i+1] > max){
                max = proarr[i] - arr[i+1];
            }
        }
        return max;
    }
}