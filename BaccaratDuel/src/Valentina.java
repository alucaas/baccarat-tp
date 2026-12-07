final class Valentina extends Jogador {
    private boolean usouProtecao;

    Valentina() {
        super("Valentina");
    }

    @Override
    void contarHistoria() {
        System.out.println(this + ", 25 anos. Confiante, acredita na própria sorte.");
        System.out.println("   " + modificaRegra());
    }

    @Override
    String modificaRegra() {
        return "Sua primeira previsão errada na partida não perde pontos.";
    }

    @Override
    int calcularPerda(int valorApostado) {
        if (!usouProtecao) {
            usouProtecao = true;
            System.out.println(this + " usou sua proteção. Nenhum ponto perdido.");
            return 0;
        }
        return super.calcularPerda(valorApostado);
    }
}
