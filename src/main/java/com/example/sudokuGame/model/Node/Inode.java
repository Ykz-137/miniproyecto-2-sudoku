package com.example.sudokuGame.model.Node;

public interface Inode {
    void Node(int value,  int row, int col);
    int getValue() ;
    int getRow() ;
    int getCol();
}
