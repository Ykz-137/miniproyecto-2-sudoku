package com.example.sudokuGame.model.Node;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a node within the Sudoku tree structure.
 *
 * <p>Each node stores:
 * <ul>
 *     <li>A numeric value</li>
 *     <li>Its row position</li>
 *     <li>Its column position</li>
 *     <li>A reference to child nodes</li>
 * </ul>
 *
 * <p>The structure is used to model the Sudoku board
 * as a linked tree-based representation.
 *
 * <p>A node may contain:
 * <ul>
 *     <li>A list of child nodes (sons)</li>
 *     <li>A direct child reference for vertical traversal</li>
 * </ul>
 *
 * @author Yoskar Alomia Alvarado
 * @version 1.0
 * @since 1.0
 */
public class Node extends AdaptarClass{

    /**
     * Value stored in the node.
     */
    int value;
    /**
     * Row position of the node.
     */
    int row;
    /**
     * List of child nodes.
     */
    int col;

    /**
     * List of child nodes.
     */
    List<Node> sons;

    /**
     * Direct child node reference.
     */
    Node son;

    /**
     * Creates a node with the specified data.
     *
     * @param value value stored in the node
     * @param row row position
     * @param col column position
     */
    public Node(int value,  int row, int col) {
        this.value = value;
        this.row = row;
        this.col = col;
        sons = new ArrayList<>();
        son = null;
    }
    /**
     * Returns the direct child node.
     *
     * @return the child node
     */
    public Node getSon() { return son; }

    /**
     * Returns the list of child nodes.
     *
     * @return list of child nodes
     */
    public List<Node> getSons() { return sons;}

    /**
     * Returns the value stored in the node.
     *
     * @return node value
     */
    public int getValue() { return value; }

    /**
     * Returns the row position.
     *
     * @return row index
     */
    public int getRow() { return row; }

    /**
     * Returns the column position.
     *
     * @return column index
     */
    public int getCol() { return col; }


    /**
     * Updates the node value.
     *
     * @param value new value
     */
    public void setValue(int value) { this.value = value; }
}
