package Assignments.Assignment_3_Arrays;

import java.util.Scanner;

public class Q14_Rain_Water_Trapping {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int testCases = sc.nextInt();
        while (testCases-- > 0) {
            int size = sc.nextInt();
            int[] towersInput = new int[size];
            for (int i = 0; i < towersInput.length; i++) {
                towersInput[i] = sc.nextInt();
            }
            rainWaterTrapping(towersInput);
        }
    }

    private static void rainWaterTrapping(int[] towersInput) {
        int[] leftArray = new int[towersInput.length];
        leftArray[0] = towersInput[0];
        for (int i = 1; i < towersInput.length; i++) {
            leftArray[i] = Math.max(leftArray[i - 1], towersInput[i]);
        }
        int[] rightArray = new int[towersInput.length];
        rightArray[rightArray.length - 1] = towersInput[towersInput.length - 1];
        for (int i = towersInput.length - 2; i >= 0; i--) {
            rightArray[i] = Math.max(rightArray[i + 1], towersInput[i]);
        }
        int sum = 0;
        for (int i = 0; i < towersInput.length; i++) {
            sum += (Math.min(leftArray[i], rightArray[i]) - towersInput[i]);
        }
        System.out.println(sum);
    }
}
