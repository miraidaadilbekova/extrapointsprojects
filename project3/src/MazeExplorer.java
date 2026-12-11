import java.util.Scanner;
public class MazeExplorer {
    public static void displayMaze(int[][] maze, int playerRow, int playerCol) {
        System.out.println("===== MAZE EXPLORER =====");
        System.out.println("Legend: # = Wall, . = Path, E = Exit, P = Player");
        for (int i = 0; i < maze.length; i++) {
            for (int j = 0; j < maze[i].length; j++) {
                if (i == playerRow && j == playerCol) {
                    System.out.print(" P ");
                }
                else if (maze[i][j] == 1) {
                    System.out.print(" # ");
                }
                else if (maze[i][j] == 2) {
                    System.out.print(" E ");
                }
                else {
                    System.out.print(" . ");
                }
            }
            System.out.println();
        }
    }


    public static boolean isValidMove(int[][] maze, int row, int col) {
        if (row < 0 || row >= maze.length ||
                col < 0 || col >= maze[0].length) {
            return false;
        }
        if (maze[row][col] == 1) {
            return false;
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[][] maze = {
                {1, 1, 1, 1, 1, 1, 1},
                {1, 0, 0, 0, 1, 0, 1},
                {1, 1, 1, 0, 1, 0, 1},
                {1, 0, 0, 0, 0, 0, 1},
                {1, 0, 1, 1, 1, 1, 1},
                {1, 0, 0, 0, 2, 1, 1},
                {1, 1, 1, 1, 1, 1, 1}
        };
        int playerRow = 1;
        int playerCol = 1;
        int moveCount = 0;
        boolean gameRunning = true;
        System.out.println("Welcome to Maze Explorer!");
        System.out.println("Reach the exit (E) to win.");
        while (gameRunning) {
            displayMaze(maze, playerRow, playerCol);
            System.out.println("Successful moves: " + moveCount);
            System.out.println("Choose your movement:");
            System.out.println("W - Up");
            System.out.println("S - Down");
            System.out.println("A - Left");
            System.out.println("D - Right");
            System.out.println("Q - Quit");
            System.out.print("Enter your choice: ");
            String command = input.next().toLowerCase();
            if (command.equals("q")) {
                System.out.println("You quit the game.");
                System.out.println("Total successful moves: " + moveCount);
                gameRunning = false;
                continue;
            }
            int newRow = playerRow;
            int newCol = playerCol;
            if (command.equals("w")) {
                newRow--;
            }
            else if (command.equals("s")) {
                newRow++;
            }
            else if (command.equals("a")) {
                newCol--;
            }
            else if (command.equals("d")) {
                newCol++;
            }
            else {
                System.out.println("Invalid command! Try again.");
                continue;
            }
            if (isValidMove(maze, newRow, newCol)) {
                playerRow = newRow;
                playerCol = newCol;
                moveCount++;
                System.out.println("You moved successfully!");
                if (maze[playerRow][playerCol] == 2) {
                    displayMaze(maze, playerRow, playerCol);
                    System.out.println("Congratulations! You reached the exit!");
                    System.out.println("Total successful moves: " + moveCount);
                    gameRunning = false;
                }
            }
            else {
                System.out.println("Invalid move! You cannot move into a wall or outside the maze.");
            }
        }
        System.out.println("Thank you for playing Maze Explorer!");
        input.close();
    }
}