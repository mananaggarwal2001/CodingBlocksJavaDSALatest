package Assignments.Assignment_4_2D_Array_And_Binary_Search;

import java.util.Scanner;

public class Q17_Column_With_Maximum_Sum_In_Matrix {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[][] columnMatrix = new int[size][size];
        for (int i = 0; i < columnMatrix.length; i++) {
            for (int j = 0; j < columnMatrix.length; j++) {
                columnMatrix[i][j] = sc.nextInt();
            }
        }
        printMaxSumWithIndex(columnMatrix);
    }

    private static void printMaxSumWithIndex(int[][] columnMatrix) {
        int finalSum = Integer.MIN_VALUE;
        int position = 0;
        for (int i = 0; i < columnMatrix.length; i++) {
            int sum = 0;
            for (int j = 0; j < columnMatrix.length; j++) {
                sum += columnMatrix[j][i];
            }
            if (sum > finalSum) {
                finalSum = sum;
                position = i;
            }
        }
        System.out.print((position + 1) + " " + finalSum);
    }
}
