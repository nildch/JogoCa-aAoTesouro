package jogo;

public class Jogador {
    private int x = 0; 
    private int y = 0; 
    private int pontos = 0;

    public int getX() { return x; }
    public int getY() { return y; }
    public int getPontos() { return pontos; }
    
    public void adicionarPontos(int pontuacao) {
        this.pontos += pontuacao;
    }

    public boolean mover(char direcao, int tamanhoMax) {
        int novoX = x;
        int novoY = y;
        boolean moveu = false;

        switch (direcao) {
            // W (cima): diminui x
            case 'W': if (x > 0) { novoX--; moveu = true; } break;
            // S (baixo): aumenta x
            case 'S': if (x < tamanhoMax - 1) { novoX++; moveu = true; } break;
            // A (esquerda): diminui y
            case 'A': if (y > 0) { novoY--; moveu = true; } break;
            // D (direita): aumenta y
            case 'D': if (y < tamanhoMax - 1) { novoY++; moveu = true; } break;
            default: break; 
        }
        
        if (moveu) {
            this.x = novoX;
            this.y = novoY;
        }

        return moveu;
    }
}