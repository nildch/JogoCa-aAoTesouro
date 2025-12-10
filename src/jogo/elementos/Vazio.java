package jogo.elementos;

public class Vazio extends ElementoTabuleiro {
    public Vazio() {
        super(false); 
    }
    public int interagir() { return 0; }
    public String simbolo() { return "⬜"; }
}