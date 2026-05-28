package com.example.sudokuGame.model.Node;

import java.util.List;

/**
 * Adapter class that connects the {@link DataTree}
 * and {@link Node} structures with their interfaces.
 *
 * <p>This class provides a common implementation layer
 * for:
 * <ul>
 *     <li>{@link IdataTree}</li>
 *     <li>{@link Inode}</li>
 * </ul>
 *
 * <p>The adapter uses runtime type checking
 * to delegate method calls to the correct implementation.
 *
 * <p>This design allows both tree and node structures
 * to share common behaviors while maintaining
 * interface compatibility.
 *
 * @author Wilson Pinto Cordoba
 * @version 1.0
 * @since 1.0
 */
public class AdaptarClass implements IdataTree, Inode {


    /**
     * Default constructor for the adapter class.
     */
    public AdaptarClass() {

    }


    /**
     * Creates an empty tree structure.
     *
     * <p>If the current object is an instance
     * of {@link DataTree}, the method delegates
     * the creation process to it.
     *
     * @param row total rows
     * @param col total columns
     */
    @Override
    public void createTree(int row, int col) {
        if (this instanceof DataTree dt) {
            dt.createTree(row, col);
        }
    }

    /**
     * Creates a copy of the current tree.
     *
     * <p>If the current object is an instance
     * of {@link DataTree}, the copy operation
     * is delegated to it.
     *
     * @return copied tree or null if unsupported
     */
    @Override
    public DataTree copyTree() {
        if (this instanceof DataTree dt) {
            return dt.copyTree();
        }
        return null;
    }

    /**
     * Initializes a node structure.
     *
     * <p>This method is intentionally empty because
     * node initialization is handled directly
     * by the {@link Node} constructor.
     *
     * @param value node value
     * @param row row position
     * @param col column position
     */
    @Override
    public void Node(int value, int row, int col) {
    }

    /**
     * Returns the value stored in the node.
     *
     * @return node value or 0 if unsupported
     */
    @Override
    public int getValue() {
        if (this instanceof Node n) return n.getValue();
        return 0;
    }

    /**
     * Returns the row position of the node.
     *
     * @return row index or 0 if unsupported
     */
    @Override
    public int getRow() {
        if (this instanceof Node n) return n.getRow();
        return 0;
    }


    /**
     * Returns the column position of the node.
     *
     * @return column index or 0 if unsupported
     */
    @Override
    public int getCol() {
        if (this instanceof Node n) return n.getCol();
        return 0;
    }
    /**
     * Returns the direct child node.
     *
     * <p>This default implementation returns null.
     *
     * @return child node or null
     */
    @Override
    public Node getSon(){return null;}


    /**
     * Returns the list of child nodes.
     *
     * <p>This default implementation returns null.
     *
     * @return list of child nodes or null
     */
    @Override
    public List<Node> getSons(){return null;}
}