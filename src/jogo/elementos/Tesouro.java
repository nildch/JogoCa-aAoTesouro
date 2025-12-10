package jogo.elementos;

public class Tesouro extends ElementoTabuleiro {
    public Tesouro() {
        super(true);
    }

    public int interagir() { 
        return 3; 
    }

    public String simbolo() { 
        return "💰"; 
    }
}
