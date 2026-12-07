final class HudsonAmorim extends Jogador {
    private boolean usouEspiada;

    HudsonAmorim() {
        super("Hudson Amorim");
    }

    @Override
    void contarHistoria() {
        System.out.println(this + ", 28 anos. Analisa possibilidades e toma decisões calculadas.");
        System.out.println("   " + modificaRegra());
    }

    @Override
    String modificaRegra() {
        return "Uma vez por partida, pode ver a primeira carta da mão do Jogador antes de prever.";
    }

    @Override
    void espiarCarta(Entrada entrada, Carta carta) {
        if (!usouEspiada && entrada.confirmar(this + ", deseja espiar uma carta?")) {
            System.out.println("Carta espiada: " + carta);
            usouEspiada = true;
            entrada.pausar("Pressione Enter para continuar.");
        }
    }
}
