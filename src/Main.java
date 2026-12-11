public class Main {

    static final int SIZE = 10;
    static final int SHIPS = 3;
    static final char WATER = '~';
    static final char SHIP = 'S';
    static final char HIT = 'X';
    static final char MISS = 'o';

    static java.util.Random rng = new java.util.Random();
    static char[][] newBoard() {
        char[][] b = new char[SIZE][SIZE];
        for (int r = 0; r < SIZE; r += 1) {
            for (int c = 0; c < SIZE; c += 1) {
                b[r][c] = WATER;
            }
        }
        return b;
    }

    static void printBoard(String title, char[][] b, boolean hideShips) {
        System.out.println(title);
        System.out.print(" ");
        for (int c = 0; c < SIZE; c += 1) {
            System.out.print(c + " ");
        }
        System.out.println();
        for (int r = 0; r < SIZE; r += 1) {
            System.out.print(r + " ");
            for (int c = 0; c < SIZE; c += 1) {
                char ch = b[r][c];
                if (hideShips && ch == SHIP) {
                    ch = WATER;
                }
                System.out.print(ch + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    static boolean inRange(int n) {
        return n >= 0 && n < SIZE;
    }
    static int readInt(java.util.Scanner sc) {
        if (sc.hasNextInt()) {
            return sc.nextInt();
        }
        sc.next();
        return -1;
    }

    static void placePlayerShips(java.util.Scanner sc, char[][] board) {
        int placed = 0;
        while (placed < SHIPS) {
            System.out.println("Place ship " + (placed + 1) + " of " + SHIPS + " (row, column, 0-9):");
            System.out.print("Row: ");
            int r = readInt(sc);
            System.out.print("Column: ");
            int c = readInt(sc);

            if (!inRange(r) || !inRange(c)) {
                System.out.println("Invalid coordinates. Use numbers 0-9.");
            } else if (board[r][c] == SHIP) {
                System.out.println("You already have a ship there. Choose another cell.");
            } else {
                board[r][c] = SHIP;
                placed += 1;
            }
        }
        System.out.println();
    }

    static void placeComputerShips(char[][] board) {
        int placed = 0;
        while (placed < SHIPS) {
            int r = rng.nextInt(SIZE);
            int c = rng.nextInt(SIZE);
            if (board[r][c] != SHIP) {
                board[r][c] = SHIP;
                placed += 1;
            }
        }
    }

    static boolean fire(char[][] board, int r, int c) {
        if (board[r][c] == SHIP) {
            board[r][c] = HIT;
            return true;
        }
        board[r][c] = MISS;
        return false;
    }
    static boolean alreadyShot(char[][] board, int r, int c) {
        return board[r][c] == HIT || board[r][c] == MISS;
    }

    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        char[][] playerBoard = newBoard();
        char[][] computerBoard = newBoard();
        System.out.println("=== BATTLESHIP ===");
        System.out.println("~ = water, S = ship, X = hit, o = miss");
        System.out.println();
        placePlayerShips(sc, playerBoard);
        placeComputerShips(computerBoard);
        int playerShipsLeft = SHIPS;
        int computerShipsLeft = SHIPS;
        int validShots = 0;
        while (playerShipsLeft > 0 && computerShipsLeft > 0) {
            printBoard("Computer board:", computerBoard, true);
            printBoard("Your board:", playerBoard, false);
            System.out.println("Ships left - You: " + playerShipsLeft + ", Computer: " + computerShipsLeft);
            boolean validShot = false;
            while (!validShot) {
                System.out.print("Your shot - row: ");
                int r = readInt(sc);
                System.out.print("Your shot - column: ");
                int c = readInt(sc);
                if (!inRange(r) || !inRange(c)) {
                    System.out.println("Invalid coordinates. Use numbers 0-9. Try again.");
                } else if (alreadyShot(computerBoard, r, c)) {
                    System.out.println("You already shot there. Try again.");
                } else {
                    validShot = true;
                    validShots += 1;
                    System.out.println("Your shot: row " + r + ", column " + c);
                    if (fire(computerBoard, r, c)) {
                        computerShipsLeft -= 1;
                        System.out.println("Hit!");
                    } else {
                        System.out.println("Miss.");
                    }
                }
            }
            if (computerShipsLeft == 0) {
                break;
            }
            int cr;
            int cc;
            do {
                cr = rng.nextInt(SIZE);
                cc = rng.nextInt(SIZE);
            } while (alreadyShot(playerBoard, cr, cc));
            System.out.println("Computer shot: row" + cr + ", column " + cc);
            if (fire(playerBoard, cr, cc)) {
                playerShipsLeft -= 1;
                System.out.println("Hit!");
            } else {
                System.out.println("Miss.");
            }
            System.out.println();
        }
        System.out.println();
        printBoard("Final computer board:", computerBoard, false);
        printBoard("Final player board:", playerBoard, false);
        if (computerShipsLeft == 0) {
            System.out.println("You win! All computer ships sunk.");
        } else {
            System.out.println("Computer wins! All your ships sunk.");
        }
        System.out.println("Valid shots you fired: " + validShots);
        sc.close();
    }
        }