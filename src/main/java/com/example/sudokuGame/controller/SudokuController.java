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
 * Controlador principal del juego Sudoku.
 * Se encarga de manejar todos los eventos de la interfaz gráfica,
 * comunicar la vista con el modelo y mantener el estado visual del tablero.
 * JavaFX lo instancia automáticamente al cargar el archivo FXML.
 */
public class SudokuController {

    // ── Componentes de la interfaz gráfica (inyectados por JavaFX desde el FXML) ──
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

    // ── Estado interno del controlador ───────────────────────
    private SudokuModel model;           // Modelo que contiene la lógica del juego
    private SudokuPuzzle puzzle;         // Puzzle actual con tablero, solución y prefijados
    private SudokuValidator validator;   // Validador de movimientos (fila, columna, bloque)
    private Label selectedLabel = null;  // Celda actualmente seleccionada por el usuario
    private int totalCells;              // Total de celdas vacías al inicio de la partida
    private int filledCells = 0;         // Celdas que el usuario ha rellenado correctamente

    /**
     * Inicializa el controlador con el modelo del juego.
     * Este método es llamado desde SudokuView después de cargar el FXML,
     * ya que JavaFX no permite pasar parámetros al controlador directamente.
     * Aquí se obtiene el puzzle actual, se crea el validador y se pinta
     * el tablero por primera vez.
     *
     * @param model El modelo que contiene el generador y el puzzle actual
     */
    public void initModel(SudokuModel model) {
        this.model = model;
        this.puzzle = model.getCurrentPuzzle();
        this.validator = new SudokuValidator();
        renderBoard();
        updateProgress();
    }

    /**
     * Recorre todos los Labels del GridPane y los pinta según el estado
     * actual del puzzle en el modelo.
     * Las celdas con valor prefijado se marcan como no editables y se les
     * aplica el estilo "cell-prefilled". Las celdas vacías quedan habilitadas
     * para que el usuario pueda seleccionarlas y escribir en ellas.
     * También limpia los estilos visuales anteriores para que no queden
     * residuos de partidas previas.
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
     * Maneja el evento de clic sobre una celda del tablero.
     * Quita el estilo "selected" de la celda anteriormente seleccionada,
     * marca la nueva celda como seleccionada y limpia cualquier mensaje
     * de error visible. También solicita el foco al GridPane para que
     * los eventos de teclado funcionen correctamente.
     *
     * @param event El evento de ratón que contiene la celda clickeada
     */
    @FXML
    void SelectLabel(MouseEvent event) {
        if (selectedLabel != null) {
            selectedLabel.getStyleClass().remove("selected");
        }
        selectedLabel = (Label) event.getSource();
        selectedLabel.getStyleClass().add("selected");
        lblStatusMsg.getStyleClass().remove("cell-error-label");
        lblStatusMsg.getStyleClass().remove("cell-error");
        lblStatusMsg.setText("");
        gridSudoku.requestFocus();
    }

    // ── Manejadores de los botones numéricos (1 al 6) ────────

    /** Escribe el número 1 en la celda seleccionada */
    @FXML void handleOne(ActionEvent event)   { setNumber(1); }
    /** Escribe el número 2 en la celda seleccionada */
    @FXML void handleTwo(ActionEvent event)   { setNumber(2); }
    /** Escribe el número 3 en la celda seleccionada */
    @FXML void handleThree(ActionEvent event) { setNumber(3); }
    /** Escribe el número 4 en la celda seleccionada */
    @FXML void handleFour(ActionEvent event)  { setNumber(4); }
    /** Escribe el número 5 en la celda seleccionada */
    @FXML void handleFive(ActionEvent event)  { setNumber(5); }
    /** Escribe el número 6 en la celda seleccionada */
    @FXML void handleSix(ActionEvent event)   { setNumber(6); }

