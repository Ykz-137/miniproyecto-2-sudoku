package com.example.sudokuGame.utils.SudokuValidator;

import com.example.sudokuGame.model.Node.Node;


/**
 * Defines the validation operations for a Sudoku board.
 *
 * <p>This interface establishes the contract for validating
 * Sudoku rules including:
 * <ul>
 *     <li>Row validation</li>
 *     <li>Column validation</li>
 *     <li>Block/subgrid validation</li>
 *     <li>Complete move validation</li>
 * </ul>
 *
 * <p>Any class implementing this interface must provide
 * the logic required to verify whether a number placement
 * is valid according to Sudoku rules.
 *
 * @author Wilson Pinto Cordoba
 * @version 1.0
 * @since 1.0
 */

public interface ISudokuValidator {
    /**
     * Validates whether a number already exists in a row.
     *
     * @param root the root node of the Sudoku structure
     * @param row the row to validate
     * @param col the current column to exclude
     * @param number the number to validate
     * @return true if the row is valid, false otherwise
     */
    boolean isValidRow(Node root, int row, int col, int number);
    /**
     * Validates whether a number already exists in a column.
     *
     * @param root the root node of the Sudoku structure
     * @param col the column to validate
     * @param row the current row to exclude
     * @param number the number to validate
     * @return true if the column is valid, false otherwise
     */
    boolean isValidCol(Node root, int col, int row, int number);
    /**
     * Validates whether a number already exists inside a block.
     *
     * @param root the root node of the Sudoku structure
     * @param row the current row
     * @param col the current column
     * @param number the number to validate
     * @param rowBlock number of rows in the block
     * @param colBlock number of columns in the block
     * @return true if the block is valid, false otherwise
     */
    boolean isValidBlock(Node root, int row, int col, int number, int rowBlock, int colBlock);
    /**
     * Performs a complete Sudoku validation.
     *
     * <p>This method validates the row, column,
     * and corresponding block.
     *
     * @param root the root node of the Sudoku structure
     * @param row the row position
     * @param col the column position
     * @param number the number to validate
     * @param rows total rows in the board
     * @param cols total columns in the board
     * @return true if the move is valid, false otherwise
     */
    boolean isValid(Node root, int row, int col, int number, int rows, int cols);
}
