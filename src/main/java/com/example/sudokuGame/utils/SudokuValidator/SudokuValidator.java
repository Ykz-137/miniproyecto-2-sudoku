package com.example.sudokuGame.utils.SudokuValidator;

import com.example.sudokuGame.model.Node.Node;


/**
 * Implementation of the Sudoku validation system.
 *
 * <p>This class provides methods to validate whether a number
 * can be placed in a Sudoku board according to the game rules.
 * It validates:
 * <ul>
 *     <li>Rows</li>
 *     <li>Columns</li>
 *     <li>Subgrids (blocks)</li>
 * </ul>
 *
 * <p>The validation process excludes the current cell being edited
 * to avoid false conflicts during updates.
 *
 * @author Yoskar Alomia Alvarado
 * @version 1.0
 * @since 1.0
 */

public class SudokuValidator implements ISudokuValidator {

    /**
     * Default constructor for SudokuValidator.
     */

    public SudokuValidator() {

    }
    /**
     * Validates whether a number already exists in a specific row.
     *
     * @param root the root node of the Sudoku structure
     * @param row the row to validate
     * @param col the current column to exclude
     * @param number the number to validate
     * @return true if the row is valid, false otherwise
     */

    public boolean isValidRow(Node root, int row, int col, int number) {
        for (Node column : root.getSons()) {
            Node current = column;
            while (current != null) {
                if (current.getRow() == row
                        && current.getCol() != col
                        && current.getValue() == number) {
                    System.out.println("  BLOQUEADO por nodo en (" + current.getRow() + "," + current.getCol() + ") = " + current.getValue());
                    return false;
                }
                current = current.getSon();
            }
        }
        return true;
    }

    /**
     * Validates whether a number already exists in a specific column.
     *
     * @param root the root node of the Sudoku structure
     * @param col the column to validate
     * @param row the current row to exclude
     * @param number the number to validate
     * @return true if the column is valid, false otherwise
     */

    public boolean isValidCol(Node root, int col, int row, int number) {
        Node current = root.getSons().get(col);
        while (current != null) {
            if (current.getRow() != row              // ← excluye la celda actual
                    && current.getValue() == number) {
                return false;
            }
            current = current.getSon();
        }
        return true;
    }

    /**
     * Validates whether a number already exists inside a Sudoku block.
     *
     * @param root the root node of the Sudoku structure
     * @param row the current row
     * @param col the current column
     * @param number the number to validate
     * @param rowBlock the number of rows inside a block
     * @param colBlock the number of columns inside a block
     * @return true if the block is valid, false otherwise
     */

    public boolean isValidBlock(Node root, int row, int col, int number, int rowBlock, int colBlock) {
        int startRow = (row / rowBlock) * rowBlock;
        int startCol = (col / colBlock) * colBlock;
        System.out.println("  Bloque: filas " + startRow + "-" + (startRow+rowBlock-1)
                + ", cols " + startCol + "-" + (startCol+colBlock-1));
        for (int c = startCol; c < startCol + colBlock; c++) {
            Node current = root.getSons().get(c);
            while (current != null) {
                if (current.getRow() >= startRow && current.getRow() < startRow + rowBlock) {
                    if (current.getRow() != row || current.getCol() != col) { // ← excluye la celda actual
                        if (current.getValue() == number) return false;
                    }
                }
                current = current.getSon();
            }
        }
        return true;
    }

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
     * @param rows total number of rows in the board
     * @param cols total number of columns in the board
     * @return true if the move is valid, false otherwise
     */

    public boolean isValid(Node root, int row, int col, int number, int rows, int cols) {
        int rowBlock = (int) Math.sqrt(rows);
        int colBlock = cols / rowBlock;
        return isValidRow(root, row, col, number) &&
                isValidCol(root, col, row, number) &&
                isValidBlock(root, row, col, number, rowBlock, colBlock);
    }
}
