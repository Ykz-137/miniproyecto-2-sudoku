package com.example.sudokuGame.utils.SudokuSolver;

import com.example.sudokuGame.model.Node.Node;
import com.example.sudokuGame.model.SudokuPuzzle.SudokuPuzzle;
import javafx.application.Application;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class SudokuSolver implements ISudokuSolver{

    public static List<Integer> getHint(SudokuPuzzle puzzle) {

        List<List<Integer>> wrongCells = new ArrayList<>(); //Listas de celdas incorrectas

        for(int col = 0; col < puzzle.getCols(); col++){
            Node boardNode = puzzle.getBoard().getRoot().getSons().get(col);
            Node solutionNode = puzzle.getSolution().getRoot().getSons().get(col);

            while(boardNode != null && solutionNode != null ){
                if(boardNode.getValue() != solutionNode.getValue()){
                    //No coincide con la solucion original
                    //Se agrega a la lista la posicion fila y columna
                    wrongCells.add(Arrays.asList(boardNode.getRow(), boardNode.getCol()));
                }
                //Baja la fila
                boardNode = boardNode.getSon();
                solutionNode = solutionNode.getSon();
            }
        }

        //Esta correcto
        if (wrongCells.isEmpty()) {
            return new ArrayList<>();
        }

        Random random = new Random();
        //Elige una celda al azar
        List<Integer> cell = wrongCells.get(random.nextInt(wrongCells.size()));
        int row = cell.get(0); //Fila
        int col = cell.get(1); //Columna

        //Toma la columna correcta del Sudoku solution
        Node solutionNode = puzzle.getSolution().getRoot().getSons().get(col);
        //Busca la fila
        while (solutionNode != null && solutionNode.getRow() != row) {
            solutionNode = solutionNode.getSon();
        }
        List<Integer> result = new ArrayList<>(); //Contendra la direccion de la celda
        result.add(row);
        result.add(col);
        if (solutionNode != null) {
            //Devuelve el valor de la celda si no es vacia
            result.add(solutionNode.getValue());
        }
        return result;
    }
}
