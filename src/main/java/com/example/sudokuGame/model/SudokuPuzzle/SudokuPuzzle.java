package com.example.sudokuGame.model.SudokuPuzzle;


import com.example.sudokuGame.model.Node.DataTree;
import com.example.sudokuGame.model.Node.Node;

import java.util.Objects;

/**
 * Represents a complete Sudoku puzzle.
 *
 * <p>This class stores:
 * <ul>
 *     <li>The playable Sudoku board</li>
 *     <li>The solved Sudoku board</li>
 *     <li>The prefilled/fixed cells</li>
 * </ul>
 *
 * <p>It also provides methods for:
 * <ul>
 *     <li>Modifying board values</li>
 *     <li>Checking whether the puzzle is complete</li>
 *     <li>Accessing puzzle information</li>
 * </ul>
 *
 * <p>The puzzle uses a tree-based structure to represent
 * the Sudoku board internally.
 *
 * @author Yoskar Alomia Alvarado
 * @version 1.0
 * @since 1.0
 */
public class SudokuPuzzle {
    /**
     * Total number of rows in the Sudoku board.
     */
    private final int rows;
    /**
     * Total number of columns in the Sudoku board.
     */
    private final int cols;
    /**
     * Playable Sudoku board.
     */
    private final DataTree board;
    /**
     * Solved Sudoku board.
     */
    private final DataTree solutions;
    /**
     * Stores fixed cells.
     *
     * <p>Value meanings:
     * <ul>
     *     <li>0 = editable cell</li>
     *     <li>1 = fixed/prefilled cell</li>
     * </ul>
     */
    private final DataTree prefilled;

    /**
     * Creates a Sudoku puzzle.
     *
     * <p>The constructor initializes the playable board,
     * solution board, and determines which cells are fixed.
     *
     * @param rows total rows in the Sudoku board
     * @param cols total columns in the Sudoku board
     * @param board playable Sudoku board
     * @param solutions solved Sudoku board
     */
    public SudokuPuzzle(int rows, int cols, DataTree board, DataTree solutions) {
        this.rows = rows;
        this.cols = cols;
        this.board = board;
        this.solutions = solutions;
        this.prefilled = new DataTree();
        this.prefilled.createTree(rows, cols);

        // Fill prefilled structure according to board values
        for (int col = 0; col < cols; col++) {

            // Traverse columns
            Node boardNode = board.getRoot().getSons().get(col);
            Node preNode = prefilled.getRoot().getSons().get(col);

            // Traverse rows in the column
            while (boardNode != null && preNode != null) {
                if (boardNode.getValue() != 0) {
                    // Fixed cell
                    preNode.setValue(1);
                }
                boardNode = boardNode.getSon();
                preNode = preNode.getSon();
            }
        }
    }
    /**
     * Returns the playable Sudoku board.
     *
     * @return the board structure
     */
    public DataTree getBoard() { return this.board;}

    /**
     * Returns the total number of rows.
     *
     * @return number of rows
     */
    public int getRows() { return this.rows;}
    /**
     * Returns the total number of columns.
     *
     * @return number of columns
     */
    public int getCols() { return this.cols;}
    /**
     * Returns the fixed cells structure.
     *
     * @return prefilled cells tree
     */
    public DataTree getPrefilled() { return this.prefilled;}

    /**
     * Returns the solved Sudoku board.
     *
     * @return solved board structure
     */
    public DataTree getSolution() { return this.solutions;}

    /**
     * Sets a number in the Sudoku board.
     *
     * <p>The method verifies whether the target
     * cell is editable before modifying it.
     *
     * @param row target row
     * @param col target column
     * @param number value to insert
     * @return true if the value was inserted,
     * false if the cell is fixed
     */
    public boolean setNumber(int row, int col, int number) {
        Node pre = prefilled.getRoot().getSons().get(col);
        while (pre != null && pre.getRow() != row) {
            pre = pre.getSon();
        }
        // Prevent modification of fixed cells
        if (pre != null && pre.getValue() == 1) {
            return false;
        }

        Node node = board.getRoot().getSons().get(col);
        while (node != null && node.getRow() != row) {
            node = node.getSon();
        }
        if (node != null) {
            node.setValue(number);
        }
        return true;
    }


    /**
     * Checks whether the Sudoku puzzle is complete.
     *
     * <p>The puzzle is considered complete when
     * all values in the current board match
     * the solution board.
     *
     * @return true if the puzzle is solved,
     * false otherwise
     */
    public boolean isComplete(){
        for (int col = 0; col < cols; col++) {
            Node boardComplete = board.getRoot().getSons().get(col);
            Node boardSolution = solutions.getRoot().getSons().get(col);

            while (boardSolution != null && boardComplete != null) {
                // Compare node values
                if (!Objects.equals(boardComplete.getValue(), boardSolution.getValue())) {
                    return false;
                }
                // Move down through the rows
                boardSolution = boardSolution.getSon();
                boardComplete = boardComplete.getSon();
            }

        }
        return true;

    }

}
