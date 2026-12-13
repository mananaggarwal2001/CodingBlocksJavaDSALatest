package Recursion_3;

public class Board_Path {
    static void main() {
        int n = 4;
        printPath(n, 0, "");
        System.out.println(countPath(n, 0, ""));
    }

    public static void printPath(int n, int curr, String ans) {
        if (curr == n) {
            System.out.println(ans);
            return;
        }
        if (curr > n) {
            return;
        }
        for (int dice = 1; dice <= n; dice++) {
            printPath(n, curr + dice, ans + dice); // this is the recursive call.
        }
//        printPath(n, curr + 1, ans + 1);
//        printPath(n, curr + 2, ans + 2);
//        printPath(n, curr + 3, ans + 3);
    }

    public static int countPath(int n, int curr, String ans) {
        if (curr == n) {
            System.out.println(ans);
            return 1;
        }
        if (curr > n) {
            return 0;
        }
        int count = 0;
        for (int dice = 1; dice <= n; dice++) {
            count += countPath(n, curr + dice, ans + dice); // this is the recursive call.
        }
        return count;
    }
}
