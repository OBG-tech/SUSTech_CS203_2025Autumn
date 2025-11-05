import java.io.*;
import java.util.*;

public class ProblemF {
    public static void main(String[] args) {
//        QReader in = new QReader();
        QWriter out = new QWriter();
        Random in = new Random();

        int k = in.nextInt(100000);
        int n = in.nextInt(100000)+1;
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = in.nextInt(100000);
        }

        int[] minList = new int[300000001];
        int maxFront = 0;
        int maxRear = 0;
        int[] maxList = new int[300000001];
        int minFront = 0;
        int minRear = 0;
        int[] length = new int[n];
        int count = 1;
        //first
        minList[minRear++] = arr[0];
        maxList[maxRear++] = arr[0];

        for (int i = 1; i < n; i++) {
            while ((Math.abs(arr[i] - minList[minFront]) > k && minRear != minFront)
                    || (Math.abs(arr[i] - maxList[maxFront]) > k && maxRear != maxFront)) {
                boolean flag1 = false;
                boolean flag2 = false;
                if (Math.abs(arr[i] - minList[minFront]) > k) {
                    minFront++;
                    count--;
                    flag1 = true;
                }
                if (Math.abs(arr[i] - maxList[maxFront]) > k) {
                    maxFront++;
                    count--;
                    flag2 = true;
                }
                if (flag1 && flag2 && minList[minFront - 1] == maxList[maxFront - 1]) {
                    count++;
                }
            }
            count++;

            //update minList
            while (minRear != minFront && minList[minRear - 1] > arr[i]) {
                minList[--minRear] = 0;
            }
            minList[minRear++] = arr[i];

            while (maxRear != maxFront && maxList[maxRear - 1] < arr[i]) {
                maxList[--maxRear] = 0;
            }
            maxList[maxRear++] = arr[i];

            length[i] = count;
        }
        int max = 0;
        for(int i = 0; i < n; i++){
            if(length[i] > max){
                max = length[i];
            }
        }
        out.println(max);
        out.close();
    }
}

class QReader {
    private BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    private StringTokenizer tokenizer = new StringTokenizer("");

    private String innerNextLine() {
        try {
            return reader.readLine();
        } catch (IOException e) {
            return null;
        }
    }

    public boolean hasNext() {
        while (!tokenizer.hasMoreTokens()) {
            String nextLine = innerNextLine();
            if (nextLine == null) {
                return false;
            }
            tokenizer = new StringTokenizer(nextLine);
        }
        return true;
    }

    public String nextLine() {
        tokenizer = new StringTokenizer("");
        return innerNextLine();
    }

    public String next() {
        hasNext();
        return tokenizer.nextToken();
    }

    public int nextInt() {
        return Integer.parseInt(next());
    }

    public long nextLong() {
        return Long.parseLong(next());
    }
}

class QWriter implements Closeable {
    private BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

    public void print(Object object) {
        try {
            writer.write(object.toString());
        } catch (IOException e) {
            return;
        }
    }

    public void println(Object object) {
        try {
            writer.write(object.toString());
            writer.write("\n");
        } catch (IOException e) {
            return;
        }
    }

    @Override
    public void close() {
        try {
            writer.close();
        } catch (IOException e) {
            return;
        }
    }
}