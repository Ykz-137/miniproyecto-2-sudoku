package com.example.sudokuGame.model.Node;

//Estructura tipo arbol
public class DataTree extends AdaptarClass {
    Node root;
    private int rows; //Filas
    private int cols; //Columnas

    //Crea un nodo raiz con posicion (-1,-1)
    public DataTree() {
        root = new  Node(0, -1, -1);
    }

    //Crea arbol vacio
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

    //Crea una copia del arbol actual (con datos)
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

    //Metodo experimental (muestra el valor del nodo y su posicion)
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

    //Devuelve el nodo raiz
    public Node getRoot() {return root;}
}
