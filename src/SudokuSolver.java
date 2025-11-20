import java.util.ArrayDeque;
import java.util.Deque;

/**
 * This class finds the solution to a provided SudokuPuzzle using a
 * backtracking algorithm.
 *
 * @author Daniel Simmons
 */
public class SudokuSolver {
    /**
     * The SudokuPuzzle that SudokuSolver will act on.
     */
    private final SudokuPuzzle puzzle;

    /**
     * Constructor for the SudokuSolver class.
     *
     * @param puzzle the SudokuPuzzle that the solver will act on.
     */
    public SudokuSolver(SudokuPuzzle puzzle) {
        this.puzzle = puzzle;
    }

    /**
     * Getter method for the SudokuPuzzle that is being solved.
     *
     * @return SudokuPuzzle that is being solved.
     */
    public SudokuPuzzle getPuzzle() {
        return puzzle;
    }

    /**
     * Finds the row and column of the next empty space.
     *
     * @param puzzle the puzzle to search in.
     * @param row the row of the current move.
     * @param col the column of the current move.
     * @return integer array with the row and column of the next move
     */
    public int[] nextMove(SudokuPuzzle puzzle, int row, int col) {
        int r = row;
        int c = col + 1;
        while (r < 9) {
            while (c < 9) {
                if (puzzle.getEmptySpaces(r, c)) {
                    return new int[]{r, c};
                }
                c++;
            }
            r++;
            c = 0;
        }
        return null;
    }

    /**
     * Progresses the current moves value to the next possible value.
     * Returns 0 if no values are possible for the current move.
     *
     * @param val the value of the current move.
     * @param currRow the row of the current move.
     * @param currCol the column of the current move.
     * @return int representing the new value for the current move.
     */
    public int progressVal(int val, int currRow, int currCol) {
        for (int i = val + 1; i < 10; i++) {
            if (puzzle.isValid(i, currRow, currCol)) {
                return i;
            }
        }
        return 0; // 0 to show that no moves were possible.
    }

    /**
     * Solves the SudokuPuzzle with a backtracking algorithm
     * that utilizes a stack to track past moves. Calls methods
     * progressVal and nextMove to traverse across the board and
     * try the next potential solution.
     */
    public void solve() {
        Deque<SudokuMove> stack = new ArrayDeque<>();
        int[] currentPos = nextMove(getPuzzle(), 0, - 1); //-1 to access position (0,0)
        while (currentPos != null) { //Iterates until board is complete.
            int row = currentPos[0];
            int col = currentPos[1];
            int curVal = getPuzzle().getVal(row, col);
            int nextVal = progressVal(curVal, row, col);

            if (nextVal != 0) { //
                SudokuMove move = new SudokuMove(getPuzzle(), nextVal, row, col);
                stack.push(move);
                getPuzzle().setVal(move.getVal(), move.getRow(), move.getCol()); //Updates board.
                currentPos = nextMove(getPuzzle(), move.getRow(), move.getCol()); //Moves position.
            } else {
                SudokuMove top = stack.pop();
                getPuzzle().setVal(0, currentPos[0], currentPos[1]);
                currentPos = new int[]{top.getRow(), top.getCol()};
            }
        }
    }
}
