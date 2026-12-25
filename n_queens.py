def is_safe(queen_row_by_column, row, column):
    for previous_column in range(column):
        previous_row = queen_row_by_column[previous_column]

        same_row = previous_row == row
        same_diagonal = abs(previous_row - row) == abs(previous_column - column)
        if same_row or same_diagonal:
            return False
    return True


def place_queens(queen_row_by_column, column):
    board_size = len(queen_row_by_column)
    if column == board_size:
        return True

    for row in range(board_size):
        if is_safe(queen_row_by_column, row, column):
            queen_row_by_column[column] = row
            if place_queens(queen_row_by_column, column + 1):
                return True
    return False


def print_board(queen_row_by_column):
    board_size = len(queen_row_by_column)
    for row in range(board_size):
        for column in range(board_size):
            if queen_row_by_column[column] == row:
                print("Q", end=" ")
            else:
                print(".", end=" ")
        print()


def main():
    board_size = 4
    queen_row_by_column = [0] * board_size

    if place_queens(queen_row_by_column, 0):
        print(f"One solution for {board_size}-Queens:")
        print_board(queen_row_by_column)
    else:
        print(f"No solution exists for board size {board_size}.")


if __name__ == "__main__":
    main()


# Dry run for a 4 x 4 board:
# 1. Try row 0 in column 0. No safe placement completes the board, so backtrack.
# 2. Try row 1 in column 0.
# 3. Place queens in rows 3, 0, and 2 for columns 1, 2, and 3.
#    None share a row or diagonal.
#
# Row positions by column (0-based): [1, 3, 0, 2]
# Board:
# . Q . .
# . . . Q
# Q . . .
# . . Q .
