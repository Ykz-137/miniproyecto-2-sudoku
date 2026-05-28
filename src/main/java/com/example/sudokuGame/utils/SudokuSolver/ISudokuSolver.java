package com.example.sudokuGame.utils.SudokuSolver;

import com.example.sudokuGame.model.SudokuPuzzle.SudokuPuzzle;

import java.util.List;

/**
 * Defines the operations related to Sudoku solving utilities.
 *
 * <p>This interface establishes the contract for classes
 * that provide solving assistance features such as hints
 * and solution support.
 *
 * <p>Implementations should provide logic to analyze
 * the current puzzle state and return useful information
 * to help the player solve the Sudoku.
 *
 * @author Wilson Pinto Cordoba
 * @version 1.0
 * @since 1.0
 */

public interface ISudokuSolver {

    /**
     * Generates a hint for the current Sudoku puzzle.
     *
     * <p>The returned list should contain:
     * <ul>
     *     <li>Row position</li>
     *     <li>Column position</li>
     *     <li>Correct value</li>
     * </ul>
     *
     * <p>If no hint is available, the method may return
     * an empty list.
     *
     * @param puzzle the Sudoku puzzle to analyze
     * @return a list containing the hint information
     */

    static List<Integer> getHint(SudokuPuzzle puzzle) {
        return null;
    }

}
