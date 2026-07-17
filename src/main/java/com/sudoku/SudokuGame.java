package com.sudoku;

import com.sudoku.model.SudokuBoard;
import com.sudoku.controller.SudokuSolver;
import com.sudoku.view.SudokuView;
import java.util.Random;

public class SudokuGame {
    private SudokuBoard board;
    private SudokuSolver solver;
    private SudokuView view;
    private Random random;
    private boolean gameRunning;
    
    public SudokuGame() {
        board = new SudokuBoard();
        solver = new SudokuSolver();
        view = new SudokuView();
        random = new Random();
        gameRunning = false;
    }
    
    public static void main(String[] args) {
        SudokuGame game = new SudokuGame();
        game.start();
    }
    
    public void start() {
        view.displayWelcome();
        
        while (true) {
            view.displayMenu();
            int option = view.getScanner().nextInt();
            
            switch (option) {
                case 1:
                    startNewGame();
                    break;
                case 2:
                    continueGame();
                    break;
                case 3:
                    showSolution();
                    break;
                case 4:
                    giveHint();
                    break;
                case 5:
                    System.out.println("👋 Até logo!");
                    return;
                default:
                    view.displayError("Opção inválida!");
                    view.waitForEnter();
            }
        }
    }
    
    private void startNewGame() {
        view.displayInfo("Gerando novo tabuleiro...");
        
        // Gera um tabuleiro resolvido
        generateSolvedBoard();
        
        // Remove números baseado na dificuldade
        removeNumbers(35); // Nível médio
        
        board = new SudokuBoard();
        board.setBoard(getSolvedBoard());
        
        gameRunning = true;
        view.displaySuccess("Novo jogo criado!");
        playGame();
    }
    
    private void generateSolvedBoard() {
        // Gera um tabuleiro resolvido usando backtracking
        SudokuBoard tempBoard = new SudokuBoard();
        solver.solve(tempBoard);
        
        // Salva a solução
        board = new SudokuBoard();
        board.setBoard(tempBoard.getBoard());
        
        // Marca todas as células como fixas (solução)
        for (int i = 0; i < SudokuBoard.SIZE; i++) {
            for (int j = 0; j < SudokuBoard.SIZE; j++) {
                board.setFixedCell(i, j);
            }
        }
    }
    
    private int[][] getSolvedBoard() {
        return board.getBoard();
    }
    
    private void removeNumbers(int count) {
        int[][] boardArray = board.getBoard();
        
        int removed = 0;
        while (removed < count) {
            int row = random.nextInt(SudokuBoard.SIZE);
            int col = random.nextInt(SudokuBoard.SIZE);
            
            if (boardArray[row][col] != 0) {
                boardArray[row][col] = 0;
                removed++;
            }
        }
    }
    
    private void continueGame() {
        if (!gameRunning) {
            view.displayError("Nenhum jogo em andamento. Inicie um novo jogo primeiro!");
            view.waitForEnter();
            return;
        }
        playGame();
    }
    
    private void playGame() {
        while (gameRunning) {
            view.displayBoard(board);
            
            if (board.isComplete()) {
                view.displaySuccess("🏆 Parabéns! Você completou o Sudoku!");
                gameRunning = false;
                view.waitForEnter();
                return;
            }
            
            view.displayInfo("Digite a linha, coluna e valor (0 para limpar)");
            int[] move = view.getPlayerMove();
            
            int row = move[0];
            int col = move[1];
            int value = move[2];
            
            if (row < 0 || row >= SudokuBoard.SIZE || 
                col < 0 || col >= SudokuBoard.SIZE) {
                view.displayError("Posição inválida!");
                continue;
            }
            
            if (board.isFixedCell(row, col)) {
                view.displayError("Esta célula é fixa e não pode ser alterada!");
                continue;
            }
            
            if (value < 0 || value > 9) {
                view.displayError("Valor deve ser entre 0 e 9!");
                continue;
            }
            
            if (value == 0) {
                board.setValue(row, col, 0);
                view.displayMessage("Célula limpa!");
                continue;
            }
            
            // Verifica se o número é válido
            if (board.isValidMove(row, col, value)) {
                board.setValue(row, col, value);
                view.displaySuccess("Número colocado com sucesso!");
            } else {
                view.displayError("Número inválido para esta posição!");
            }
        }
    }
    
    private void showSolution() {
        if (!gameRunning) {
            view.displayError("Nenhum jogo em andamento!");
            view.waitForEnter();
            return;
        }
        
        // Cria uma cópia do tabuleiro e resolve
        SudokuBoard solutionBoard = new SudokuBoard();
        solutionBoard.setBoard(board.getBoard());
        
        SudokuSolver tempSolver = new SudokuSolver();
        if (tempSolver.solve(solutionBoard)) {
            view.displayInfo("Solução do Sudoku:");
            view.displayBoard(solutionBoard);
        } else {
            view.displayError("Não foi possível encontrar uma solução!");
        }
        view.waitForEnter();
    }
    
    private void giveHint() {
        if (!gameRunning) {
            view.displayError("Nenhum jogo em andamento!");
            view.waitForEnter();
            return;
        }
        
        // Encontra uma célula vazia e coloca o número correto
        int[][] boardArray = board.getBoard();
        int[][] solution = new int[SudokuBoard.SIZE][SudokuBoard.SIZE];
        
        // Copia o tabuleiro atual
        for (int i = 0; i < SudokuBoard.SIZE; i++) {
            for (int j = 0; j < SudokuBoard.SIZE; j++) {
                solution[i][j] = boardArray[i][j];
            }
        }
        
        SudokuBoard solutionBoard = new SudokuBoard();
        solutionBoard.setBoard(solution);
        
        SudokuSolver tempSolver = new SudokuSolver();
        if (tempSolver.solve(solutionBoard)) {
            int[][] solvedBoard = solutionBoard.getBoard();
            
            // Encontra uma célula vazia
            for (int i = 0; i < SudokuBoard.SIZE; i++) {
                for (int j = 0; j < SudokuBoard.SIZE; j++) {
                    if (boardArray[i][j] == 0) {
                        int hint = solvedBoard[i][j];
                        board.setValue(i, j, hint);
                        board.setFixedCell(i, j); // Torna fixa para não ser alterada
                        view.displayInfo("💡 Dica: Coloque " + hint + " na posição (" + (i+1) + ", " + (j+1) + ")");
                        view.waitForEnter();
                        return;
                    }
                }
            }
            view.displayInfo("Não há células vazias para dar dica!");
        } else {
            view.displayError("Não foi possível gerar uma dica!");
        }
        view.waitForEnter();
    }
}