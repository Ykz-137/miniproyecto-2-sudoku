package com.example.sudokuGame.utils.SudokuValidator;

import com.example.sudokuGame.model.Node.Node;

public interface ISudokuValidator {
    boolean isValidRow(Node root, int row, int col, int number);
    boolean isValidCol(Node root, int col, int row, int number);
    boolean isValidBlock(Node root, int row, int col, int number, int rowBlock, int colBlock);
    boolean isValid(Node root, int row, int col, int number, int rows, int cols);
}
