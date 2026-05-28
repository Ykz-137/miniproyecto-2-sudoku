package com.example.sudokuGame.model.SudokuModel;

import com.example.sudokuGame.model.SudokuPuzzle.SudokuPuzzle;
import com.example.sudokuGame.utils.SudokuGnerator.SudokuGenerator;
import com.example.sudokuGame.utils.SudokuValidator.SudokuValidator;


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
    public SudokuPuzzle getCurrentPuzzle() {
        return currentPuzzle;
    }
    public SudokuPuzzle newPuzzle() {
        this.currentPuzzle = sudokuGenerator.generatePuzzle();
        return this.currentPuzzle;
    }


}
