package com.example.sudokuGame.model.Node;

/**
 * Defines the operations for a tree-based Sudoku structure.
 *
 * <p>This interface establishes the contract for
 * classes that manage Sudoku board trees.
 *
 * <p>Implementations must provide functionality for:
 * <ul>
 *     <li>Creating a tree structure</li>
 *     <li>Copying an existing tree</li>
 * </ul>
 *
 * <p>The tree structure is used internally
 * to represent the Sudoku board.
 *
 * @author Wilson Pinto Cordoba
 * @version 1.0
 * @since 1.0
 */
public interface IdataTree {

    /**
     * Creates an empty tree structure.
     *
     * @param row total number of rows
     * @param col total number of columns
     */
    void createTree(int row, int col);

    /**
     * Creates a copy of the current tree.
     *
     * @return copied tree structure
     */
    DataTree copyTree();
}
