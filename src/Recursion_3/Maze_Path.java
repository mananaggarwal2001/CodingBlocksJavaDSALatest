package Recursion_3;

public class Maze_Path {
    static void main() {
        int row = 3;
        int column = 4;
        // isme 2D array ki koi zarurat nhi hain.
//        bparth(row - 1, column - 1, "");
        bparth2(0, 0, row - 1, column - 1, "");
    }

    private static void bparth(int row, int column, String ans) {
        if (row < 0 || column < 0) {
            return;
        }
        if (row == 0 && column == 0) {
            System.out.println(ans);
            return;
        }
        bparth(row - 1, column, ans + "V");
        bparth(row, column - 1, ans + "H");
    }
    // cc-> current column
    // cr--> current row
    // er--> end row
    // ec--> end column.
    private static void bparth2(int cr, int cc, int er, int ec, String ans) {
        if (cr > er || cc > ec) {
            return;
        }
        if (cr == er && cc == ec) {
            System.out.println(ans);
            return;
        }
        bparth2(cr + 1, cc, er, ec, ans + "V");
        bparth2(cr, cc + 1, er, ec, ans + "H");
    }
}
