package com.example.sudokuGame.model;

import com.example.sudokuGame.utils.SudokuGenerator;
import com.example.sudokuGame.utils.SudokuValidator;


//Clase modelo que contiene todos los sudokus
public class SudokuModel {

    private SudokuPuzzle currentPuzzle;
    private SudokuGenerator sudokuGenerator;
    private SudokuValidator sudokuValidator;

    public SudokuModel(int row, int col, int rowBlock, int colBlock) {
        this.sudokuGenerator = new SudokuGenerator(row, col, rowBlock, colBlock);
        this.sudokuValidator = new SudokuValidator();
        this.currentPuzzle = sudokuGenerator.generatePuzzle();
    }


}
