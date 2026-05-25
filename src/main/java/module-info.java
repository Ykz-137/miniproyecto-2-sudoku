module com.example.sudokuGame {
    requires javafx.controls;
    requires javafx.fxml;
    requires jdk.compiler;


    opens com.example.sudokuGame to javafx.fxml;
    exports com.example.sudokuGame;
}