//import java.io.*;
//import java.util.*;
//
//public class problemE {
//    public static void main(String[] args) {
////        Scanner in = new Scanner(System.in);
//        QReader in = new QReader();
//        QWriter out = new QWriter();
//
//        while (in.hasNext()) {
//            Runing run = new Runing(in.nextInt(), in.nextInt(), in.nextInt());
//            for (int i = 0; i < run.places; i++) {
//                run.setDistance(i, in.nextInt());
//            }
//            run.backupDistance();
////            System.out.println();
//            System.out.println(run.Handler());
//        }
////        in.close();
//    }
//}
//
//class Runing {
//    int runingLength;
//    int places;
//    int racers;
//    int distance[];
//    int chaDistance[][];
//    int sortedChaDistance[][];
//    float avgs[];
//    int target[];
//
//    Runing(int runingLength, int places, int racers) {
//        this.runingLength = runingLength;
//        this.places = places;
//        this.racers = racers;
//        distance = new int[places];
//        avgs = new float[racers - 1];
//        target = new int[racers - 1];
//        chaDistance = new int[places + 1][2];// 0:distance 1:index
//        sortedChaDistance = new int[places + 1][2];
//    }
//
//    public void setDistance(int index, int dis) {
//        distance[index] = dis;
//    }
//
//    public void backupDistance() {
//        Arrays.sort(distance);
//        for (int i = 0; i < chaDistance.length; i++) {
//            if (i == 0) {
//                chaDistance[i][0] = distance[0];
//                chaDistance[i][1] = i;
//            } else if (i == chaDistance.length - 1) {
//                chaDistance[i][0] = runingLength - distance[distance.length - 1];
//                chaDistance[i][1] = i;
//            } else {
//                chaDistance[i][0] = distance[i] - distance[i - 1];
//                chaDistance[i][1] = i;
//            }
//        }
//        for (int i = 0; i < sortedChaDistance.length; i++) {
//            sortedChaDistance[i][0] = chaDistance[i][0];
//            sortedChaDistance[i][1] = chaDistance[i][1];
//        }
//    }
//
//    public int Handler() {
//        mergeSort(sortedChaDistance,0 ,sortedChaDistance.length - 1);
//        for (int i = 0; i < distance.length + 1 - racers; i++) {
//            int[] min = sortedChaDistance[i];
//            if (min[1] == 0) {
//                chaDistance[1][0] += min[0];
//                chaDistance[0][0] = Integer.MAX_VALUE;
//            } else if (min[1] == chaDistance.length - 1) {
//                chaDistance[chaDistance.length - 2][0] += min[0];
//                chaDistance[chaDistance.length - 1][0] = Integer.MAX_VALUE;
//            } else {
//                if (chaDistance[min[1] - 1][0] < chaDistance[min[1] + 1][0]) {
//                    chaDistance[min[1] - 1][0] += min[0];
//                    chaDistance[min[1]][0] = Integer.MAX_VALUE;
//                } else {
//                    chaDistance[min[1] + 1][0] += min[0];
//                    chaDistance[min[1]][0] = Integer.MAX_VALUE;
//                }
//            }
//        }
//        int max = 0;
//        for (int i = 0; i < chaDistance.length; i++) {
//            if (chaDistance[i][0] != Integer.MAX_VALUE && chaDistance[i][0] > max) {
//                max = chaDistance[i][0];
//            }
//        }
//        return max;
//    }
//
//    public static void mergeSort(int[][] array, int start, int end) {
//        if (start < end) {
//            int mid = (start + end) / 2;
//            mergeSort(array, start, mid);
//            mergeSort(array, mid + 1, end);
//            merge(array, start, mid, end);
//        }
//    }
//
//    private static void merge(int[][] array, int start, int mid, int end) {
//        int[][] temp = new int[end - start + 1][2];
//        int i = start, j = mid + 1, k = 0;
//        while (i <= mid && j <= end) {
//            if (array[i][0] <= array[j][0]) {
//                temp[k++] = array[i++];
//            } else {
//                temp[k++] = array[j++];
//            }
//        }
//        while (i <= mid) {
//            temp[k++] = array[i++];
//        }
//        while (j <= end) {
//            temp[k++] = array[j++];
//        }
//        for (int x = 0; x < temp.length; x++) {
//            array[start + x] = temp[x];
//        }
//    }
//};
//
////class QReader {
////    private BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
////    private StringTokenizer tokenizer = new StringTokenizer("");
////
////    private String innerNextLine() {
////        try {
////            return reader.readLine();
////        } catch (IOException e) {
////            return null;
////        }
////    }
////
////    public boolean hasNext() {
////        while (!tokenizer.hasMoreTokens()) {
////            String nextLine = innerNextLine();
////            if (nextLine == null) {
////                return false;
////            }
////            tokenizer = new StringTokenizer(nextLine);
////        }
////        return true;
////    }
////
////    public String nextLine() {
////        tokenizer = new StringTokenizer("");
////        return innerNextLine();
////    }
////
////    public String next() {
////        hasNext();
////        return tokenizer.nextToken();
////    }
////
////    public int nextInt() {
////        return Integer.parseInt(next());
////    }
////
////    public long nextLong() {
////        return Long.parseLong(next());
////    }
////}
////
////class QWriter implements Closeable {
////    private BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));
////
////    public void print(Object object) {
////        try {
////            writer.write(object.toString());
////        } catch (IOException e) {
////            return;
////        }
////    }
////
////    public void println(Object object) {
////        try {
////            writer.write(object.toString());
////            writer.write("\n");
////        } catch (IOException e) {
////            return;
////        }
////    }
////
////    @Override
////    public void close() {
////        try {
////            writer.close();
////        } catch (IOException e) {
////            return;
////        }
////    }
////}