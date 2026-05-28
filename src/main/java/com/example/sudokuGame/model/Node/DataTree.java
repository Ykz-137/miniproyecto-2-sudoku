package com.example.sudokuGame.model.Node;

/**
 * Represents a tree-based structure used to store
 * the Sudoku board.
 *
 * <p>The structure organizes nodes by columns,
 * where:
 * <ul>
 *     <li>The root node contains references to column nodes</li>
 *     <li>Each column node links vertically through child nodes</li>
 * </ul>
 *
 * <p>This class provides methods for:
 * <ul>
 *     <li>Creating an empty Sudoku structure</li>
 *     <li>Copying the current tree</li>
 *     <li>Displaying the tree contents</li>
 * </ul>
 *
 * @author Yoskar Alomia Alvarado
 * @version 1.0
 * @since 1.0
 */
public class DataTree extends AdaptarClass {

    /**
     * Root node of the tree.
     */
    Node root;
    /**
     * Total number of rows.
     */
    private int rows;

    /**
     * Total number of columns.
     */
    private int cols;


    /**
     * Creates the tree structure with a root node.
     *
     * <p>The root node uses the position (-1, -1)
     * as a special identifier.
     */
    public DataTree() {
        root = new  Node(0, -1, -1);
    }

    /**
     * Creates an empty Sudoku tree.
     *
     * <p>The structure is organized by columns,
     * and each node is linked vertically.
     *
     * @param row total rows
     * @param col total columns
     */
    public void createTree(int row, int col) {
        this.rows = row;
        this.cols = col;
        for(int i = 0; i < col; i++) {
            Node parents = new  Node(0, 0, i);
            root.sons.add(parents);
            Node actual = parents;
            for(int j = 1; j < row; j++) {
                actual.son = new Node(0, j, i);
                actual = actual.son;
            }
        }
    }

    /**
     * Creates a deep copy of the current tree.
     *
     * <p>All node values are duplicated into
     * a new tree structure.
     *
     * @return copied tree
     */
    public DataTree copyTree(){
        DataTree copy = new DataTree();
        copy.createTree(rows, cols);
        for (int col = 0; col < root.getSons().size(); col++) {
            Node original = root.getSons().get(col);
            Node copyNode = copy.getRoot().getSons().get(col);
            while (original != null && copyNode != null) {
                copyNode.setValue(original.getValue());
                original = original.getSon();
                copyNode = copyNode.getSon();
            }
        }
        return copy;
    }

    /**
     * Displays the tree structure in the console.
     *
     * <p>This method is mainly intended for
     * debugging and testing purposes.
     *
     * <p>Each node displays:
     * <ul>
     *     <li>Row position</li>
     *     <li>Column position</li>
     *     <li>Stored value</li>
     * </ul>
     */
    public void showTree() {
        for (Node column : root.sons) {
            Node actual = column;
            while (actual != null) {
                System.out.print("(" + actual.row + "," + actual.col + ") " + " = " + actual.value);
                actual = actual.son;
            }
            System.out.println();
        }
    }

    /**
     * Returns the root node of the tree.
     *
     * @return root node
     */
    public Node getRoot() {return root;}
}
