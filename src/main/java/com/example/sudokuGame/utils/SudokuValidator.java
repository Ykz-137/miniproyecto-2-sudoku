package com.example.sudokuGame.utils;

import com.example.sudokuGame.model.Node;

public class SudokuValidator {

    public SudokuValidator() {

    }

    public boolean isValid(Node root, int row, int col, int number,int rows, int cols) {
        int rowBlock = (int) Math.sqrt(rows);
        int colBlock = cols / rowBlock;
        return isValidRow(root, row, number) &&
                isValidCol(root, col, number) &&
                isValidBlock(root, row, col, number, rowBlock, colBlock);
    }

    private boolean isValidRow(Node root, int row, int number) {
        for (Node column : root.getSons()) {
            Node current = column;
            while (current != null) {
                if (current.getRow() == row && current.getValue() == number) return false;
                current = current.getSon();
            }
        }
        return true;
    }

    private boolean isValidCol(Node root, int col, int number) {
        Node current = root.getSons().get(col);
        while (current != null) {
            if (current.getValue() == number) return false;
            current = current.getSon();
        }
        return true;
    }

    private boolean isValidBlock(Node root, int row, int col, int number, int rowBlock, int colBlock) {
        int startRow = (row / rowBlock) * rowBlock;
        int startCol = (col / colBlock) * colBlock;

        for (int c = startCol; c < startCol + colBlock; c++) {
            Node current = root.getSons().get(c);
            while (current != null) {
                if (current.getRow() >= startRow && current.getRow() < startRow + rowBlock) {
                    if (current.getValue() == number) return false;
                }
                current = current.getSon();
            }
        }
        return true;
    }
}
