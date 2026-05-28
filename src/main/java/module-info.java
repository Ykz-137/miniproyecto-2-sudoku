module com.example.sudokuGame {
    requires javafx.controls;
    requires javafx.fxml;
    requires jdk.compiler;


    opens com.example.sudokuGame to javafx.fxml;

    opens com.example.sudokuGame.controller to javafx.fxml;
    opens com.example.sudokuGame.view to javafx.fxml;
    exports com.example.sudokuGame;
}