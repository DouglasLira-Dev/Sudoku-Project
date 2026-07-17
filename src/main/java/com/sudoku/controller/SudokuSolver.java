package com.sudoku.controller;

import com.sudoku.model.SudokuBoard;

public class SudokuSolver {
    
    // Algoritmo de backtracking para resolver o Sudoku
    public boolean solve(SudokuBoard board) {
        int[] emptyCell = findEmptyCell(board);
        
        // Se não há células vazias, o tabuleiro está completo
        if (emptyCell == null) {
            return true;
        }
        
        int row = emptyCell[0];
        int col = emptyCell[1];
        
        // Tenta números de 1 a 9
        for (int num = 1; num <= 9; num++) {
            if (board.isValidMove(row, col, num)) {
                // Tenta colocar o número
                board.setValue(row, col, num);
                
                // Recursão: tenta resolver o resto
                if (solve(board)) {
                    return true;
                }
                
                // Backtracking: remove o número
                board.setValue(row, col, 0);
            }
        }
        
        return false;
    }
    
    private int[] findEmptyCell(SudokuBoard board) {
        int[][] boardArray = board.getBoard();
        
        for (int i = 0; i < SudokuBoard.SIZE; i++) {
            for (int j = 0; j < SudokuBoard.SIZE; j++) {
                if (boardArray[i][j] == 0) {
                    return new int[]{i, j};
                }
            }
        }
        return null;
    }
    
    // Verifica se uma solução é válida
    public boolean isSolutionValid(SudokuBoard board) {
        int[][] boardArray = board.getBoard();
        
        // Verifica se todas as células estão preenchidas
        for (int i = 0; i < SudokuBoard.SIZE; i++) {
            for (int j = 0; j < SudokuBoard.SIZE; j++) {
                if (boardArray[i][j] == 0) {
                    return false;
                }
            }
        }
        
        // Verifica regras do Sudoku
        return isValidSudoku(boardArray);
    }
    
    private boolean isValidSudoku(int[][] board) {
        // Verifica linhas e colunas
        for (int i = 0; i < SudokuBoard.SIZE; i++) {
            boolean[] rowCheck = new boolean[SudokuBoard.SIZE + 1];
            boolean[] colCheck = new boolean[SudokuBoard.SIZE + 1];
            
            for (int j = 0; j < SudokuBoard.SIZE; j++) {
                // Verifica linha
                if (board[i][j] != 0) {
                    if (rowCheck[board[i][j]]) return false;
                    rowCheck[board[i][j]] = true;
                }
                
                // Verifica coluna
                if (board[j][i] != 0) {
                    if (colCheck[board[j][i]]) return false;
                    colCheck[board[j][i]] = true;
                }
            }
        }
        
        // Verifica subgrades
        for (int i = 0; i < SudokuBoard.SIZE; i += SudokuBoard.SUBGRID_SIZE) {
            for (int j = 0; j < SudokuBoard.SIZE; j += SudokuBoard.SUBGRID_SIZE) {
                boolean[] subgridCheck = new boolean[SudokuBoard.SIZE + 1];
                
                for (int k = i; k < i + SudokuBoard.SUBGRID_SIZE; k++) {
                    for (int l = j; l < j + SudokuBoard.SUBGRID_SIZE; l++) {
                        if (board[k][l] != 0) {
                            if (subgridCheck[board[k][l]]) return false;
                            subgridCheck[board[k][l]] = true;
                        }
                    }
                }
            }
        }
        
        return true;
    }
}