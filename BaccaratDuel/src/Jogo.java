import java.util.ArrayList;
import java.util.Random;

interface Jogo {
    Random SORTEADOR = new Random();

    ArrayList<Jogador> iniciarJogo();

    void jogarTurno(Jogador jogador);

    boolean jogoAcabou();

    static int criarNumeroAleatorio() {
        return criarNumeroAleatorio(2);
    }

    static int criarNumeroAleatorio(int limite) {
        return SORTEADOR.nextInt(limite);
    }
}
