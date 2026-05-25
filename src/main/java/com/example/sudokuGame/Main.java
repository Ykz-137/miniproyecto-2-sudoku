package com.example.sudokuGame;

import com.example.sudokuGame.model.DataTree;
import com.example.sudokuGame.model.SudokuPuzzle;
import com.example.sudokuGame.utils.SudokuGenerator;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        SudokuGenerator generator = new SudokuGenerator(6, 6, 2, 3);
        SudokuPuzzle puzzle = generator.generatePuzzle();

        System.out.println("--- BOARD ---");
        puzzle.getBoard().showTree();

        System.out.println("--- SOLUTION ---");
        puzzle.getSolution().showTree();

        System.out.println("--- PREFILLED ---");
        puzzle.getPrefilled().showTree();

    }
}
