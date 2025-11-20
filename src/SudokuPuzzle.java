import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * A class representing a 9x9 board in the game of Sudoku.
 * The starting board is read in by a provided file. Class
 * includes all methods needed to operate on or access
 * attributes of the sudoku board.
 *
 * @author Daniel Simmons
 */
public class SudokuPuzzle {
    /**
     * 2D array holding the int values of the sudoku board.
     */
    private int[][] vals;

    /**
     * 2D array of booleans representing the spaces not provided in the original board.
     */
    private boolean[][] emptySpaces;

    /**
     * String representing the filename of the provided sudoku board.
     */
    private String filename;

    /**
     * Constructor for the SudokuPuzzle class.
     *
     * @param filename the filename for the sudoku puzzle.
     */
    public SudokuPuzzle(String filename){
        this.filename = filename;
        this.vals = new int[9][9];
        this.emptySpaces = new boolean[9][9];
        this.readPuzzle();
    }

    /**
     * Reads in a new file representing a sudoku board. Copies
     * all values to both 2D representations of the board: vals
     * and emptySpaces.
     */
    public void readPuzzle() {
        Scanner in;
        try {
            in = new Scanner(new File(this.filename));
        } catch (FileNotFoundException e) {
            throw new IllegalArgumentException("can't read " + this.filename);
        }
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                this.setVal(in.nextInt(), i, j);
                this.setEmptySpaces(this.getVal(i, j) == 0, i, j);
            }
        }
    }

    /**
     * Returns a String representation of the board.
     *
     * @return the string representation of the sudoku board.
     */
    @Override
    public String toString() {
        String str = "";
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                str += this.getVal(i, j) + " ";
            }
            str += "\n";
        }
        return str;
    }

    /**
     * Checks whether two Sudoku boards are equal.
     *
     * @param obj The Object to compare to the current sudoku board.
     * @return boolean whether two sudoku boards are equal.
     */
    @Override
    public boolean equals(Object obj){
        if (obj instanceof SudokuPuzzle) {
            SudokuPuzzle puzzle = (SudokuPuzzle) obj;
            for (int row = 0; row < 9; row++) {
                for (int col = 0; col < 9; col++) {
                    if (this.getVal(row, col) != puzzle.getVal(row, col)) {
                        return false;
                    }
                }
            }
            return true; // obj is instance of SudokuPuzzle

        } else {
            return false; // obj is not instance of SudokuPuzzle
        }
    }

    /**
     * Checks if a given val in a given position is valid in the
     * sudoku board. To see if a given val in a given position is
     * valid, val is compared to every value in the row and column.
     * The given box val is in is found through dividing col and
     * row by 3. The box is then checked to see if val already
     * exists in the box.
     *
     * @param col The column of the position we are checking.
     * @param row The row of the position we are checking.
     * @param val The value of the position we are checking
     * @return boolean whether the val in the board position is valid.
     */
    public boolean isValid(int val, int row, int col) {
        int boxRow = row / 3;
        int boxCol = col / 3;
        for (int i = 0; i < 9; i++) {
            if (val == vals[row][i]) {
                return false;
            }
            if (val == vals[i][col]) {
                return false;
            }
        }

        for (int i = boxRow * 3; i < (boxRow * 3 + 3); i++) {
            for (int j = boxCol * 3; j < (boxCol * 3 + 3); j++) {
                if (val == vals[i][j] ){
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Get the value at a specified position on the board.
     *
     * @param row the int representing the row of the value on the board.
     * @param col the int representing the col of the value on the board.
     * @return the int value at the specified position.
     */
    public int getVal (int row, int col) {
        return vals[row][col];
    }

    /**
     * Set the value at a specified position on the board of values.
     *
     * @param row int representing what row on the board to set.
     * @param col int representing what col on the board to set.
     * @param val int representing the value you are setting the position on the board to.
     */
    public void setVal(int val, int row, int col) {
        vals[row][col] = val;
    }

    /**
     * Set the value at a specified position on the board that
     * indicates whether a value was provided by the SudokuBoard
     * file at that position.
     *
     * @param row int representing what row on the board to set.
     * @param col int representing what col on the board to set.
     * @param val int representing the value you are setting the position on the board to.
     */
    public void setEmptySpaces(boolean val, int row, int col) {
        emptySpaces[row][col] = val;
    }

    /**
     * Getter method for the 2d array, emptySpaces. Accessing
     * a value in emptySpaces checks if the specific index of
     * the board was provided in the original file.
     *
     * @param row int representing what row on the board to check.
     * @param col int representing what col on the board to check.
     * @return boolean whether the index of the board was provided.
     */
    public boolean getEmptySpaces(int row, int col) {
        return emptySpaces[row][col];
    }
}