    /**
     * Método central para escribir un número en la celda seleccionada.
     * Primero verifica que la celda no sea prefijada consultando al modelo.
     * Luego valida si el número es correcto según las reglas del Sudoku
     * (sin repetir en fila, columna ni bloque 2x3). Si el número es inválido,
     * lo escribe igual pero marca la celda con estilo de error. Si es válido,
     * lo escribe con el estilo de color correspondiente al número.
     * Al final verifica si el puzzle está completo para mostrar el mensaje
     * de felicitación.
     *
     * @param number El número del 1 al 6 que se quiere escribir
     */
    private void setNumber(int number) {
        if (selectedLabel == null) {
            lblStatusMsg.setText("Selecciona una celda primero");
            return;
        }

        int[] pos = (int[]) selectedLabel.getUserData();
        int row = pos[0];
        int col = pos[1];

        // Verificar que la celda no sea prefijada antes de cualquier otra cosa
        boolean allowed = puzzle.setNumber(row, col, number);
        if (!allowed) {
            lblStatusMsg.setText("Celda fija, no se puede modificar");
            return;
        }

        // Validar si el número cumple las reglas del Sudoku
        boolean valid = validator.isValid(
                puzzle.getBoard().getRoot(), row, col, number,
                puzzle.getRows(), puzzle.getCols()
        );

        String prev = selectedLabel.getText();

        // Quitar estilos de color anteriores antes de asignar el nuevo
        selectedLabel.getStyleClass().removeAll(
                "cell-num-1-label","cell-num-2-label","cell-num-3-label",
                "cell-num-4-label","cell-num-5-label","cell-num-6-label","selected"
        );

        if (!valid) {
            // Número inválido: se escribe igual pero se marca visualmente como error
            selectedLabel.setText(String.valueOf(number));
            selectedLabel.getStyleClass().add("cell-error");
            lblStatusMsg.getStyleClass().remove("cell-error");
            lblStatusMsg.getStyleClass().add("cell-error-label");
            lblStatusMsg.setText("¡Número repetido en fila, columna o bloque!");
        } else {
            // Número válido: se escribe con el estilo de color del número
            selectedLabel.setText(String.valueOf(number));
            selectedLabel.getStyleClass().removeAll("selected", "cell-error");
            selectedLabel.getStyleClass().add("cell-num-" + number + "-label");
            lblStatusMsg.getStyleClass().remove("cell-error");
            lblStatusMsg.getStyleClass().remove("cell-error-label");
            lblStatusMsg.setText("");
        }

        // Actualizar el progreso solo si la celda estaba vacía antes
        if (prev == null || prev.isEmpty()) {
            filledCells++;
            updateProgress();
        }
        selectedLabel = null;

        // Verificar si el jugador completó el Sudoku correctamente
        if (valid && puzzle.isComplete()) {
            lblStatusMsg.setText("¡Felicidades, completaste el Sudoku! 🎉");
            win++;
            lblCounter.setText(String.valueOf(win));
            progressBar.setProgress(1.0);
        }
    }

    /**
     * Borra el contenido de la celda actualmente seleccionada.
     * No permite borrar celdas prefijadas. Actualiza el modelo
     * poniendo el valor 0 en esa posición, limpia los estilos
     * visuales de la celda y descuenta una celda del progreso
     * si la celda tenía un valor escrito.
     *
     * @param event El evento del botón Borrar (puede ser null si se llama desde teclado)
     */
    @FXML
    void handleDelete(ActionEvent event) {
        if (selectedLabel == null) {
            lblStatusMsg.setText("Selecciona una celda primero");
            return;
        }
        if (selectedLabel.getStyleClass().contains("prefilled")) {
            lblStatusMsg.setText("No puedes borrar una celda fija");
            selectedLabel.getStyleClass().remove("selected");
            selectedLabel = null;
            return;
        }

        int[] pos = (int[]) selectedLabel.getUserData();
        int row = pos[0];
        int col = pos[1];

        String prev = selectedLabel.getText();
        puzzle.setNumber(row, col, 0); // Borrar en el modelo
        selectedLabel.setText("");
        selectedLabel.getStyleClass().removeAll(
                "selected", "cell-error",
                "cell-num-1-label","cell-num-2-label","cell-num-3-label",
                "cell-num-4-label","cell-num-5-label","cell-num-6-label"
        );
        selectedLabel = null;
        lblStatusMsg.setText("");

        // Descontar del progreso solo si la celda tenía un valor
        if (prev != null && !prev.isEmpty()) {
            filledCells = Math.max(0, filledCells - 1);
            updateProgress();
        }
    }

    /**
     * Obtiene una pista del SudokuSolver y la aplica automáticamente
     * en el tablero. El solver elige al azar una celda que esté vacía
     * o tenga un valor incorrecto y coloca el valor correcto de la solución.
     * Actualiza el modelo, la vista y el progreso. Si el tablero ya
     * está completo y correcto, informa al usuario.
     *
     * @param event El evento del botón Ayuda
     */
    @FXML
    void handleHelp(ActionEvent event) {
        List<Integer> hint = SudokuSolver.getHint(puzzle);

        if (hint.isEmpty()) {
            lblStatusMsg.setText("¡El tablero ya está correcto!");
            return;
        }

        int hintRow = hint.get(0);
        int hintCol = hint.get(1);
        int hintVal = hint.get(2);

        puzzle.setNumber(hintRow, hintCol, hintVal); // Aplicar en el modelo

        // Buscar el Label correspondiente en el GridPane y actualizarlo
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
        lblStatusMsg.setText("Pista aplicada en fila " + hintRow + ", columna " + hintCol);

        if (puzzle.isComplete()) {
            lblStatusMsg.setText("¡Felicidades, completaste el Sudoku! 🎉");
            win++;
            lblCounter.setText(String.valueOf(win));
        }
    }

