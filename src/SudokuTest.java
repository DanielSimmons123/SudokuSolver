import java.util.Scanner;

/**
 * A class that reads a puzzle, solves it with SudokuSolver,
 * and verifies the solution against an optional solution file.
 *
 * @author Daniel Simmons
 */
public class SudokuTest {
    /**
     * Prompt for file input, solve provided puzzle, and output the results.
     * Outputs correct or incorrect against solution file if provided.
     */
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        SudokuPuzzle startPuzzle;
        SudokuPuzzle solutionPuzzle;

        System.out.print("Enter filename of puzzle: ");
        startPuzzle = readPuzzle(scan, false);
        if (startPuzzle != null){
            System.out.println("Enter filename of solution (optional): ");
            solutionPuzzle = readPuzzle(scan, true);

            System.out.println("Starting puzzle:");
            System.out.println(startPuzzle);

            SudokuSolver solveStartPuzzle = new SudokuSolver(startPuzzle);
            solveStartPuzzle.solve();
            printSolved(startPuzzle, solutionPuzzle);
        }
    }

    /**
     * Method to read in a puzzle file.
     *
     * @param scan the Scanner object to read in the filenames.
     * @param isOptional whether the provided puzzle was optional.
     * @return the SudokuPuzzle that has been read. If the puzzle
     * being read is not a file, it will return null.
     */
    public static SudokuPuzzle readPuzzle(Scanner scan, boolean isOptional) {
        String filename = scan.nextLine().trim();
        if (filename.isEmpty() && isOptional) {
            System.out.println("No solution file taken");
            return null;
        }

        try {
            return new SudokuPuzzle(filename);
        } catch (Exception e) {
            System.out.println("File not found: " + filename);
            return null;
        }
    }

    /**
     * Printing the solved puzzle and the solution puzzle if one was provided.
     *
     * @param solvedPuzzle the provided SudokuPuzzle after it has been solved.
     * @param solutionPuzzle the provided solution puzzle.
     */
    public static void printSolved(SudokuPuzzle solvedPuzzle, SudokuPuzzle solutionPuzzle) {
        System.out.println("Solved puzzle:");
        System.out.println(solvedPuzzle);

        if (solutionPuzzle != null) {
            System.out.println("Solution puzzle:");
            System.out.println(solutionPuzzle);
            if (!solvedPuzzle.equals(solutionPuzzle)) {
                System.out.println("Solution is incorrect!");
            } else {
                System.out.println("Solution is correct!");
            }
        }
    }
}
