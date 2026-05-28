package com.example.sudokuGame.utils.SudokuGnerator;

import com.example.sudokuGame.model.Node.DataTree;
import com.example.sudokuGame.model.Node.Node;
import com.example.sudokuGame.model.SudokuPuzzle.SudokuPuzzle;
import com.example.sudokuGame.utils.SudokuValidator.SudokuValidator;

import java.util.*;

/**
 * Generates Sudoku puzzles and their corresponding solutions.
 *
 * <p>This class is responsible for:
 * <ul>
 *     <li>Creating an empty Sudoku structure</li>
 *     <li>Generating a valid Sudoku solution</li>
 *     <li>Removing numbers to create the playable puzzle</li>
 * </ul>
 *
 * <p>The generation process uses a recursive backtracking
 * algorithm combined with random number ordering to produce
 * different valid Sudoku boards.
 *
 * @author Yoskar Alomia Alvarado
 * @version 1.0
 * @since 1.0
 */

public class SudokuGenerator {
    /**
     * Total number of rows in the Sudoku board.
     */
    private final int rows;
    /**
     * Total number of columns in the Sudoku board.
     */
    private final int cols;
    /**
     * Number of rows per block.
     */
    private final int rowBlock;
    /**
     * Number of columns per block.
     */
    private final int colBlock;
    /**
     * Sudoku validation utility.
     */
    private final SudokuValidator validator;

    /**
     * Current playable Sudoku board.
     */
    private DataTree tree;
    /**
     * Complete solved Sudoku board.
     */
    private DataTree solution;

    /**
     * Creates a Sudoku generator with the specified dimensions.
     *
     * @param rows total rows in the board
     * @param cols total columns in the board
     * @param rowBlock rows per block
     * @param colBlock columns per block
     */
    public SudokuGenerator(int rows, int cols, int rowBlock, int colBlock) {
        this.rows = rows;
        this.cols = cols;
        this.rowBlock = rowBlock;
        this.colBlock = colBlock;
        this.validator = new SudokuValidator();
    }

    /**
     * Generates a complete Sudoku puzzle.
     *
     * <p>The process includes:
     * <ol>
     *     <li>Creating an empty board</li>
     *     <li>Generating a valid solution</li>
     *     <li>Removing numbers to create the puzzle</li>
     * </ol>
     *
     * @return a generated Sudoku puzzle
     */
    public SudokuPuzzle generatePuzzle() {
        tree = new DataTree();
        tree.createTree(rows, cols); //Crea el arbol vacio
        generateSolution(); //Lo rellena
        removeNumbers(); //Remueve 4 numeros por cada bloque 2x3
        return new SudokuPuzzle(rows, cols, tree, solution);
    }

    /**
     * Generates the complete Sudoku solution.
     */
    private void generateSolution() {
        solve(0, 0);
    }


    /**
     * Solves the Sudoku board using recursive backtracking.
     *
     * <p>The algorithm tries random numbers in each cell
     * and validates them according to Sudoku rules.
     *
     * @param row current row
     * @param col current column
     * @return true if the board is solved, false otherwise
     */
    private boolean solve(int row, int col) {
        if (row == rows) {
            solution = tree.copyTree() ;
            return true;
        }

        int nextRow = (col == cols - 1) ? row + 1 : row; //Baja si se llego al final
        int nextCol = (col == cols - 1) ? 0 : col + 1; //Vuelve al inicio si llego al final

        Node current = tree.getRoot().getSons().get(col); //Primer Nodo hijo (0,0)
        //Busca la celda correcta
        while (current.getRow() != row) {
            current = current.getSon();
        }

        // si la celda ya tiene número salta a la siguiente
        if (current.getValue() != 0) {
            return solve(nextRow, nextCol);
        }

        // mezclar números aleatoriamente
        List<Integer> numbers = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5, 6));
        Collections.shuffle(numbers);

        for (int number : numbers) {
            if (validator.isValid(tree.getRoot(), row, col, number, rows, cols)) {
                current.setValue(number);
                if (solve(nextRow, nextCol)) {
                    return true;
                }
                current.setValue(0); // backtrack
            }
        }
        return false;
    }

    /**
     * Removes numbers from the solved board
     * to create the playable Sudoku puzzle.
     *
     * <p>A fixed amount of cells is preserved
     * in each block while the others are cleared.
     */
    private void removeNumbers() {
        int cellsToKeep = 2;


        for (int br = 0; br < rows / rowBlock; br++) {
            for (int bc = 0; bc < cols / colBlock; bc++) {


                List<List<Integer>> cells = new ArrayList<>();
                for (int r = br * rowBlock; r < br * rowBlock + rowBlock; r++) {
                    for (int c = bc * colBlock; c < bc * colBlock + colBlock; c++) {
                        cells.add(new ArrayList<>(Arrays.asList(r, c)) );
                    }
                }

                // Shuffle cells randomly
                Collections.shuffle(cells);

                // Remove all except the first cellsToKeep
                for (int i = cellsToKeep; i < cells.size(); i++) {
                    int row = cells.get(i).get(0);
                    int col = cells.get(i).get(1);

                    Node node = tree.getRoot().getSons().get(col);
                    while (node.getRow() != row) {
                        node = node.getSon();
                    }
                    node.setValue(0);
                }
            }
        }
    }

}