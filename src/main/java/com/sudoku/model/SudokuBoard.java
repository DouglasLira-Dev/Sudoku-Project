package com.sudoku.model;

public class SudokuBoard {
    // Constantes
    public static final int SIZE = 9;
    public static final int SUBGRID_SIZE = 3;
    
    // Matrizes do tabuleiro
    private int[][] board;
    private boolean[][] fixedCells;
    
    // Construtor
    public SudokuBoard() {
        board = new int[SIZE][SIZE];
        fixedCells = new boolean[SIZE][SIZE];
        initializeEmptyBoard();
    }
    
    // Inicializa o tabuleiro vazio
    private void initializeEmptyBoard() {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                board[i][j] = 0;
                fixedCells[i][j] = false;
            }
        }
    }
    
    // Getters e Setters com validação
    public int getValue(int row, int col) {
        if (isValidPosition(row, col)) {
            return board[row][col];
        }
        return -1;
    }
    
    public boolean setValue(int row, int col, int value) {
        if (!isValidPosition(row, col) || fixedCells[row][col]) {
            return false;
        }
        
        if (value >= 0 && value <= 9 && isValidMove(row, col, value)) {
            board[row][col] = value;
            return true;
        }
        return false;
    }
    
    // Validações
    public boolean isValidMove(int row, int col, int value) {
        if (value == 0) return true;
        
        // Verifica linha
        for (int j = 0; j < SIZE; j++) {
            if (board[row][j] == value) return false;
        }
        
        // Verifica coluna
        for (int i = 0; i < SIZE; i++) {
            if (board[i][col] == value) return false;
        }
        
        // Verifica subgrade 3x3
        int startRow = (row / SUBGRID_SIZE) * SUBGRID_SIZE;
        int startCol = (col / SUBGRID_SIZE) * SUBGRID_SIZE;
        
        for (int i = startRow; i < startRow + SUBGRID_SIZE; i++) {
            for (int j = startCol; j < startCol + SUBGRID_SIZE; j++) {
                if (board[i][j] == value) return false;
            }
        }
        
        return true;
    }
    
    private boolean isValidPosition(int row, int col) {
        return row >= 0 && row < SIZE && col >= 0 && col < SIZE;
    }
    
    public boolean isComplete() {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (board[i][j] == 0) return false;
            }
        }
        return true;
    }
    
    public boolean isFixedCell(int row, int col) {
        return fixedCells[row][col];
    }
    
    public void setFixedCell(int row, int col) {
        if (isValidPosition(row, col)) {
            fixedCells[row][col] = true;
        }
    }
    
    // Cria um tabuleiro com números fixos
    public void setBoard(int[][] newBoard) {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                board[i][j] = newBoard[i][j];
                if (newBoard[i][j] != 0) {
                    fixedCells[i][j] = true;
                }
            }
        }
    }
    
    public int[][] getBoard() {
        return board.clone();
    }
}