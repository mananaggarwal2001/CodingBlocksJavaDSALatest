package Assignments.Assignment_4_2D_Array_And_Binary_Search;

import java.util.Scanner;

public class Q5_Array_Spiral_Print_Clockwise {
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
        spiralClockwisePrint(matrix);
    }

    private static void spiralClockwisePrint(int[][] matrix) {
        int rStart = 0;
        int rEnd = matrix.length - 1;
        int cStart = 0;
        int cEnd = matrix[0].length - 1;
        int count = 0;
        int totalElements = matrix.length * matrix[0].length;
        while (count < totalElements) {
            for (int i = cStart; count < totalElements && i <= cEnd; i++) {
                System.out.print(matrix[rStart][i] + ", ");
                count++;
            }
            rStart++;
            for (int i = rStart; count < totalElements && i <= rEnd; i++) {
                System.out.print(matrix[i][cEnd] + ", ");
                count++;
            }
            cEnd--;
            for (int i = cEnd; count < totalElements && i >= cStart; i--) {
                System.out.print(matrix[rEnd][i] + ", ");
                count++;
            }
            rEnd--;
            for (int i = rEnd; count < totalElements && i >= rStart; i--) {
                System.out.print(matrix[i][cStart] + ", ");
                count++;
            }
            cStart++;
        }
        System.out.println("END");
    }
}
