package com.sudoku.utils;

import com.sudoku.model.SudokuBoard;
import java.io.*;
import java.nio.file.*;

public class SaveManager {
    private static final String SAVE_FILE = "sudoku_save.txt";
    
    public static void saveGame(SudokuBoard board) throws IOException {
        int[][] boardArray = board.getBoard();
        StringBuilder content = new StringBuilder();
        
        for (int i = 0; i < SudokuBoard.SIZE; i++) {
            for (int j = 0; j < SudokuBoard.SIZE; j++) {
                content.append(boardArray[i][j]);
                if (j < SudokuBoard.SIZE - 1) content.append(",");
            }
            content.append("\n");
        }
        
        Files.write(Paths.get(SAVE_FILE), content.toString().getBytes());
    }
    
    public static int[][] loadGame() throws IOException {
        String content = new String(Files.readAllBytes(Paths.get(SAVE_FILE)));
        String[] lines = content.split("\n");
        int[][] board = new int[SudokuBoard.SIZE][SudokuBoard.SIZE];
        
        for (int i = 0; i < SudokuBoard.SIZE; i++) {
            String[] values = lines[i].split(",");
            for (int j = 0; j < SudokuBoard.SIZE; j++) {
                board[i][j] = Integer.parseInt(values[j].trim());
            }
        }
        
        return board;
    }
}