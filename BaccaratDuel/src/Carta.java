final class Carta {
    private final String nome;
    private final String naipe;
    private final int valor;

    Carta(String nome, String naipe, int valor) {
        this.nome = nome;
        this.naipe = naipe;
        this.valor = valor;
    }

    int getValor() {
        return valor;
    }

    @Override
    public String toString() {
        return nome + " de " + naipe + " (" + valor + ")";
    }
}
