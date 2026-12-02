package Assignments.Assignment_4_2D_Array_And_Binary_Search;

import java.util.Scanner;

public class Q3_Array_Wave_Print_Column_Wise {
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
        printMatrixColumnWave(matrix);
    }

    private static void printMatrixColumnWave(int[][] matrix) {
        for (int j = 0; j < matrix[0].length; j++) {
            for (int i = 0; i < matrix.length; i++) {
                if (j % 2 == 0) {
                    System.out.print(matrix[i][j] + ", ");
                } else {
                    System.out.print(matrix[matrix.length - i - 1][j] + ", ");
                }
            }
        }
        System.out.println("END");
    }
}
