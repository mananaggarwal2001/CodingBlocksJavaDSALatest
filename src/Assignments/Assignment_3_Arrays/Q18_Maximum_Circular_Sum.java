package Assignments.Assignment_3_Arrays;

import java.util.Scanner;

public class Q18_Maximum_Circular_Sum {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int testCases = sc.nextInt();
        while (testCases-- > 0) {
            int size = sc.nextInt();
            int[] elementArray = new int[size];
            for (int i = 0; i < elementArray.length; i++) {
                elementArray[i] = sc.nextInt();
            }
            circularSumMax(elementArray);
        }
    }

    private static void circularSumMax(int[] arr) {
        int total = 0;
        int curMax = 0, maxSum = Integer.MIN_VALUE;
        int curMin = 0, minSum = Integer.MAX_VALUE;

        for (int x : arr) {
            total += x;

            curMax = Math.max(x, curMax + x);
            maxSum = Math.max(maxSum, curMax);

            curMin = Math.min(x, curMin + x);
            minSum = Math.min(minSum, curMin);
        }

        // all negative: wrapping would mean taking nothing, so use plain Kadane
        int answer = (maxSum < 0) ? maxSum : Math.max(maxSum, total - minSum);
        System.out.println(answer);
    }
}
