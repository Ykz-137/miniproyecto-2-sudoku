package com.example.sudokuGame.model.Node;

public class AdaptarClass implements IdataTree, Inode {

    public AdaptarClass() {
        // vacío — no instancia nada para evitar ciclo infinito
    }

    // ── Métodos de IdataTree ─────────────────────────────────
    @Override
    public void createTree(int row, int col) {
        if (this instanceof DataTree dt) {
            dt.createTree(row, col);
        }
    }

    @Override
    public DataTree copyTree() {
        if (this instanceof DataTree dt) {
            return dt.copyTree();
        }
        return null;
    }

    // ── Métodos de Inode ─────────────────────────────────────
    @Override
    public void Node(int value, int row, int col) {
        // El constructor real de Node ya hace esto
        // Este método existe solo para cumplir la interfaz
    }

    @Override
    public int getValue() {
        if (this instanceof Node n) return n.getValue();
        return 0;
    }

    @Override
    public int getRow() {
        if (this instanceof Node n) return n.getRow();
        return 0;
    }

    @Override
    public int getCol() {
        if (this instanceof Node n) return n.getCol();
        return 0;
    }
}