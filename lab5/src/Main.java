import java.util.Arrays;
import java.util.Random;

/*FSA:
自动匹配算法
  a a b a a a b b 匹配状态
a 1 2 2 4 5 6
b 0 0 3 0 0 3 7 8

KMP:求next[]数组：最长真公共前后缀
abacaba 最长真公共前后缀=aba length=3
abacab l=2
abaca l=1
abac l=0
aba l=1
ab l=0
a l=0

curi
curj

 */
class Main{
    public static void main(String[] args) {

    }

    static int[] getNext(char[] arr){
        int[] next = new int[arr.length];

        next[0] = 0;
        int i = 1;
        int j = 0;

        while (i < arr.length) {
            if(arr[i]==arr[j]){
                next[i] = j+1;
                i++;
                j++;
            }else if(j==0){
                next[i] = 0;
                i++;
            }else{
                j=next[j-1];
            }
        }
        return next;
    }
}

