package Assignments.Assignment_4_2D_Array_And_Binary_Search;

import java.util.Scanner;

public class Q16_Book_Allocation_Problem {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int testCases = sc.nextInt();
        while (testCases-- > 0) {
            int numberOfBooks = sc.nextInt();
            int numberOfStudents = sc.nextInt();
            int[] books = new int[numberOfBooks];
            for (int i = 0; i < books.length; i++) {
                books[i] = sc.nextInt();
            }
            printMaximumNumberOfPages(books, numberOfStudents);
        }
    }

    private static void printMaximumNumberOfPages(int[] books, int numberOfStudents) {
        int low = 0;
        int high = 0;
        int ans = 0;
        for (int i = 0; i < books.length; i++) {
            high += books[i];
            low = Math.max(low, books[i]); // if number of student is only 1 then he will read the largest book possible.
        }
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (isItPossible(books, numberOfStudents, mid)) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        System.out.println(ans);
    }

    private static boolean isItPossible(int[] books, int numberOfStudents, int givenPages) {
        // preparation for the first student.
        int currentStudent = 1;
        int numberOfPages = 0;
        for (int i = 0; i < books.length; i++) {
            if ((numberOfPages + books[i]) <= givenPages) {
                numberOfPages += books[i];
            } else {
                numberOfPages = books[i];
                currentStudent++;
                if (currentStudent > numberOfStudents) return false;
            }
        }
        return true;
    }
}
