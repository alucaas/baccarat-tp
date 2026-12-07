final class Baralho {
    private final Carta[] cartas;
    private int restantes;

    Baralho() {
        String[] nomes = {"A", "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K"};
        int[] valores = {1, 2, 3, 4, 5, 6, 7, 8, 9, 0, 0, 0, 0};
        String[] naipes = {"Copas", "Ouros", "Espadas", "Paus"};

        cartas = new Carta[nomes.length * naipes.length];
        int posicao = 0;
        for (String naipe : naipes) {
            for (int i = 0; i < nomes.length; i++) {
                cartas[posicao] = new Carta(nomes[i], naipe, valores[i]);
                posicao++;
            }
        }
        restantes = cartas.length;
    }

    Carta sortearCarta() {
        if (restantes == 0) {
            throw new IllegalStateException("O baralho está vazio.");
        }
        int indice = Jogo.criarNumeroAleatorio(restantes);
        Carta sorteada = cartas[indice];

        // Substitui a carta sorteada pela última que ainda estava disponível.
        restantes--;
        cartas[indice] = cartas[restantes];
        cartas[restantes] = null;
        return sorteada;
    }
}
