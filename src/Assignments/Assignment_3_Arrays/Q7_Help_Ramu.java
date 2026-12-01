package Assignments.Assignment_3_Arrays;

import java.util.Scanner;

public class Q7_Help_Ramu {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int TestCases = sc.nextInt();
        while (TestCases-- > 0) {
            int c1 = sc.nextInt();
            int c2 = sc.nextInt();
            int c3 = sc.nextInt();
            int c4 = sc.nextInt();
            int numberOfRichshaws = sc.nextInt();
            int numberOfCabs = sc.nextInt();
            int[] rickshaws = new int[numberOfRichshaws];
            for (int i = 0; i < numberOfRichshaws; i++) {
                rickshaws[i] = sc.nextInt(); // each box will tell me the number of times the ramu is using the rickshaw.
            }
            int[] cabs = new int[numberOfCabs];
            for (int i = 0; i < numberOfCabs; i++) {
                cabs[i] = sc.nextInt(); // each box tell me the number of times the ramu is using the cab.
            }
            helpRamu(c1, c2, c3, c4, rickshaws, cabs);
        }
    }
    private static void helpRamu(int c1, int c2, int c3, int c4, int[] rickshaws, int[] cabs) {
        // min number of rickshaws
        int totalCostOfRickshaws = 0;
        for (int i = 0; i < rickshaws.length; i++) {
            totalCostOfRickshaws += Math.min((rickshaws[i] * c1), c2);
        }
        // min cost of cabs
        int totalCostOfCabs = 0;
        for (int i = 0; i < cabs.length; i++) {
            totalCostOfCabs += Math.min((cabs[i] * c1), c2);
        }
        // for C3 either the cabs will be minimized or the rickshaw will be minimized.
        totalCostOfCabs = Math.min(totalCostOfCabs, c3);
        totalCostOfRickshaws = Math.min(totalCostOfRickshaws, c3);
        int finalSum = totalCostOfCabs + totalCostOfRickshaws;
        finalSum = Math.min(finalSum, c4);
        System.out.println(finalSum);
    }
}
