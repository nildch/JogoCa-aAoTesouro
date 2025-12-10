package jogo.elementos;

public abstract class ElementoTabuleiro {
    private final boolean ehTesouro;

    protected ElementoTabuleiro(boolean ehTesouro) {
        this.ehTesouro = ehTesouro;
    }

    public abstract int interagir();
    public abstract String simbolo();

    public boolean ehTesouro() {
        return ehTesouro;
    }
}
