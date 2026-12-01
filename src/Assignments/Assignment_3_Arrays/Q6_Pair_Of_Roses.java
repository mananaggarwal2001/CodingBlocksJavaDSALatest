package Assignments.Assignment_3_Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class Q6_Pair_Of_Roses {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int testCases = sc.nextInt();
        while (testCases-- > 0) {
            int numberOfRoses = sc.nextInt();
            int[] priceOfRoses = new int[numberOfRoses];
            for (int i = 0; i < priceOfRoses.length; i++) {
                priceOfRoses[i] = sc.nextInt();
            }
            int deepakMoney = sc.nextInt();
            Arrays.sort(priceOfRoses);
            printRosesPrice(priceOfRoses, deepakMoney);
//            System.out.println();
        }
    }

    private static void printRosesPrice(int[] priceOfRoses, int deepakMoney) {
        int minDifference = Integer.MAX_VALUE;
        int rose = 0, rose2 = 0;
        for (int i = 0; i < priceOfRoses.length - 1; i++) {
            for (int j = i + 1; j < priceOfRoses.length; j++) {
                if (priceOfRoses[i] + priceOfRoses[j] == deepakMoney) {
                    if (Math.abs(priceOfRoses[i] - priceOfRoses[j]) < minDifference) {
                        minDifference = Math.abs(priceOfRoses[i] - priceOfRoses[j]);
                        rose = priceOfRoses[i];
                        rose2 = priceOfRoses[j];
                    }
                }
            }
        }
        System.out.println("Deepak should buy roses whose prices are " + rose + " and " + rose2 + ".");
    }
}
