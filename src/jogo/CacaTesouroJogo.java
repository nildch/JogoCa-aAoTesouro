package jogo;

import java.util.Scanner;

public class CacaTesouroJogo {
    private final Tabuleiro tabuleiro;
    private final Jogador jogador;
    private final Scanner scanner;
    private int movimentos = 0;
    private final int MAX_MOVIMENTOS = 10;

    public CacaTesouroJogo() {
        this.tabuleiro = new Tabuleiro();
        this.jogador = new Jogador();
        this.scanner = new Scanner(System.in);
    }

    public void iniciar() {
        System.out.println("🎯 Bem-vindo ao Caça ao Tesouro! (Tabuleiro 6x6)");
        System.out.println("Regras: 10 movimentos ou até encontrar 3 tesouros.");
        
        
        while (!jogoAcabou()) {
            
            
            movimentos++;
            
            
            tabuleiro.exibir();
            System.out.println("\n--- Movimento " + movimentos + "/" + MAX_MOVIMENTOS + " ---");
            
            
            int x = jogador.getX();
            int y = jogador.getY();
            boolean celulaVisitada = tabuleiro.getVisitado(x, y);

            System.out.println("Você está na posição: (" + x + ", " + y + ")");
            
            String interacaoMsg = tabuleiro.interagirComPosicao(x, y);
            
            
            if (!celulaVisitada) {
                int pontosGanhos = tabuleiro.getPontuacaoElemento(x, y);
                jogador.adicionarPontos(pontosGanhos);
                System.out.println(interacaoMsg);
            } else {
                System.out.println(interacaoMsg); 
            }

            System.out.println("Pontos totais: " + jogador.getPontos());
            
            
            if (jogoAcabou()) break;

            
            System.out.print("Mover (W/A/S/D): ");
            String move = scanner.next().toUpperCase();
            char direcao = move.length() > 0 ? move.charAt(0) : ' ';
            
            
            boolean moveu = jogador.mover(direcao, tabuleiro.getTamanho());
            
            if (!moveu) {
                System.out.println("Movimento inválido ou limite do tabuleiro atingido. O turno não foi contado.");
                
                movimentos--; 
            }
        }
        
        finalizar();
    }
    
    private boolean jogoAcabou() {
        return movimentos >= MAX_MOVIMENTOS || tabuleiro.getTesourosRestantes() == 0;
    }
    
    private void finalizar() {
        System.out.println("\n--- 🎮 FIM DE JOGO! ---");
        tabuleiro.exibir(); 
        
        if (tabuleiro.getTesourosRestantes() == 0) {
            System.out.println("🎉 PARABÉNS! Você encontrou **TODOS** os tesouros!");
        } else {
            System.out.println("❌ Você atingiu o limite de " + MAX_MOVIMENTOS + " movimentos.");
        }
        System.out.println("Pontuação final: **" + jogador.getPontos() + " pontos**.");
        scanner.close();
    }

    public static void main(String[] args) {
        new CacaTesouroJogo().iniciar();
    }
}