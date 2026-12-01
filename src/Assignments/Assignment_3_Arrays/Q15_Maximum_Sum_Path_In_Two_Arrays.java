package Assignments.Assignment_3_Arrays;

import java.util.Scanner;

public class Q15_Maximum_Sum_Path_In_Two_Arrays {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int testCases = sc.nextInt();
        while (testCases-- > 0) {
            int size1 = sc.nextInt();
            int size2 = sc.nextInt();
            int[] array1 = new int[size1];
            int[] array2 = new int[size2];
            for (int i = 0; i < array1.length; i++) {
                array1[i] = sc.nextInt();
            }
            for (int i = 0; i < array2.length; i++) {
                array2[i] = sc.nextInt();
            }
            findTheMaxSum(array1, array2);
        }
    }

    private static void findTheMaxSum(int[] array1, int[] array2) {
        int pointer1 = 0;
        int pointer2 = 0;
        int sumFirstArray = 0;
        int sumSecondArray = 0;
        int finalSum = 0;
        // I took both the possiblities for finding the maximum sum in each array then add the maximum sum finaloutput.
        while (pointer1 < array1.length && pointer2 < array2.length) {
            if (array1[pointer1] < array2[pointer2]) {
                sumFirstArray += array1[pointer1];
                pointer1++;
            } else if (array2[pointer2] < array1[pointer1]) {
                sumSecondArray += array2[pointer2];
                pointer2++;
            } else {
                finalSum += Math.max(sumFirstArray, sumSecondArray) + array1[pointer1];
                pointer1++;
                pointer2++;
                sumFirstArray = 0;
                sumSecondArray = 0;
            }
        }
        // for remaining length of the array 1
        while (pointer1 < array1.length) {
            finalSum += array1[pointer1];
            pointer1++;
        }
        // for the remaining length of the array 2
        while (pointer2 < array2.length) {
            finalSum += array2[pointer2];
            pointer2++;
        }
        System.out.println(finalSum);
    }
}
