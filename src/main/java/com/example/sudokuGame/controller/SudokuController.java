package com.example.sudokuGame.controller;

import com.example.sudokuGame.model.Node.Node;
import com.example.sudokuGame.model.SudokuModel.SudokuModel;
import com.example.sudokuGame.model.SudokuPuzzle.SudokuPuzzle;
import com.example.sudokuGame.utils.SudokuSolver.SudokuSolver;
import com.example.sudokuGame.utils.SudokuValidator.SudokuValidator;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;

import java.util.List;

/**
 * Main controller for the Sudoku game.
 *
 * <p>This controller manages:
 * <ul>
 *     <li>User interactions with the graphical interface</li>
 *     <li>Communication between the view and the model</li>
 *     <li>Board rendering and visual updates</li>
 *     <li>Sudoku validation and game progress</li>
 * </ul>
 *
 * <p>The controller is automatically instantiated by JavaFX
 * when the FXML file is loaded.
 *
 * <p>It follows the MVC (Model-View-Controller) architecture
 * pattern.
 *
 * @author Wilson Pinto Cordoba
 * @version 1.0
 * @since 1.0
 */
public class SudokuController {

    @FXML private Button btnClear;
    @FXML private Button btnDelete;
    @FXML private Button btnHelp;
    @FXML private Button btnNewGame;
    @FXML private GridPane gridSudoku;
    @FXML private ImageView imageIcon;
    @FXML private Label lblCounter;
    private int win = 0;
    @FXML private Label lblProgress;
    @FXML private Label lblStatusMsg;
    @FXML private ProgressBar progressBar;


    private SudokuModel model;
    private SudokuPuzzle puzzle;
    private SudokuValidator validator;
    private Label selectedLabel = null;
    private int totalCells;
    private int filledCells = 0;
    private MessageHelper helper = new MessageHelper();


    /**
     * Initializes the controller with the Sudoku model.
     *
     * <p>This method is called from the view after
     * the FXML file is loaded because JavaFX controllers
     * cannot directly receive constructor parameters.
     *
     * <p>The method initializes:
     * <ul>
     *     <li>The current puzzle</li>
     *     <li>The Sudoku validator</li>
     *     <li>The board rendering</li>
     *     <li>The progress display</li>
     * </ul>
     *
     * @param model the Sudoku game model
     */
    public void initModel(SudokuModel model) {
        this.model = model;
        this.puzzle = model.getCurrentPuzzle();
        this.validator = new SudokuValidator();
        renderBoard();
        updateProgress();
    }

    /**
     * Helper class used to display status messages
     * in the Sudoku interface.
     *
     * <p>This class manages:
     * <ul>
     *     <li>Error messages</li>
     *     <li>Success messages</li>
     *     <li>Status label cleanup</li>
     * </ul>
     *
     * <p>The helper updates the visual styles
     * of the status label according to the
     * message type.
     */
    private class MessageHelper {

        /**
         * Displays an error message in the status label.
         *
         * @param msg error message to display
         */
        void showError(String msg) {
            lblStatusMsg.getStyleClass().remove("cell-error-label");
            lblStatusMsg.getStyleClass().add("cell-error");
            lblStatusMsg.setText(msg);
        }

        /**
         * Displays a success message in the status label.
         *
         * @param msg success message to display
         */
        void showSuccess(String msg) {
            lblStatusMsg.getStyleClass().remove("cell-error");
            lblStatusMsg.getStyleClass().remove("cell-error-label");
            lblStatusMsg.setText(msg);
        }

        /**
         * Clears the status label and removes
         * all related visual styles.
         */
        void clear() {
            lblStatusMsg.getStyleClass().remove("cell-error");
            lblStatusMsg.getStyleClass().remove("cell-error-label");
            lblStatusMsg.setText("");
        }
    }


