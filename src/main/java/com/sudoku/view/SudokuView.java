package com.sudoku.view;

import com.sudoku.model.SudokuBoard;
import java.util.Scanner;

public class SudokuView {
    private Scanner scanner;
    
    public SudokuView() {
        scanner = new Scanner(System.in);
    }
    
    // Exibe o tabuleiro formatado
    public void displayBoard(SudokuBoard board) {
        int[][] boardArray = board.getBoard();
        
        System.out.println("\n╔═══════════╦═══════════╦═══════════╗");
        
        for (int i = 0; i < SudokuBoard.SIZE; i++) {
            if (i > 0 && i % 3 == 0) {
                System.out.println("╠═══════════╬═══════════╬═══════════╣");
            }
            
            System.out.print("║ ");
            for (int j = 0; j < SudokuBoard.SIZE; j++) {
                int value = boardArray[i][j];
                
                // Formatação para melhor visualização
                if (value == 0) {
                    System.out.print("· ");
                } else if (board.isFixedCell(i, j)) {
                    // Números fixos em negrito (no terminal)
                    System.out.print("\033[1m" + value + "\033[0m ");
                } else {
                    System.out.print(value + " ");
                }
                
                if ((j + 1) % 3 == 0 && j < SudokuBoard.SIZE - 1) {
                    System.out.print("║ ");
                }
            }
            System.out.println("║");
        }
        
        System.out.println("╚═══════════╩═══════════╩═══════════╝");
        System.out.println("(Números em negrito são fixos)");
    }
    
    // Exibe o menu principal
    public void displayMenu() {
        System.out.println("\n🎮 SUDOKU GAME");
        System.out.println("═".repeat(40));
        System.out.println("1. Novo Jogo");
        System.out.println("2. Continuar Jogo");
        System.out.println("3. Ver Solução");
        System.out.println("4. Dica");
        System.out.println("5. Sair");
        System.out.print("\nEscolha uma opção: ");
    }
    
    // Exibe mensagem de boas-vindas
    public void displayWelcome() {
        System.out.println("\n🎯 Bem-vindo ao Sudoku!");
        System.out.println("═".repeat(40));
        System.out.println("Regras:");
        System.out.println("• Preencha todas as células com números de 1 a 9");
        System.out.println("• Cada número deve aparecer uma vez por linha");
        System.out.println("• Cada número deve aparecer uma vez por coluna");
        System.out.println("• Cada número deve aparecer uma vez por subgrade 3x3");
        System.out.println("═".repeat(40) + "\n");
    }
    
    // Captura entrada do jogador para inserir número
    public int[] getPlayerMove() {
        System.out.print("\nDigite a linha (1-9): ");
        int row = scanner.nextInt() - 1;
        
        System.out.print("Digite a coluna (1-9): ");
        int col = scanner.nextInt() - 1;
        
        System.out.print("Digite o número (1-9, 0 para limpar): ");
        int value = scanner.nextInt();
        
        return new int[]{row, col, value};
    }
    
    // Exibe mensagens
    public void displayMessage(String message) {
        System.out.println("✅ " + message);
    }
    
    public void displayError(String error) {
        System.out.println("❌ " + error);
    }
    
    public void displayInfo(String info) {
        System.out.println("ℹ️  " + info);
    }
    
    public void displaySuccess(String success) {
        System.out.println("🎉 " + success);
    }
    
    // Espera o usuário pressionar Enter para continuar
    public void waitForEnter() {
        System.out.print("\nPressione Enter para continuar...");
        scanner.nextLine();
        scanner.nextLine(); // Consume the newline
    }
    
    // Scanner para entrada contínua
    public Scanner getScanner() {
        return scanner;
    }
}