package Assignments.Assignment_4_2D_Array_And_Binary_Search;

import java.util.Scanner;

public class Q12_Murthal_Pratha {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int prathas = sc.nextInt();
        int cooks = sc.nextInt();
        int[] rank = new int[cooks];
        for (int i = 0; i < rank.length; i++) {
            rank[i] = sc.nextInt();
        }
        maximumTimeTaken(prathas, rank);
    }

    private static void maximumTimeTaken(int prathas, int[] rank) {
        int low = 1;
        int maxValue = Integer.MIN_VALUE;
        for (int element : rank) {
            maxValue = Math.max(element, maxValue);
        }
        int high = ((prathas) * (prathas + 1)) / 2 * maxValue;
        int ans = 0;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (checkTime(mid, prathas, rank)) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        System.out.println(ans);
    }

    private static boolean checkTime(int mid, int prathas, int[] rank) {
        int sum = 0;
        int countPrathas = 1;
        int rankPointer = 0;
        int finalCountPrathas = 0;
        while (true) {
            if (rankPointer == rank.length) {
                break;
            } else if (sum + (countPrathas * rank[rankPointer]) <= mid) {
                sum += countPrathas * rank[rankPointer];
                countPrathas++;
                finalCountPrathas++;
            } else {
                rankPointer++;
                countPrathas = 1;
                sum = 0;
            }
        }
        return finalCountPrathas >= prathas;
    }
}
