public class NQueens {

    static boolean isSafe(int[] queenRowByColumn, int row, int column) {
        for (int previousColumn = 0; previousColumn < column; previousColumn++) {
            int previousRow = queenRowByColumn[previousColumn];

            if (previousRow == row
                    || Math.abs(previousRow - row) == Math.abs(previousColumn - column)) {
                return false;
            }
        }
        return true;
    }

    static boolean placeQueens(int[] queenRowByColumn, int column) {
        if (column == queenRowByColumn.length) {
            return true;
        }

        for (int row = 0; row < queenRowByColumn.length; row++) {
            if (isSafe(queenRowByColumn, row, column)) {
                queenRowByColumn[column] = row;
                if (placeQueens(queenRowByColumn, column + 1)) {
                    return true;
                }
            }
        }
        return false;
    }

    static void printBoard(int[] queenRowByColumn) {
        for (int row = 0; row < queenRowByColumn.length; row++) {
            for (int column = 0; column < queenRowByColumn.length; column++) {
                System.out.print(queenRowByColumn[column] == row ? "Q " : ". ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int boardSize = 4;
        int[] queenRowByColumn = new int[boardSize];

        if (placeQueens(queenRowByColumn, 0)) {
            System.out.println("One solution for " + boardSize + "-Queens:");
            printBoard(queenRowByColumn);
        } else {
            System.out.println("No solution exists for board size " + boardSize + ".");
        }
    }
}

/*
Dry run for a 4 x 4 board:
1. Try row 0 in column 0. No safe placement completes the board, so backtrack.
2. Try row 1 in column 0.
3. Place queens in rows 3, 0, and 2 for columns 1, 2, and 3.
   None share a row or diagonal.

Row positions by column (0-based): [1, 3, 0, 2]
Board:
. . Q .
Q . . .
. . . Q
. Q . .
*/
