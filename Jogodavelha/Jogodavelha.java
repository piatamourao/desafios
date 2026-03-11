package Jogodavelha;

import java.util.Scanner;

public class Jogodavelha {
	
	
	    private char[][] tabuleiro;
	    private char jogadorAtual;
	    private boolean jogoAtivo;
	    private int jogadas;
	    private String jogador1;
	    private String jogador2;
	    private int pontuacaoJogador1;
	    private int pontuacaoJogador2;
	    
	    public Jogodavelha() {
	        tabuleiro = new char[3][3];
	        jogadorAtual = 'X';
	        jogoAtivo = true;
	        jogadas = 0;
	        pontuacaoJogador1 = 0;
	        pontuacaoJogador2 = 0;
	        inicializarTabuleiro();
	    }
	    
	    private void inicializarTabuleiro() {
	        for (int i = 0; i < 3; i++) {
	            for (int j = 0; j < 3; j++) {
	                tabuleiro[i][j] = ' ';
	            }
	        }
	    }
	    
	    public void exibirTabuleiro() {
	        System.out.println("\n    0   1   2");
	        System.out.println("  ┌───┬───┬───┐");
	        for (int i = 0; i < 3; i++) {
	            System.out.print(i + " ");
	            for (int j = 0; j < 3; j++) {
	                System.out.print("│ " + tabuleiro[i][j] + " ");
	            }
	            System.out.println("│");
	            if (i < 2) {
	                System.out.println("  ├───┼───┼───┤");
	            }
	        }
	        System.out.println("  └───┴───┴───┘\n");
	    }
	    
	    public boolean fazerJogada(int linha, int coluna) {
	        if (linha >= 0 && linha < 3 && coluna >= 0 && coluna < 3 
	            && tabuleiro[linha][coluna] == ' ' && jogoAtivo) {
	            
	            tabuleiro[linha][coluna] = jogadorAtual;
	            jogadas++;
	            return true;
	        }
	        return false;
	    }
	    
	    public boolean verificarVitoria() {
	        // Verificar linhas
	        for (int i = 0; i < 3; i++) {
	            if (tabuleiro[i][0] != ' ' && 
	                tabuleiro[i][0] == tabuleiro[i][1] && 
	                tabuleiro[i][1] == tabuleiro[i][2]) {
	                return true;
	            }
	        }
	        
	        // Verificar colunas
	        for (int j = 0; j < 3; j++) {
	            if (tabuleiro[0][j] != ' ' && 
	                tabuleiro[0][j] == tabuleiro[1][j] && 
	                tabuleiro[1][j] == tabuleiro[2][j]) {
	                return true;
	            }
	        }
	        
	        // Verificar diagonais
	        if (tabuleiro[0][0] != ' ' && 
	            tabuleiro[0][0] == tabuleiro[1][1] && 
	            tabuleiro[1][1] == tabuleiro[2][2]) {
	            return true;
	        }
	        
	        if (tabuleiro[0][2] != ' ' && 
	            tabuleiro[0][2] == tabuleiro[1][1] && 
	            tabuleiro[1][1] == tabuleiro[2][0]) {
	            return true;
	        }
	        
	        return false;
	    }
	    
	    public boolean verificarEmpate() {
	        return jogadas == 9 && !verificarVitoria();
	    }
	    
	    public void trocarJogador() {
	        jogadorAtual = (jogadorAtual == 'X') ? 'O' : 'X';
	    }
	    
	    public void reiniciarJogo() {
	        inicializarTabuleiro();
	        jogadorAtual = 'X';
	        jogoAtivo = true;
	        jogadas = 0;
	    }
	    
	    public void exibirPontuacao() {
	        System.out.println("\n=== PLACAR ===");
	        System.out.println(jogador1 + " (X): " + pontuacaoJogador1);
	        System.out.println(jogador2 + " (O): " + pontuacaoJogador2);
	        System.out.println("==============\n");
	    }
	    
	    public void jogar() {
	        Scanner scanner = new Scanner(System.in);
	        
	        System.out.println("=== JOGO DA VELHA ===");
	        System.out.print("Nome do Jogador 1 (X): ");
	        jogador1 = scanner.nextLine();
	        System.out.print("Nome do Jogador 2 (O): ");
	        jogador2 = scanner.nextLine();
	        
	        boolean jogarNovamente = true;
	        
	        while (jogarNovamente) {
	            reiniciarJogo();
	            System.out.println("\nNovo jogo: " + jogador1 + " vs " + jogador2);
	            exibirPontuacao();
	            
	            while (jogoAtivo) {
	                exibirTabuleiro();
	                String jogadorNome = (jogadorAtual == 'X') ? jogador1 : jogador2;
	                System.out.println("Vez de " + jogadorNome + " (" + jogadorAtual + ")");
	                
	                try {
	                    System.out.print("Digite a linha (0-2): ");
	                    int linha = scanner.nextInt();
	                    
	                    System.out.print("Digite a coluna (0-2): ");
	                    int coluna = scanner.nextInt();
	                    
	                    if (fazerJogada(linha, coluna)) {
	                        if (verificarVitoria()) {
	                            exibirTabuleiro();
	                            System.out.println("🏆 PARABÉNS " + jogadorNome + "! Você venceu! 🏆");
	                            
	                            if (jogadorAtual == 'X') {
	                                pontuacaoJogador1++;
	                            } else {
	                                pontuacaoJogador2++;
	                            }
	                            
	                            jogoAtivo = false;
	                        } else if (verificarEmpate()) {
	                            exibirTabuleiro();
	                            System.out.println("🤝 Empate! O jogo terminou sem vencedor. 🤝");
	                            jogoAtivo = false;
	                        } else {
	                            trocarJogador();
	                        }
	                    } else {
	                        System.out.println("❌ Jogada inválida! Tente novamente. ❌");
	                    }
	                } catch (Exception e) {
	                    System.out.println("❌ Entrada inválida! Digite apenas números. ❌");
	                    scanner.nextLine(); // Limpar o buffer
	                }
	            }
	            
	            exibirPontuacao();
	            System.out.print("Deseja jogar novamente? (S/N): ");
	            scanner.nextLine(); // Limpar o buffer
	            String resposta = scanner.nextLine().toUpperCase();
	            jogarNovamente = resposta.equals("S") || resposta.equals("SIM");
	        }
	        
	        System.out.println("\n=== FIM DE JOGO ===");
	        System.out.println("Obrigado por jogar!");
	        exibirPontuacao();
	        scanner.close();
	    }
	    
	    public static void main(String[] args) {
	        Jogodavelha jogo = new Jogodavelha();
	        jogo.jogar();
	    }
	}