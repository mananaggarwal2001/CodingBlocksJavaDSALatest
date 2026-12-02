package Assignments.Assignment_4_2D_Array_And_Binary_Search;

import java.util.Scanner;

public class Q1_Arrays_Wave_Print_Row_Wise {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int row = sc.nextInt();
        int column = sc.nextInt();
        int[][] matrix = new int[row][column];
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }
        printMatrixWaveForm(matrix);
    }

    private static void printMatrixWaveForm(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                if (i % 2 == 0) {
                    System.out.print(matrix[i][j] + ", ");
                } else {
                    System.out.print(matrix[i][matrix[0].length - j - 1] + ", ");
                }
            }
        }
        System.out.print("END");
    }
}