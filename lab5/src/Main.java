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
        int a = '9';
        System.out.println(a);
        String patternStr = "failedf";
        System.out.println(Arrays.toString(kmpNext(patternStr)));
        String S1 = "B.Tang";
        String S2 = "B.Tarjan";
        char[] arr1 = S1.toCharArray();
        char[] arr2 = S2.toCharArray();
//        System.out.println(CheckSucs(arr1,arr2,3));
        long b = Long.MAX_VALUE + 2;
        System.out.println(b);
    }


    static boolean CheckSucs(char[] S1, char[] S2, long subLen) {
        int radix = 139;
        int length1 = S1.length;
        int length2 = S2.length;
        long[] hashMap = new long[length1 - (int) subLen + 1];
        long preHash = 0;
        long hash = 0;
        for (int i = 0; i < subLen; i++) {
            preHash += (long) (S1[i] * Math.pow(radix, subLen - 1 - i));
            hashMap[0] = preHash;
        }
        for (int i = 1; i < length1 - subLen; i++) {
            hash = (hashMap[i - 1] - S1[i - 1] * (long) Math.pow(radix, subLen - 1)) * radix + S1[(int) (i + subLen - 1)];
            hashMap[i] = hash;
        }

        long[] SortedHash = Sort(hashMap);
        preHash = 0;
        for (int i = 0; i < subLen; i++) {
            preHash += (long) (S2[i] * Math.pow(radix, subLen - 1 - i));
            int result = BinarySearch(SortedHash, preHash);
            if (result != -1) {
                return true;
            }
        }
        for (int i = 1; i < length2 - subLen; i++) {
            preHash = (preHash - S2[i - 1] * (long) Math.pow(radix, subLen - 1)) * radix + S2[(int) (i + subLen - 1)];
            int result = BinarySearch(SortedHash, preHash);
            if (result != -1) {
                return true;
            }
        }
        return false;
    }

    public static int BinarySearch(long[] arr, long target) {
        int low = 0;
        int high = arr.length - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (target == arr[mid]) {
                return mid;
            }
            if (target > arr[mid]) {
                low = mid + 1;
            }
            if (target < arr[mid]) {
                high = mid - 1;
            }

        }
        return -1;
    }

    static long[] Sort(long[] arr) {
        if (arr.length == 1) return arr;

        int mid = arr.length / 2;
        long[] left = Arrays.copyOfRange(arr, 0, mid);
        long[] right = Arrays.copyOfRange(arr, mid, arr.length);

        return merge(Sort(left), Sort(right));
    }

    static long[] merge(long[] arr1, long[] arr2) {
        int n = arr1.length;
        int m = arr2.length;
        long[] sortedArr = new long[n + m];
        int j = 0;//arr1
        int k = 0;//arr2
        for (int i = 0; i < m + n; i++) {
            if (j == n) {
                sortedArr[i] = arr2[k];
                k++;
                continue;
            } else if (k == m) {
                sortedArr[i] = arr1[j];
                j++;
                continue;
            }
            if (arr1[j] > arr2[k]) {
                sortedArr[i] = arr2[k];
                k++;
            } else {
                sortedArr[i] = arr1[j];
                j++;
            }
        }
        return sortedArr;
    }

    public static int[] kmpNext(String patternStr) {
        //将 patternStr 转为 字符数组形式
        char[] patternArr = patternStr.toCharArray();

        //预先创建一个next数组，用于存储部分匹配表的每个子串的最长公共前后缀
        int[] next = new int[patternStr.length()];

        /*
            从第一个字符（对应索引为0）开始的子串，如果子串的长度为1，那么肯定最长公共前后缀为0
            因为这唯一的一个字符既是第一个字符，又是最后一个字符，所以前后缀都不存在 -> 最长公共前后缀为0
         */
        next[0] = 0;

        /*
          len有两个作用：
            1. 用于记录当前子串的最长公共前后缀长度
            2. 同时知道当前子串的最长公共前后缀的前缀字符串对应索引 [0,len-1]  <-- 可以拿示例分析一下
         */
        int len = 0;

        //从第二个字符开始遍历，求索引在 [0,i] 的子串的最长公共前后缀长度
        int i = 1;
        while (i < patternArr.length) {
            /*
                1.已经知道了上一个子串 对应索引[0,i-1] 的最长公共前后缀长度为 len
                  的前缀字符串是 索引[0,len-1]，对应相等的后缀字符串是 索引[i-len,i-1]

                2.因此我们可以以 上一个子串的最长公共前后缀字符串 作为拼接参考
                  比较一下 patternArr[len] 与 patternArr[i] 是否相等
             */
            if (patternArr[len] == patternArr[i]) {
                /*
                    1.如果相等即 patternArr[len]==patternArr[i]，
                      那么就可以确定当前子串的最长公共前后缀的
                      前缀字符串是 索引[0,len] ，对应相等的后缀字符串是 索引[i-len,i]

                    2.由于是拼接操作，那么当前子串的最长公共前后缀长度只需要在上一个子串的最长公共前后缀长度的基础上 +1 即可
                      即 next[i] = next[i-1] + 1 ，

                    3.由于 len 是记录的子串的最长公共前后缀长度，对于当前我们所在的代码位置而言
                      len 还是记录的上一个子串的最长公共前后缀长度，因此：
                      next[i] = next[i-1] + 1 等价于 next[i] = ++len
                 */

                // 等价于 next[i] = next[i-1] + 1
                next[i] = ++len;
                //既然找到了索引在[0,i]的子串的最长公共前后缀字符串长度，那就 i+1 去判断以下一个字符结尾的子串的最长公共前后缀长度
                i++;
            } else {
                /*
                    1.如果不相等 patternArr[len]!=patternArr[i]
                      我们想要求当前子串 对应索引[0,i] 的最长公共前后缀长度
                      我们就不能以 上一个子串的最长公共前后缀：前缀字符串pre  后缀字符串post （毫无疑问pre==post） 作为拼接参考

                    2.但可以思考一下：
                      pre的最长公共前缀字符串： 索引 [      0        , next[len-1] )
                      是等于
                      post的最长公共后缀字符串：索引 [ i-next[len-1] ,     i       )

                      则我们 就以 pre的最长公共前缀字符串/post的最长公共后缀字符串 作为拼接参考
                      去判断 pre的最长公共前缀字符串的下一个字符patternArr[next[len-1]] 是否等于 post的最长公共后缀字符串的下一个字符patternArr[i]

                    3.在第 1,2 步分析的基础上
                      我们可以在判断出 patternArr[len]!=patternArr[i] 后，
                      不去执行第二步：patternArr[next[len-1]] 是否等于 patternArr[i]，
                      可以先修改len的值：len = next[len-1]，len就成了 pre的最长公共前缀字符串长度/post的最长公共后缀字符串长度，
                      修改完之后，再去判断下一个字符 是否相等，即 判断 patternArr[len] 是否等于 patternArr[i]
                      仔细观察，这不又是在判断 这个循环中 if-else 语句吗

                    4.关于 len 这个值，在循环开始时我们解释的是：上一个子串的最长公共前后缀字符串的长度
                      但实际上我们在这里改为 len = next[len-1] 表示上一个子串的最长公共前后缀字符串的最长公共前后缀字符串的长度
                      是没有问题的，等价于上一个子串的较小的公共前后缀字符串。
                      既然进入了 else 语句说明字符不相等，就不能以 上一个子串的最长公共前后缀字符串 作为 拼接参考，就应当去缩小参考范围。
                 */
                if (len == 0) {

                    /*
                        len为0说明上一个子串已经没有了公共前后缀字符串
                        则我们没有继续寻找的必要 --> 索引在[0, i]的当前子串的最长公共前后缀字符串长度就是0
                     */
                    next[i] = len;

                    //继续寻找下一个字符串的最长公共前后缀字符串长度
                    i++;

                } else {
                    len = next[len - 1];
                }

            }
        }
        return next;
    }
}

