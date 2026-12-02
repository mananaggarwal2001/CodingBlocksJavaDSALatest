package Assignments.Assignment_4_2D_Array_And_Binary_Search;

import java.util.Scanner;

public class Q4_Matrix_Search {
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
        int targetElement = sc.nextInt();
        matrixSearch(matrix, targetElement);
    }

    private static void matrixSearch(int[][] matrix, int target) {
        int i = 0;
        int j = matrix[0].length - 1;
        while (i < matrix.length && j > -1) {
            if (matrix[i][j] == target) {
                System.out.println(1);
                return;
            }
            if (matrix[i][j] < target) {
                i++;
            } else {
                j--;
            }
        }
        System.out.println(0);
    }
}
