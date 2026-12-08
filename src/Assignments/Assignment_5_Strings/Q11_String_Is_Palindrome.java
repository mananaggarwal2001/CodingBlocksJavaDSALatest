package Assignments.Assignment_5_Strings;

import java.util.Scanner;

public class Q11_String_Is_Palindrome {
    static void main() {
        Scanner sc = new Scanner(System.in);
        String inputString = sc.next();
        isPalindrome(inputString);
    }

    private static void isPalindrome(String inputString) {
        if (checkPalindrome(inputString)) {
            System.out.println(true);
        } else {
            System.out.println(false);
        }
    }

    private static boolean checkPalindrome(String inputString) {
        int i = 0;
        int j = inputString.length() - 1;
        while (i <= j) {
            if (inputString.charAt(i) != inputString.charAt(j)) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}
