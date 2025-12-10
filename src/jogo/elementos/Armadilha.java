package jogo.elementos;

public class Armadilha extends ElementoTabuleiro {
    public Armadilha() {
        super(false);
    }

    public int interagir() { 
        return -2; 
    }

    public String simbolo() { 
        return "💣"; 
    }
}