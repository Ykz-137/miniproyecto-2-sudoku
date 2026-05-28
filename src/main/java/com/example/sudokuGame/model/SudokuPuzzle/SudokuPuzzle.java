package com.example.sudokuGame.model.SudokuPuzzle;


import com.example.sudokuGame.model.Node.DataTree;
import com.example.sudokuGame.model.Node.Node;

import java.util.Objects;

//Clase que contiene el Sudoku, la solucion y el metodo que verifica si esta completo
public class SudokuPuzzle {
    private final int rows;
    private final int cols;
    private final DataTree board; //Sudoku listo para rellenar
    private final DataTree solutions; //Sudoku solucionado
    private final DataTree prefilled; //Los numeros por defecto (contiene 0 = nada; 1 = algo)

    public SudokuPuzzle(int rows, int cols, DataTree board, DataTree solutions) {
        this.rows = rows;
        this.cols = cols;
        this.board = board;
        this.solutions = solutions;
        this.prefilled = new DataTree();
        this.prefilled.createTree(rows, cols);

        // llenar prefilled según board
        for (int col = 0; col < cols; col++) {
            //Recorre las columnas
            Node boardNode = board.getRoot().getSons().get(col); //Sudoku
            Node preNode = prefilled.getRoot().getSons().get(col); //Numeros por defecto

            //recorre todas las filas de la columna
            while (boardNode != null && preNode != null) {
                if (boardNode.getValue() != 0) {
                    preNode.setValue(1); // es fija
                }
                boardNode = boardNode.getSon();
                preNode = preNode.getSon();
            }
        }
    }

    public DataTree getBoard() { return this.board;}
    public int getRows() { return this.rows;}
    public int getCols() { return this.cols;}
    public DataTree getPrefilled() { return this.prefilled;}
    public DataTree getSolution() { return this.solutions;}

    public boolean setNumber(int row, int col, int number) {
        Node pre = prefilled.getRoot().getSons().get(col);
        while (pre != null && pre.getRow() != row) {
            pre = pre.getSon();
        }
        if (pre != null && pre.getValue() == 1) {
            return false;
        }

        Node node = board.getRoot().getSons().get(col);
        while (node != null && node.getRow() != row) {
            node = node.getSon();
        }
        if (node != null) {
            node.setValue(number);
        }
        return true;
    }
    public boolean isComplete(){
        for (int col = 0; col < cols; col++) {
            Node boardComplete = board.getRoot().getSons().get(col);
            Node boardSolution = solutions.getRoot().getSons().get(col);

            while (boardSolution != null && boardComplete != null) {
                //Verifica que cada valor en cada nodo sean los mismos
                if (!Objects.equals(boardComplete.getValue(), boardSolution.getValue())) {
                    return false; //Falso en caso de que uni sea diferente
                }
                //El nodo hijo pasa a ser el actual
                //Baja en cadena hasta llegar a null
                boardSolution = boardSolution.getSon();
                boardComplete = boardComplete.getSon();
            }

        }
        return true;

    }

}
