package Assignments.Assignment_4_2D_Array_And_Binary_Search;

import java.util.Scanner;

public class Q2_Array_Spiral_Print_Anti_Clockwise {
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
        printMatrixAntiClockWiseForm(matrix);
    }

    private static void printMatrixAntiClockWiseForm(int[][] matrix) {
        int rStart = 0;
        int rEnd = matrix.length - 1;
        int cStart = 0;
        int cEnd = matrix[0].length - 1;
        int totalElements = matrix.length * matrix[0].length;
        int count = 0;
        while (count < totalElements) {
            for (int i = rStart; i <= rEnd; i++) {
                System.out.print(matrix[i][cStart] + ", ");
                count++;
            }
            cStart++;
            for (int i = cStart; i <= cEnd; i++) {
                System.out.print(matrix[rEnd][i] + ", ");
                count++;
            }
            rEnd--;
            for (int i = rEnd; i >= rStart; i--) {
                System.out.print(matrix[i][cEnd] + ", ");
                count++;
            }
            cEnd--;
            for (int i = cEnd; i >= cStart; i--) {
                System.out.print(matrix[rStart][i] + ", ");
                count++;
            }
            rStart++;
        }
        System.out.println("END");
    }
}
