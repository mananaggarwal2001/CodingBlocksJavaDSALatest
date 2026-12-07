package Assignments.Assignment_4_2D_Array_And_Binary_Search;

import java.util.Scanner;

public class Q13_Find_Square_Root {
    static void main() {
        Scanner sc = new Scanner(System.in);
        long inputNumber = sc.nextLong();
        findSqrt(inputNumber);
    }

    private static void findSqrt(long inputNumber) {
        long low = 0;
        long high = inputNumber;
        long finalAns = Integer.MIN_VALUE;
        while (low <= high) {
            long mid = low + (high - low) / 2;
            if (mid * mid <= inputNumber) {
                finalAns = mid; // problem of range will occur in this problem so take care of this.
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        System.out.println(finalAns);
    }
}