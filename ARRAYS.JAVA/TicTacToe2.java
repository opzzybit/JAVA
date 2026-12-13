import java.util.Scanner;

public class TicTacToe2 {
    public static void main(String[] args) {
        String playAgain;

        do {
            char[][] board = {
                {'1', '2', '3'},
                {'4', '5', '6'},
                {'7', '8', '9'}
            };
            
            Scanner input = new Scanner(System.in);
            char currentPlayer = 'X';
            int moves = 0;
            boolean hasWon = false;

            while (moves < 9) {
                for (int row = 0; row < board.length; row++) {
                    for (int column = 0; column < board[row].length; column++) {
                        System.out.print(" " + board[row][column] + " ");
                        if (column < 2) {
                            System.out.print("|");
                        }
                    }
                    System.out.println();
                    if (row < 2) {
                        System.out.println("---+---+---");
                    }
                }

                System.out.print("Player " + currentPlayer + ", choose a number (1-9): ");
                int choice = input.nextInt();

                if (choice < 1 || choice > 9) {
                    System.out.println("Error: Choose a number between 1 and 9.");
                    continue;
                }

                int row = (choice - 1) / 3;
                int column = (choice - 1) % 3;

                if (board[row][column] == 'X' || board[row][column] == 'O') {
                    System.out.println("Error: That spot is already taken! Try again.");
                    continue;
                }

                board[row][column] = currentPlayer;
                moves++;

                for (int index = 0; index < 3; index++) {
                    if (board[index][0] == currentPlayer && board[index][1] == currentPlayer && board[index][2] == currentPlayer) {
                        hasWon = true;
                    }
                    if (board[0][index] == currentPlayer && board[1][index] == currentPlayer && board[2][index] == currentPlayer) {
                        hasWon = true;
                    }
                }

                if (board[0][0] == currentPlayer && board[1][1] == currentPlayer && board[2][2] == currentPlayer) {
                    hasWon = true;
                }
                if (board[0][2] == currentPlayer && board[1][1] == currentPlayer && board[2][0] == currentPlayer) {
                    hasWon = true;
                }

                if (hasWon) {
                    for (int boardRow = 0; boardRow < board.length; boardRow++) {
                        for (int boardColumn = 0; boardColumn < board[boardRow].length; boardColumn++) {
                            System.out.print(" " + board[boardRow][boardColumn] + " ");
                            if (boardColumn < 2) {
                                System.out.print("|");
                            }
                        }
                        System.out.println();
                        if (boardRow < 2) {
                            System.out.println("---+---+---");
                        }
                    }
                    System.out.println("Player " + currentPlayer + " has won the match!");
                    break;
                }

                if (currentPlayer == 'X') {
                    currentPlayer = 'O';
                } else {
                    currentPlayer = 'X';
                }
            }

            if (!hasWon) {
                System.out.println("The match is a draw!");
            }

            System.out.print("Do you want to play again? (yes/no): ");
            playAgain = input.nextLine();

            while (!playAgain.equals("yes") && !playAgain.equals("no")) {
                System.out.print("Invalid! Please type yes or no: ");
                playAgain = input.nextLine();
            }

        } 
        while (playAgain.equals("yes"));

        System.out.println("Thanks for playing!");
    }
}