    /**
     * Renders the Sudoku board in the GridPane.
     *
     * <p>The method updates each cell according to
     * the current puzzle state.
     *
     * <ul>
     *     <li>Prefilled cells are marked as non-editable</li>
     *     <li>Empty cells are enabled for user interaction</li>
     *     <li>Previous visual styles are cleared</li>
     * </ul>
     */
    private void renderBoard() {
        filledCells = 0;
        totalCells = 0;

        for (javafx.scene.Node node : gridSudoku.getChildren()) {
            if (!(node instanceof Label label)) continue;
            int[] pos = (int[]) label.getUserData();
            if (pos == null) continue;
            int row = pos[0];
            int col = pos[1];

            // Limpiar todos los estilos variables antes de reasignar
            label.getStyleClass().removeAll(
                    "prefilled", "cell-error", "selected",
                    "cell-num-1-label", "cell-num-2-label", "cell-num-3-label",
                    "cell-num-4-label", "cell-num-5-label", "cell-num-6-label"
            );
            lblStatusMsg.getStyleClass().remove("cell-error-label");
            lblStatusMsg.getStyleClass().remove("cell-error");

            Node treeNode = getTreeNode(col, row);
            if (treeNode == null) continue;

            if (treeNode.getValue() != 0) {
                // Celda con valor prefijado: no editable
                label.setText(String.valueOf(treeNode.getValue()));
                label.getStyleClass().removeAll("cell-error", "selected");
                label.getStyleClass().add("cell-prefilled");
                label.setOnMouseClicked(null);
            } else {
                // Celda vacía: el usuario puede interactuar con ella
                label.setText("");
                label.getStyleClass().removeAll("cell-prefilled", "cell-error", "selected");
                label.setOnMouseClicked(this::SelectLabel);
                totalCells++;
            }
        }
        updateProgress();
    }

    /**
     * Handles cell selection events.
     *
     * <p>The selected cell is highlighted and
     * previous selections are cleared.
     *
     * @param event mouse click event
     */
    @FXML
    void SelectLabel(MouseEvent event) {
        if (selectedLabel != null) {
            selectedLabel.getStyleClass().remove("selected");
        }
        selectedLabel = (Label) event.getSource();
        selectedLabel.getStyleClass().add("selected");
        helper.clear();
        gridSudoku.requestFocus();
    }



    /**
     * Inserts number 1 into the selected cell.
     *
     * @param event button action event
     */
    @FXML void handleOne(ActionEvent event)   { setNumber(1); }
    /**
     * Inserts number 2 into the selected cell.
     *
     * @param event button action event
     */
    @FXML void handleTwo(ActionEvent event)   { setNumber(2); }
    /**
     * Inserts number 3 into the selected cell.
     *
     * @param event button action event
     */
    @FXML void handleThree(ActionEvent event) { setNumber(3); }
    /**
     * Inserts number 4 into the selected cell.
     *
     * @param event button action event
     */
    @FXML void handleFour(ActionEvent event)  { setNumber(4); }
    /**
     * Inserts number 5 into the selected cell.
     *
     * @param event button action event
     */
    @FXML void handleFive(ActionEvent event)  { setNumber(5); }
    /**
     * Inserts number 6 into the selected cell.
     *
     * @param event button action event
     */
    @FXML void handleSix(ActionEvent event)   { setNumber(6); }

    /**
     * Inserts a number into the selected cell.
     *
     * <p>The method validates:
     * <ul>
     *     <li>If a cell is selected</li>
     *     <li>If the cell is editable</li>
     *     <li>If the move follows Sudoku rules</li>
     * </ul>
     *
     * <p>Valid numbers are displayed normally,
     * while invalid numbers are marked visually
     * as errors.
     *
     * @param number value to insert
     */
    private void setNumber(int number) {
        if (selectedLabel == null) {
            helper.showError("Selecciona una celda primero");
            return;
        }

        int[] pos = (int[]) selectedLabel.getUserData();
        int row = pos[0];
        int col = pos[1];


        boolean allowed = puzzle.setNumber(row, col, number);
        if (!allowed) {
            helper.showError("Celda fija, no se puede modificar");
            return;
        }


        boolean valid = validator.isValid(
                puzzle.getBoard().getRoot(), row, col, number,
                puzzle.getRows(), puzzle.getCols()
        );

        String prev = selectedLabel.getText();


        selectedLabel.getStyleClass().removeAll(
                "cell-num-1-label","cell-num-2-label","cell-num-3-label",
                "cell-num-4-label","cell-num-5-label","cell-num-6-label","selected"
        );

        if (!valid) {

            selectedLabel.setText(String.valueOf(number));
            selectedLabel.getStyleClass().add("cell-error");
            helper.showError("¡Número repetido en fila, columna o bloque!");
        } else {

            selectedLabel.setText(String.valueOf(number));
            selectedLabel.getStyleClass().removeAll("selected", "cell-error");
            selectedLabel.getStyleClass().add("cell-num-" + number + "-label");
            helper.clear();
        }


        if (prev == null || prev.isEmpty()) {
            filledCells++;
            updateProgress();
        }
        selectedLabel = null;

        if (valid && puzzle.isComplete()) {
            helper.showSuccess("¡Felicidades, completaste el Sudoku! 🎉");
            win++;
            lblCounter.setText(String.valueOf(win));
            progressBar.setProgress(1.0);
        }
    }

