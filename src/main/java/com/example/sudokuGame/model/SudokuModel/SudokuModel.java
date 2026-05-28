package com.example.sudokuGame.model.SudokuModel;

import com.example.sudokuGame.model.SudokuPuzzle.SudokuPuzzle;
import com.example.sudokuGame.utils.SudokuGnerator.SudokuGenerator;
import com.example.sudokuGame.utils.SudokuValidator.SudokuValidator;

/**
 * Represents the main model of the Sudoku game.
 *
 * <p>This class manages:
 * <ul>
 *     <li>The current Sudoku puzzle</li>
 *     <li>The puzzle generator</li>
 *     <li>The Sudoku validator</li>
 * </ul>
 *
 * <p>The model is responsible for handling the
 * game state and providing access to puzzle data.
 *
 * <p>It follows the MVC (Model-View-Controller)
 * architecture pattern.
 *
 * @author Yoskar Alomia Alvarado
 * @version 1.0
 * @since 1.0
 */
public class SudokuModel {

    /**
     * Current active Sudoku puzzle.
     */
    private SudokuPuzzle currentPuzzle;
    /**
     * Utility used to generate Sudoku puzzles.
     */
    private SudokuGenerator sudokuGenerator;
    /**
     * Utility used to validate Sudoku rules.
     */
    private SudokuValidator sudokuValidator;

    /**
     * Creates a Sudoku model with the specified dimensions.
     *
     * <p>The constructor initializes the generator,
     * validator, and creates the first puzzle.
     *
     * @param row total number of rows
     * @param col total number of columns
     * @param rowBlock rows per block
     * @param colBlock columns per block
     */
    public SudokuModel(int row, int col, int rowBlock, int colBlock) {
        this.sudokuGenerator = new SudokuGenerator(row, col, rowBlock, colBlock);
        this.sudokuValidator = new SudokuValidator();
        this.currentPuzzle = sudokuGenerator.generatePuzzle();
    }

    /**
     * Returns the current Sudoku puzzle.
     *
     * @return the active Sudoku puzzle
     */
    public SudokuPuzzle getCurrentPuzzle() {
        return currentPuzzle;
    }

    /**
     * Generates and returns a new Sudoku puzzle.
     *
     * <p>The current puzzle is replaced
     * with a newly generated one.
     *
     * @return the newly generated puzzle
     */
    public SudokuPuzzle newPuzzle() {
        this.currentPuzzle = sudokuGenerator.generatePuzzle();
        return this.currentPuzzle;
    }


}
