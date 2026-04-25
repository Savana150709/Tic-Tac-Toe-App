package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        class MoveValidationUC5 {
            public static boolean isValidMove(char[][] board, int row, int col) {

                if (row < 0 || row > 2 || col < 0 || col > 2) {
                    return false;
                }
                if (board[row][col] != '-') {
                    return false;
                }

                return true;
            }

            public static void main(String[] args) {

                char[][] board = {
                        {'-', '-', '-'},
                        {'-', 'X', '-'},
                        {'-', '-', '-'}
                };

                int row = 1;
                int col = 1;

                if (isValidMove(board, row, col)) {
                    System.out.println("Move is valid.");
                } else {
                    System.out.println("Invalid move! Try again.");
                }
            }
        }
    }
}
