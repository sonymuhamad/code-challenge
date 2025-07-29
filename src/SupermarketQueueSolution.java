import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class SupermarketQueueSolution {

    public static void main(String[] args ){
        int res = solveSuperMarketQueue( new int[]{5,4,3}, 1);
        System.out.println(res);
    }

    public static int solveSuperMarketQueue(int[] customers, int n) {
        int[] arrInt = new int[n];

        for (int i = 0; i < customers.length; i++) {
            int smallestIndex = 0;
            int smallestValue = arrInt[0];

            for (int j = 0; j < arrInt.length; j++) {
                if (arrInt[j] < smallestValue) {
                    smallestValue = arrInt[j];
                    smallestIndex = j;
                }
            }

            int totalValue = smallestValue + customers[i];
            arrInt[smallestIndex] = totalValue;
        }

        int max = arrInt[0];
        for (int i = 0; i < arrInt.length; i++) {
            if (arrInt[i] > max) {
                max = arrInt[i];
            }
        }

        return max;
    }


}
