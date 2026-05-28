package com.example.sudokuGame;

import com.example.sudokuGame.model.SudokuModel.SudokuModel;
import com.example.sudokuGame.view.SudokuView;
import javafx.application.Application;
import javafx.stage.Stage;

import java.io.IOException;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) throws IOException {
        SudokuModel model = new SudokuModel(6, 6, 2, 3);
        SudokuView view = new SudokuView(model);
    }
}
