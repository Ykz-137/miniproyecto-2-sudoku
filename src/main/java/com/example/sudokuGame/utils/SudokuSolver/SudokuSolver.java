package com.example.sudokuGame.utils.SudokuSolver;

import com.example.sudokuGame.model.Node.Node;
import com.example.sudokuGame.model.SudokuPuzzle.SudokuPuzzle;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;


/**
 * Provides utility methods for solving and assisting
 * the Sudoku game.
 *
 * <p>This class currently implements functionality
 * for generating hints based on the comparison between
 * the player's board and the solved board.
 *
 * <p>A random incorrect cell is selected and the correct
 * value for that position is returned.
 *
 * @author Yoskar Alomia Alvarado
 * @version 1.0
 * @since 1.0
 */

public class SudokuSolver implements ISudokuSolver{

    /**
     * Generates a hint for the current Sudoku puzzle.
     *
     * <p>The method compares the current board with the
     * solution board, identifies incorrect cells,
     * randomly selects one of them, and returns:
     * <ul>
     *     <li>Row position</li>
     *     <li>Column position</li>
     *     <li>Correct value</li>
     * </ul>
     *
     * <p>If the puzzle has no incorrect cells,
     * an empty list is returned.
     *
     * @param puzzle the Sudoku puzzle containing
     *               the current board and solution
     * @return a list containing row, column,
     * and correct value for a hint
     */

    public static List<Integer> getHint(SudokuPuzzle puzzle) {

        List<List<Integer>> wrongCells = new ArrayList<>();

        for(int col = 0; col < puzzle.getCols(); col++){
            Node boardNode = puzzle.getBoard().getRoot().getSons().get(col);
            Node solutionNode = puzzle.getSolution().getRoot().getSons().get(col);

            while(boardNode != null && solutionNode != null ){
                if(boardNode.getValue() != solutionNode.getValue()){
                    wrongCells.add(Arrays.asList(boardNode.getRow(), boardNode.getCol()));
                }
                //Baja la fila
                boardNode = boardNode.getSon();
                solutionNode = solutionNode.getSon();
            }
        }


        if (wrongCells.isEmpty()) {
            return new ArrayList<>();
        }

        Random random = new Random();

        List<Integer> cell = wrongCells.get(random.nextInt(wrongCells.size()));
        int row = cell.get(0);
        int col = cell.get(1);


        Node solutionNode = puzzle.getSolution().getRoot().getSons().get(col);

        while (solutionNode != null && solutionNode.getRow() != row) {
            solutionNode = solutionNode.getSon();
        }
        List<Integer> result = new ArrayList<>();
        result.add(row);
        result.add(col);
        if (solutionNode != null) {

            result.add(solutionNode.getValue());
        }
        return result;
    }
}
