package com.example.sudokuGame.model.Node;

import java.util.ArrayList;
import java.util.List;


//Clase nodo que tiene valor, posicion, hijos (nodo raiz) y un unico hijo por nodo hoja
public class Node extends AdaptarClass{
    int value;
    int row;
    int col;

    List<Node> sons;

    Node son;

    public Node(int value,  int row, int col) {
        this.value = value;
        this.row = row;
        this.col = col;
        sons = new ArrayList<>();
        son = null;
    }
    public Node getSon() { return son; }
    public List<Node> getSons() { return sons;}
    public int getValue() { return value; }
    public int getRow() { return row; }
    public int getCol() { return col; }
    public void setValue(int value) { this.value = value; }
}