    /**
     * Genera una nueva partida llamando al modelo para que cree
     * un puzzle diferente. Limpia el estado visual de la celda
     * seleccionada si había alguna, borra el mensaje de estado
     * y llama a renderBoard() para pintar el nuevo tablero.
     *
     * @param event El evento del botón Nuevo Juego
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
        lblStatusMsg.setText("");
        renderBoard();
    }

    /**
     * Borra todos los números escritos por el usuario, dejando intactas
     * las celdas prefijadas. Recorre el GridPane y para cada celda que
     * no sea "cell-prefilled" limpia el texto, los estilos y pone el
     * valor 0 en el modelo. Reinicia el contador de progreso a cero.
     *
     * @param event El evento del botón Limpiar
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
        lblStatusMsg.setText("");
        lblStatusMsg.getStyleClass().remove("cell-error-label");
        lblStatusMsg.getStyleClass().remove("cell-error");
        updateProgress();
    }

    /**
     * Método llamado automáticamente por JavaFX al cargar el FXML,
     * antes de que initModel() sea invocado. Recorre todos los Labels
     * del GridPane para asignarles el estilo base "cell", guardar su
     * posición real (fila, columna) en userData para usarla después
     * sin depender de GridPane.getRowIndex() que puede devolver null,
     * y asignar el listener de clic. También configura los eventos de
     * teclado: Delete/Backspace borran la celda, los dígitos 1-6 escriben
     * el número, y cualquier otro dígito muestra un mensaje de error.
     * Por último carga la imagen del lápiz en el ImageView.
     */
    @FXML
    public void initialize() {
        for (javafx.scene.Node node : gridSudoku.getChildren()) {
            if (node instanceof Label label) {
                label.getStyleClass().add("cell");
                // Guardar posición real como propiedad del nodo para evitar
                // problemas con GridPane.getRowIndex() que puede retornar null
                label.setUserData(new int[]{
                        orZero(GridPane.getRowIndex(node)),
                        orZero(GridPane.getColumnIndex(node))
                });
                label.setOnMouseClicked(this::SelectLabel);
            }
        }

        // Configurar eventos de teclado sobre el GridPane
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
                    // Si el usuario digita un número fuera del rango 1-6, mostrar error
                    String key = event.getText();
                    if (key != null && !key.isEmpty() && Character.isDigit(key.charAt(0))) {
                        if (selectedLabel != null) {
                            lblStatusMsg.getStyleClass().remove("cell-error-label");
                            lblStatusMsg.getStyleClass().add("cell-error");
                            lblStatusMsg.setText("Número no válido, ingresa del 1 al 6");
                        } else {
                            lblStatusMsg.getStyleClass().remove("cell-error");
                            lblStatusMsg.getStyleClass().add("cell-error-label");
                            lblStatusMsg.setText("Selecciona una celda primero");
                        }
                    }
                }
            }
        });
        gridSudoku.setFocusTraversable(true);

        // Cargar la imagen del lápiz en el ImageView del encabezado
        java.io.InputStream imgStream = getClass().getResourceAsStream(
                "/com/example/sudokuGame/lapiz.png"
        );
        if (imgStream != null) {
            javafx.scene.image.Image image = new javafx.scene.image.Image(imgStream);
            imageIcon.setImage(image);
        }
    }

    /**
     * Convierte un Integer que puede ser null a un int seguro.
     * Se usa al leer GridPane.getRowIndex() y getColumnIndex() porque
     * JavaFX devuelve null cuando el índice es 0 (valor por defecto).
     *
     * @param val El Integer a convertir, puede ser null
     * @return El valor int, o 0 si val es null
     */
    private int orZero(Integer val) {
        return val == null ? 0 : val;
    }

    /**
     * Recorre la estructura de árbol del puzzle para encontrar el nodo
     * que corresponde a una posición específica (fila, columna).
     * Accede primero a la columna correcta desde los hijos del nodo raíz,
     * y luego baja por la cadena de nodos hijo hasta encontrar la fila.
     *
     * @param col La columna del nodo buscado (0-5)
     * @param row La fila del nodo buscado (0-5)
     * @return El nodo en esa posición, o null si no existe
     */
    private Node getTreeNode(int col, int row) {
        Node n = puzzle.getBoard().getRoot().getSons().get(col);
        while (n != null && n.getRow() != row) n = n.getSon();
        return n;
    }

    /**
     * Actualiza la barra de progreso y el label que muestra "X / 24"
     * según cuántas celdas ha rellenado el usuario sobre el total de
     * celdas vacías que tenía el puzzle al inicio.
     * Si no hay celdas jugables (totalCells = 0), muestra 0 / 0.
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