    /**
     * Deletes the value from the selected cell.
     *
     * <p>Fixed cells cannot be deleted.
     * The board state and progress bar
     * are updated accordingly.
     *
     * @param event button action event
     */
    @FXML
    void handleDelete(ActionEvent event) {
        if (selectedLabel == null) {
            helper.showError("Selecciona una celda primero");
            return;
        }
        if (selectedLabel.getStyleClass().contains("prefilled")) {
            helper.showError("No puedes borrar una celda fija");
            selectedLabel.getStyleClass().remove("selected");
            selectedLabel = null;
            return;
        }

        int[] pos = (int[]) selectedLabel.getUserData();
        int row = pos[0];
        int col = pos[1];

        String prev = selectedLabel.getText();
        puzzle.setNumber(row, col, 0);
        selectedLabel.setText("");
        selectedLabel.getStyleClass().removeAll(
                "selected", "cell-error",
                "cell-num-1-label","cell-num-2-label","cell-num-3-label",
                "cell-num-4-label","cell-num-5-label","cell-num-6-label"
        );
        selectedLabel = null;
        helper.clear();


        if (prev != null && !prev.isEmpty()) {
            filledCells = Math.max(0, filledCells - 1);
            updateProgress();
        }
    }

    /**
     * Applies a hint generated by the Sudoku solver.
     *
     * <p>A random incorrect or empty cell
     * is automatically filled with the
     * correct value from the solution.
     *
     * @param event button action event
     */
    @FXML
    void handleHelp(ActionEvent event) {
        List<Integer> hint = SudokuSolver.getHint(puzzle);

        if (hint.isEmpty()) {
            helper.showSuccess("¡El tablero ya está correcto!");
            return;
        }

        int hintRow = hint.get(0);
        int hintCol = hint.get(1);
        int hintVal = hint.get(2);

        puzzle.setNumber(hintRow, hintCol, hintVal);


        for (javafx.scene.Node node : gridSudoku.getChildren()) {
            if (!(node instanceof Label label)) continue;
            int[] pos = (int[]) label.getUserData();
            if (pos == null) continue;
            if (pos[0] == hintRow && pos[1] == hintCol) {
                String prev = label.getText();
                label.getStyleClass().removeAll(
                        "cell-error", "selected",
                        "cell-num-1-label","cell-num-2-label","cell-num-3-label",
                        "cell-num-4-label","cell-num-5-label","cell-num-6-label"
                );
                label.getStyleClass().add("cell-num-" + hintVal + "-label");
                label.setText(String.valueOf(hintVal));
                if (prev == null || prev.isEmpty()) {
                    filledCells++;
                    updateProgress();
                }
                break;
            }
        }
        helper.showSuccess("Pista aplicada en fila " + hintRow + ", columna " + hintCol);

        if (puzzle.isComplete()) {
            helper.showSuccess("¡Felicidades, completaste el Sudoku! 🎉");
            win++;
            lblCounter.setText(String.valueOf(win));
        }
    }

    /**
     * Generates a new Sudoku puzzle.
     *
     * <p>The current board state is cleared
     * and a new puzzle is rendered.
     *
     * @param event button action event
     */
    @FXML
    void handleNewGame(ActionEvent event) {
        puzzle = model.newPuzzle();
        if (selectedLabel != null) {
            selectedLabel.getStyleClass().removeAll("selected", "cell-error",
                    "cell-num-1-label","cell-num-2-label","cell-num-3-label",
                    "cell-num-4-label","cell-num-5-label","cell-num-6-label");
            selectedLabel = null;
        }
        helper.clear();
        renderBoard();
    }

