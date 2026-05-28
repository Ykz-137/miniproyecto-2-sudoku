package com.example.sudokuGame.view;

import com.example.sudokuGame.controller.SudokuController;
import com.example.sudokuGame.model.SudokuModel.SudokuModel;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.IOException;

public class SudokuView extends Stage {

    public SudokuView(SudokuModel model) throws IOException {
        FXMLLoader loader = new FXMLLoader(
                SudokuView.class.getResource("/com/example/sudokuGame/game-view.fxml"));
        Parent root = loader.load();

        /** ← Aquí se inyecta el modelo al controller DESPUÉS de load()
         * no hay comunicacion entre la vista y el modelo
         */
        SudokuController controller = loader.getController();
        controller.initModel(model);

        Scene scene = new Scene(root);
        scene.getStylesheets().add(
                SudokuView.class.getResource("/com/example/sudokuGame/styless.css").toExternalForm());
        setScene(scene);
        show();
        getIcons().add(new Image
                (SudokuView.class.getResource("/com/example/sudokuGame/favicom.jpeg").toExternalForm()));

    }
}
