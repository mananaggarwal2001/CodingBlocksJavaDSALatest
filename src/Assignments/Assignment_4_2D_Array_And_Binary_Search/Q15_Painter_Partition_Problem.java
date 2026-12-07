package Assignments.Assignment_4_2D_Array_And_Binary_Search;

import java.util.Scanner;

public class Q15_Painter_Partition_Problem {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int k = sc.nextInt(); // number of painters
        int n = sc.nextInt();// number of boards.
        int[] lengthOfEachBoard = new int[n];
        for (int i = 0; i < lengthOfEachBoard.length; i++) {
            lengthOfEachBoard[i] = sc.nextInt();
        }
        outPutTheMinimumTime(lengthOfEachBoard, k);
    }

    private static void outPutTheMinimumTime(int[] lengthOfEachBoard, int k) {
        int low = 1;
        int high = 0;
        for (int element : lengthOfEachBoard) {
            high += element;
            low = Math.max(element, low);
        }
        int ans = 0;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (isItPossible(lengthOfEachBoard, k, mid)) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        System.out.println(ans);
    }

    private static boolean isItPossible(int[] lengthOfEachBoard, int noOfPainters, int givenTime) {
        int sum = 0;
        int countPainters = 1;
        for (int i = 0; i < lengthOfEachBoard.length; i++) {
            if ((sum + lengthOfEachBoard[i]) <= givenTime) {
                sum += lengthOfEachBoard[i];
            } else {
                sum = lengthOfEachBoard[i];
                countPainters++;
                if (countPainters > noOfPainters) {
                    return false;
                }
            }
        }
        return true;
    }
}
