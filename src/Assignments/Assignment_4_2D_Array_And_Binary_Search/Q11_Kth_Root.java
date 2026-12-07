package Assignments.Assignment_4_2D_Array_And_Binary_Search;

import java.util.Scanner;

public class Q11_Kth_Root {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int testCases = sc.nextInt();
        while (testCases-- > 0) {
            long n = sc.nextLong();
            long k = sc.nextLong();
            findInteger(n, k);
        }
    }

    private static void findInteger(long n, long k) {
        long ans = 0;
        long low = 1;
        long high = n;
        while (low <= high) {
            long mid = (low) + (high - low) / 2;
            if (Math.pow(mid, k) <= n) {
                ans = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        System.out.println(ans);

    }
}