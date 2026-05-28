package com.example.sudokuGame.model.Node;

import java.util.List;

/**
 * Defines the basic operations for a Sudoku node structure.
 *
 * <p>This interface establishes the contract for nodes
 * used within the Sudoku tree representation.
 *
 * <p>Implementations must provide access to:
 * <ul>
 *     <li>Node value</li>
 *     <li>Row and column position</li>
 *     <li>Child node references</li>
 * </ul>
 *
 * @author Wilson Pinto Cordoba
 * @version 1.0
 * @since 1.0
 */
public interface Inode {


    /**
     * Initializes a node with the specified values.
     *
     * @param value value stored in the node
     * @param row row position
     * @param col column position
     */
    void Node(int value,  int row, int col);


    /**
     * Returns the value stored in the node.
     *
     * @return node value
     */
    int getValue();

    /**
     * Returns the row position of the node.
     *
     * @return row index
     */
    int getRow();

    /**
     * Returns the column position of the node.
     *
     * @return column index
     */
    int getCol();

    /**
     * Returns the direct child node.
     *
     * @return child node
     */
    Node getSon();
    /**
     * Returns the list of child nodes.
     *
     * @return list of child nodes
     */
    List<Node> getSons();
}
