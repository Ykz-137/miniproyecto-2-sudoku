package com.example.sudokuGame.view;

import com.example.sudokuGame.controller.SudokuController;
import com.example.sudokuGame.model.SudokuModel.SudokuModel;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * Represents the main view of the Sudoku game.
 *
 * <p>This class is responsible for:
 * <ul>
 *     <li>Loading the FXML layout of the game.</li>
 *     <li>Connecting the controller with the game model.</li>
 *     <li>Creating and configuring the main application window.</li>
 *     <li>Applying styles and application icon.</li>
 * </ul>
 *
 * <p>The communication between the view and the model is handled
 * through the controller following the MVC pattern.
 *
 * @author Wilson Pinto Cordoba
 * @version 1.0
 * @since 1.0
 */

public class SudokuView extends Stage {

    /**
     * Creates and initializes the Sudoku game window.
     *
     * <p>The constructor loads the FXML file, obtains the controller,
     * injects the model into the controller, applies the stylesheet,
     * sets the application icon, and displays the window.
     *
     * @param model the Sudoku game model containing the game state and logic
     * @throws IOException if the FXML file or resources cannot be loaded
     */

    public SudokuView(SudokuModel model) throws IOException {
        FXMLLoader loader = new FXMLLoader(
                SudokuView.class.getResource("/com/example/sudokuGame/game-view.fxml"));
        Parent root = loader.load();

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
