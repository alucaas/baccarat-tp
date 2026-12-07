import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        JogoBaccarat jogo = new JogoBaccarat(new Entrada(scanner));

        try {
            ArrayList<Jogador> jogadores = jogo.iniciarJogo();
            while (!jogo.jogoAcabou()) {
                jogo.iniciarRodada();
                for (Jogador jogador : jogadores) {
                    jogo.jogarTurno(jogador);
                }
                jogo.revelarCartas();
                jogo.pontuacao();
            }
            jogo.mostrarVencedor();
        } catch (NoSuchElementException erro) {
            System.out.println("\nA entrada foi encerrada. Partida interrompida.");
        } finally {
            scanner.close();
        }
    }
}
