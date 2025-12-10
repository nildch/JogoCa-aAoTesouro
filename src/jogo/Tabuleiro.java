package jogo;


import jogo.elementos.*;
import java.util.Random;

public class Tabuleiro {
    private final int TAM = 6;
    private final ElementoTabuleiro[][] matriz;
    private final boolean[][] visitados; 
    private int tesourosRestantes = 3;
    
    private static final String SIMBOLO_NAO_VISITADO = "🟦";

    public Tabuleiro() {
        this.matriz = new ElementoTabuleiro[TAM][TAM];
        this.visitados = new boolean[TAM][TAM];
        inicializarTabuleiro();
    }

    private void inicializarTabuleiro() {
        // 1. Preenche o tabuleiro com Vazio
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                matriz[i][j] = new Vazio();
                visitados[i][j] = false;
            }
        }
        // 2. Posiciona Tesouros e Armadilhas
        posicionarElemento(new Tesouro(), 3);
        posicionarElemento(new Armadilha(), 3);
    }

    private void posicionarElemento(ElementoTabuleiro elemento, int quantidade) {
        Random rand = new Random();
        int colocados = 0;
        
        while (colocados < quantidade) {
            int x = rand.nextInt(TAM);
            int y = rand.nextInt(TAM);
            
            // Só substitui se for Vazio
            if (matriz[x][y] instanceof Vazio) { 
                matriz[x][y] = elemento;
                colocados++;
            }
        }
    }
    
    public String interagirComPosicao(int x, int y) {
        // Retorna uma mensagem de aviso se já visitado
        if (visitados[x][y]) {
            return "⚠️ Você já esteve aqui. Nenhuma pontuação adicionada.";
        }
        
        visitados[x][y] = true;
        
        ElementoTabuleiro elemento = matriz[x][y];
        int resultado = elemento.interagir();
        
        // Verifica se um tesouro foi encontrado
        if (elemento.ehTesouro()) {
            tesourosRestantes--;
        }
        
        return "Você encontrou: " + elemento.simbolo() + 
               " (Pontos: " + resultado + ") | Tesouros restantes: " + tesourosRestantes;
    }
    
    public int getPontuacaoElemento(int x, int y) {
        // Retorna a pontuação, mas só se a célula tiver sido visitada
        if (!visitados[x][y]) return 0; 
        return matriz[x][y].interagir();
    }

    public void exibir() {
        System.out.println("\n🗺️ Tabuleiro (V - Visitado, 🟦 - Não Visitado):");
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                // Fog of War
                if (visitados[i][j]) {
                    System.out.print(matriz[i][j].simbolo() + " ");
                } else {
                    System.out.print(SIMBOLO_NAO_VISITADO + " ");
                }
            }
            System.out.println();
        }
    }

    public int getTesourosRestantes() {
        return tesourosRestantes;
    }
    
    public boolean getVisitado(int x, int y) {
        return visitados[x][y];
    }
    
    public int getTamanho() {
        return TAM;
    }
}