    /**
     * Clears all user-entered values from the board.
     *
     * <p>Prefilled cells remain unchanged.
     *
     * @param event button action event
     */
    @FXML
    void handleClear(ActionEvent event) {
        for (javafx.scene.Node node : gridSudoku.getChildren()) {
            if (!(node instanceof Label label)) continue;
            if (label.getStyleClass().contains("cell-prefilled")) continue;

            int[] pos = (int[]) label.getUserData();
            if (pos == null) continue;
            puzzle.setNumber(pos[0], pos[1], 0); // Borrar en el modelo
            label.setText("");
            label.getStyleClass().removeAll("cell-error", "selected", "cell.prefilled",
                    "cell-num-1-label","cell-num-2-label","cell-num-3-label",
                    "cell-num-4-label","cell-num-5-label","cell-num-6-label");
        }
        filledCells = 0;
        selectedLabel = null;
        helper.clear();
        updateProgress();
    }

    /**
     * Initializes JavaFX components after loading the FXML.
     *
     * <p>This method:
     * <ul>
     *     <li>Configures board cell styles</li>
     *     <li>Stores cell coordinates</li>
     *     <li>Registers mouse and keyboard events</li>
     *     <li>Loads interface resources</li>
     * </ul>
     */
    @FXML
    public void initialize() {
        for (javafx.scene.Node node : gridSudoku.getChildren()) {
            if (node instanceof Label label) {
                label.getStyleClass().add("cell");
                label.setUserData(new int[]{
                        orZero(GridPane.getRowIndex(node)),
                        orZero(GridPane.getColumnIndex(node))
                });
                label.setOnMouseClicked(this::SelectLabel);
            }
        }

        gridSudoku.setOnKeyPressed(event -> {
            switch (event.getCode()) {
                case DELETE, BACK_SPACE -> handleDelete(null);
                case DIGIT1, NUMPAD1 -> setNumber(1);
                case DIGIT2, NUMPAD2 -> setNumber(2);
                case DIGIT3, NUMPAD3 -> setNumber(3);
                case DIGIT4, NUMPAD4 -> setNumber(4);
                case DIGIT5, NUMPAD5 -> setNumber(5);
                case DIGIT6, NUMPAD6 -> setNumber(6);
                default -> {
                    String key = event.getText();
                    if (key != null && !key.isEmpty() && Character.isDigit(key.charAt(0))) {
                        if (selectedLabel != null) {
                            helper.showError("Número no válido, ingresa del 1 al 6");
                        } else {
                            helper.showError("Selecciona una celda primero");
                        }
                    }
                }
            }
        });
        gridSudoku.setFocusTraversable(true);

        java.io.InputStream imgStream = getClass().getResourceAsStream(
                "/com/example/sudokuGame/lapiz.png"
        );
        if (imgStream != null) {
            javafx.scene.image.Image image = new javafx.scene.image.Image(imgStream);
            imageIcon.setImage(image);
        }
    }

    /**
     * Converts a nullable Integer into a safe int value.
     *
     * @param val integer value that may be null
     * @return the integer value or 0 if null
     */
    private int orZero(Integer val) {
        return val == null ? 0 : val;
    }

    /**
     * Retrieves a node from the Sudoku tree structure.
     *
     * @param col target column
     * @param row target row
     * @return node at the specified position
     */
    private Node getTreeNode(int col, int row) {
        Node n = puzzle.getBoard().getRoot().getSons().get(col);
        while (n != null && n.getRow() != row) n = n.getSon();
        return n;
    }

    /**
     * Updates the game progress display.
     *
     * <p>The progress bar and label are updated
     * according to the number of correctly
     * filled cells.
     */
    private void updateProgress() {
        if (totalCells == 0) {
            progressBar.setProgress(0);
            lblProgress.setText("0 / 0");
            return;
        }
        double progress = (double) filledCells / totalCells;
        progressBar.setProgress(progress);
        lblProgress.setText(filledCells + " / " + totalCells);
    }
}