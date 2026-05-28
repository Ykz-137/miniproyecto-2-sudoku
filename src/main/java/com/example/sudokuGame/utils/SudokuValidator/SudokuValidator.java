package com.example.sudokuGame.utils.SudokuValidator;

import com.example.sudokuGame.model.Node.Node;

public class SudokuValidator implements ISudokuValidator {

    public SudokuValidator() {

    }
    // Pasa col como parámetro para excluir la celda actual
    public boolean isValidRow(Node root, int row, int col, int number) {
        for (Node column : root.getSons()) {
            Node current = column;
            while (current != null) {
                if (current.getRow() == row
                        && current.getCol() != col   // ← excluye la celda actual
                        && current.getValue() == number) {
                    System.out.println("  BLOQUEADO por nodo en (" + current.getRow() + "," + current.getCol() + ") = " + current.getValue());
                    return false;
                }
                current = current.getSon();
            }
        }
        return true;
    }

    public boolean isValidCol(Node root, int col, int row, int number) {
        Node current = root.getSons().get(col);
        while (current != null) {
            if (current.getRow() != row              // ← excluye la celda actual
                    && current.getValue() == number) {
                return false;
            }
            current = current.getSon();
        }
        return true;
    }

    public boolean isValidBlock(Node root, int row, int col, int number, int rowBlock, int colBlock) {
        int startRow = (row / rowBlock) * rowBlock;
        int startCol = (col / colBlock) * colBlock;
        System.out.println("  Bloque: filas " + startRow + "-" + (startRow+rowBlock-1)
                + ", cols " + startCol + "-" + (startCol+colBlock-1));
        for (int c = startCol; c < startCol + colBlock; c++) {
            Node current = root.getSons().get(c);
            while (current != null) {
                if (current.getRow() >= startRow && current.getRow() < startRow + rowBlock) {
                    if (current.getRow() != row || current.getCol() != col) { // ← excluye la celda actual
                        if (current.getValue() == number) return false;
                    }
                }
                current = current.getSon();
            }
        }
        return true;
    }

    // isValid principal también actualiza las firmas
    public boolean isValid(Node root, int row, int col, int number, int rows, int cols) {
        int rowBlock = (int) Math.sqrt(rows);
        int colBlock = cols / rowBlock;
        return isValidRow(root, row, col, number) &&
                isValidCol(root, col, row, number) &&
                isValidBlock(root, row, col, number, rowBlock, colBlock);
    }
}
