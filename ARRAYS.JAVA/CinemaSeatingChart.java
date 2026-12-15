import java.util.Scanner;

public class CinemaSeatingChart {
    public static void main(String[] args) {
        char[][] seatingChart = {
                {'O','O','O','O','O'},
                {'O','O','O','O','O'},
                {'O','O','O','O','O'},
                {'O','O','O','O','O'}
        };
        Scanner input = new Scanner(System.in);
        boolean isRunning = true;

        System.out.println("WELCOME TO OPZZY CINEMA SEATING CHART");
        System.out.println();

        while (isRunning) {
            String menu = """
                    ========CINEMA SEATING MENU============
                    
                    1. DISPLAY SEATING CHART.
                    
                    2. RESERVE  SEAT.
                    
                    3. TOTAL AVAILABLE SEAT.
                    
                    4. CANCEL RESERVATION.
                    
                    5. CHECK AVAILABLE SEAT.
                    
                    0. EXIT.
                    
                    """;
            System.out.println(menu);

            System.out.println();
            System.out.println("Enter Your Option");
            String option = input.nextLine();

            if (option.equals("0")) {
                System.out.println();
                System.out.println("THANKS FOR YOUR PATRONAGE!!!");
                isRunning = false;
                break;
            }

            switch (option) {
                case "1" -> {
                    for (int row = 0; row < seatingChart.length; row++) {
                        for (int column = 0; column < seatingChart[row].length; column++) {
                            System.out.print(seatingChart[row][column] + "  ");
                        }
                        System.out.println();
                    }
                }

                case "2" -> {
                    System.out.println("Enter Row Number");
                    int rowNumber = input.nextInt();
                    System.out.println("Enter Column Number");
                    int columnNumber = input.nextInt();
                    input.nextLine();

                    if (rowNumber < 1 || rowNumber > seatingChart.length || columnNumber < 1 || columnNumber > seatingChart[0].length) {
                        System.out.println();
                        System.out.println("Error: Row must be 1-4 and Column must be 1-5!");
                    } else if (seatingChart[rowNumber - 1][columnNumber - 1] == 'X') {
                        System.out.println();
                        System.out.println("Error: That seat is already taken!");
                    } else {
                        seatingChart[rowNumber - 1][columnNumber - 1] = 'X';
                        System.out.println();
                        System.out.println("Seat Reserved !!!!!");
                    }
                }

                case "3" -> {
                    int totalSeats = 0;
                    int occupiedSeats = 0;
                    int availableSeats = 0;

                    for (int row = 0; row < seatingChart.length; row++) {
                        for (int column = 0; column < seatingChart[row].length; column++) {
                            totalSeats++;
                            if (seatingChart[row][column] == 'X') {
                                occupiedSeats++;
                            } else {
                                availableSeats++;
                            }
                        }
                    }

                    System.out.println("Total Seats: " + totalSeats);
                    System.out.println("Occupied Seats: " + occupiedSeats);
                    System.out.println("Available Seats: " + availableSeats);
                }

                case "4" -> {
                    System.out.println("Enter Row Number");
                    int rowNumber = input.nextInt();
                    System.out.println("Enter Column Number");
                    int columnNumber = input.nextInt();
                    input.nextLine();

                    if (rowNumber < 1 || rowNumber > seatingChart.length || columnNumber < 1 || columnNumber > seatingChart[0].length) {
                        System.out.println();
                        System.out.println("Error: Row must be 1-4 and Column must be 1-5!");
                    } else if (seatingChart[rowNumber - 1][columnNumber - 1] == 'X') {
                        seatingChart[rowNumber - 1][columnNumber - 1] = 'O';
                        System.out.println();
                        System.out.println("Reservation Cancelled !!!!!");
                    } else {
                        System.out.println();
                        System.out.println("That seat is not reserved!");
                    }
                }

                case "5" -> {
                    boolean inSubMenu = true;

                    while (inSubMenu) {
                        String checkAvailableSeats = """
                                ========AVAILABLE SEATS MENU============
                                
                                1. CHECK BY ROW.
                                
                                2. CHECK BY COLUMN.
                                
                                3. BACK TO MAIN MENU.
                                
                                0. EXIT.
                                """;
                        System.out.println(checkAvailableSeats);
                        System.out.println("Enter your option");
                        String selectedOption = input.nextLine();

                        switch (selectedOption) {
                            case "1" -> {
                                System.out.println("Available Seats by Row");
                                for (int row = 0; row < seatingChart.length; row++) {
                                    int availableSeats = 0;
                                    System.out.print("Row " + (row + 1) + ": ");
                                    for (int column = 0; column < seatingChart[row].length; column++) {
                                        System.out.print(seatingChart[row][column] + " ");
                                        if (seatingChart[row][column] == 'O') {
                                            availableSeats++;
                                        }
                                    }
                                    System.out.println("— " + availableSeats + " available");
                                }
                                System.out.println();
                            }

                            case "2" -> {
                                System.out.println("Available Seats by Column");
                                for (int column = 0; column < seatingChart[0].length; column++) {
                                    int availableSeats = 0;
                                    System.out.print("Column " + (column + 1) + ": ");
                                    for (int row = 0; row < seatingChart.length; row++) {
                                        System.out.print(seatingChart[row][column] + " ");
                                        if (seatingChart[row][column] == 'O') {
                                            availableSeats++;
                                        }
                                    }
                                    System.out.println("— " + availableSeats + " available");
                                }
                                System.out.println();
                            }

                            case "3" -> {
                                inSubMenu = false;
                            }

                            case "0" -> {
                                System.out.println();
                                System.out.println("THANKS FOR YOUR PATRONAGE!!!");
                                inSubMenu = false;
                                isRunning = false;
                            }

                            default -> {
                                System.out.println("Invalid Option!");
                            }
                        }
                    }
                }

                default -> {
                    System.out.println("Invalid Option! Please enter 0 to 5.");
                }
            }
        }
    }
}
