package Assignments.Assignment_4_2D_Array_And_Binary_Search;

import java.util.Arrays;
import java.util.Scanner;

public class Q14_Aggressive_Cows {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int c = sc.nextInt();
        int[] positions = new int[n];
        for (int i = 0; i < positions.length; i++) {
            positions[i] = sc.nextInt();
        }
        Arrays.sort(positions);
        findMaximumDistanceBetweenCows(positions, c);
    }

    private static void findMaximumDistanceBetweenCows(int[] positions, int c) {
        int low = 0;
        int high = positions[positions.length - 1] - positions[0];
        int ans = 0;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (isItPossible(positions, c, mid)) {
                ans = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        System.out.println(ans);
    }

    private static boolean isItPossible(int[] positions, int c, int assumedDistance) {
        int noOfPlacedCows = 1;
        int currentPosition = positions[0];
        for (int i = 0; i < positions.length; i++) {
            if (Math.abs(positions[i] - currentPosition) >= assumedDistance) {
                currentPosition = positions[i];
                noOfPlacedCows++;
            }
        }
        return noOfPlacedCows >= c;
    }
}