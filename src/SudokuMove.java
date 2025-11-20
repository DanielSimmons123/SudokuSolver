/**
 * A class representing one Sudoku move. One sudoku
 * move consists of a value, a position, and the board
 * the move was made on.
 *
 * @author Daniel Simmons
 */
public class SudokuMove {
    /**
     * int representing the row of the move on the Sudoku board.
     */
    private final int row;

    /**
     * int representing the column of the move on the Sudoku board.
     */
    private final int col;

    /**
     * int representing the value of the move on the Sudoku board.
     */
    private final int val;

    /**
     * SudokuPuzzle representing the sudoku board the move was made on.
     */
    private final SudokuPuzzle puzzle;

    /**
     * Constructor for the SudokuMove class. Creates a new
     * sudoku move with a provided value, row, and column as integers.
     *
     * @param value the integer representation of the moves value.
     * @param row the integer representing the row of the move.
     * @param col the integer representing the column of the move.
     * @param puzzle the SudokuPuzzle that the moves are being made on.
     */
    public SudokuMove(SudokuPuzzle puzzle, int value, int row, int col) {
        this.row = row;
        this.col = col;
        this.val = value;
        this.puzzle = puzzle;
    }

    /**
     * Getter method for the moves row position.
     *
     * @return int representing the row of the move.
     */
    public int getRow() {
        return row;
    }

    /**
     * Getter method for the moves column position.
     *
     * @return integer representing the column of the move.
     */
    public int getCol() {
        return col;
    }

    /**
     * Getter method for the moves value.
     *
     * @return int representing the value of the move
     */
    public int getVal() {
        return val;
    }
}
