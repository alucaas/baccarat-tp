import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

final class JogoBaccarat implements Jogo {
    private static final int TOTAL_RODADAS = 10;
    private static final int JOGADOR = 1;
    private static final int BANCO = 2;
    private static final int EMPATE = 3;
    private static final String[] RESULTADOS = {"", "Jogador", "Banco", "Empate"};

    private final Entrada entrada;
    private final ArrayList<Jogador> jogadores = new ArrayList<>();
    private Baralho baralho;
    private Carta primeiraCarta;
    private int rodada;
    private int multiplicador;
    private int resultado;

    JogoBaccarat(Entrada entrada) {
        this.entrada = entrada;
    }

    @Override
    public ArrayList<Jogador> iniciarJogo() {
        jogadores.clear();
        baralho = new Baralho();
        rodada = 0;
        System.out.println("========================================");
        System.out.println("             BACCARAT DUEL");
        System.out.println("========================================\n");
        System.out.println("Dois participantes disputam dez rodadas no mesmo console.");
        System.out.println("Preveja qual mão vence: Jogador, Banco ou Empate.");
        System.out.println("Cada mão tem duas cartas. A mão mais próxima de 9 vence.");
        System.out.println("A vale 1. De 2 a 9 vale o número da carta. 10, J, Q e K valem 0.");
        System.out.println("A pontuação da mão é o último algarismo da soma.");
        System.out.println("Acerto soma o valor apostado. Erro subtrai o valor apostado.");
        System.out.println("O placar começa em zero e pode ficar negativo.");
        System.out.println("Uma vez por partida, você pode mudar sua previsão antes da revelação.");
        System.out.println("A cada três rodadas, um evento pode dobrar os pontos dos acertos.\n");

        Map<Integer, Jogador> disponiveis = new LinkedHashMap<>();
        disponiveis.put(1, new Valentina());
        disponiveis.put(2, new HudsonAmorim());
        disponiveis.put(3, new Yuri22());

        System.out.println("\nPersonagens");
        for (int id : disponiveis.keySet()) {
            System.out.print(id + " - ");
            disponiveis.get(id).contarHistoria();
        }

        for (int numero = 1; numero <= 2; numero++) {
            System.out.println("\nParticipante " + numero);
            int id = entrada.lerInteiro("Escolha um personagem (1 a 3): ", 1, 3);
            while (!disponiveis.containsKey(id)) {
                System.out.println("Esse personagem já foi escolhido.");
                id = entrada.lerInteiro("Escolha outro personagem: ", 1, 3);
            }
            Jogador jogador = Jogador.setPersonagem(id, disponiveis);
            jogadores.add(jogador);
            System.out.println("Você vai jogar com " + jogador + ".");
        }
        return jogadores;
    }

    void iniciarRodada() {
        rodada++;
        multiplicador = 1;
        System.out.println("\n========================================");
        System.out.println("        RODADA " + rodada + " DE " + TOTAL_RODADAS);
        System.out.println("========================================");
        if (rodada % 3 == 0) {
            if (Jogo.criarNumeroAleatorio() == 1) {
                multiplicador = 2;
                System.out.println("\nRodada surpresa: os acertos valem o dobro!");
            } else {
                System.out.println("\nRodada surpresa: o sorteio manteve a pontuação normal.");
            }
        }
        entrada.pausar("\nPressione Enter para distribuir a carta inicial (ela ficará oculta).");
        primeiraCarta = baralho.sortearCarta();
    }

    @Override
    public void jogarTurno(Jogador jogador) {
        System.out.println("\nVez de " + jogador + " | Placar: " + jogador.getPontos());
        jogador.espiarCarta(entrada, primeiraCarta);
        jogador.pensarEstrategia(entrada);
        jogador.aplicarEstrategia();
    }

    void revelarCartas() {
        System.out.println("\n--- PREVISÕES REGISTRADAS ---");
        System.out.println("Última chance antes de revelar as cartas.\n");
        for (Jogador jogador : jogadores) {
            jogador.usarSegundaChance(entrada);
        }

        System.out.println("\n--- REVELAÇÃO DAS CARTAS ---");
        entrada.pausar("\nPressione Enter para revelar a primeira carta do Jogador.");
        System.out.println("Jogador - Carta 1: " + primeiraCarta);
        Carta segundaCarta = sortearEExibir("Jogador - Carta 2");
        Carta primeiraBanco = sortearEExibir("Banco - Carta 1");
        Carta segundaBanco = sortearEExibir("Banco - Carta 2");
        int pontosJogador = mostrarMao("Jogador", primeiraCarta, segundaCarta);
        int pontosBanco = mostrarMao("Banco", primeiraBanco, segundaBanco);

        if (pontosJogador > pontosBanco) {
            resultado = JOGADOR;
        } else if (pontosBanco > pontosJogador) {
            resultado = BANCO;
        } else {
            resultado = EMPATE;
        }
        System.out.println("\nResultado da rodada: " + RESULTADOS[resultado] + "\n");
    }

    private Carta sortearEExibir(String descricao) {
        entrada.pausar("\nPressione Enter para sortear a próxima carta.");
        Carta carta = baralho.sortearCarta();
        System.out.println(descricao + ": " + carta);
        return carta;
    }

    private int mostrarMao(String nome, Carta primeira, Carta segunda) {
        int pontos = (primeira.getValor() + segunda.getValor()) % 10;
        System.out.println("\nMão do " + nome + ":");
        System.out.println("  Carta 1: " + primeira);
        System.out.println("  Carta 2: " + segunda);
        System.out.println("  Pontos: " + pontos);
        return pontos;
    }

    void pontuacao() {
        System.out.println("--- PONTUAÇÃO ---");
        for (Jogador jogador : jogadores) {
            int ganho = jogador.registrarResultado(resultado, multiplicador);
            System.out.println(jogador + " | Variação: " + ganho
                    + " | Placar: " + jogador.getPontos());
        }
        System.out.println();
    }

    @Override
    public boolean jogoAcabou() {
        return rodada >= TOTAL_RODADAS;
    }

    void mostrarVencedor() {
        Jogador primeiro = jogadores.get(0);
        Jogador segundo = jogadores.get(1);
        System.out.println("\n========================================");
        System.out.println("             PLACAR FINAL");
        System.out.println("========================================");
        System.out.println(primeiro + ": " + primeiro.getPontos());
        System.out.println(segundo + ": " + segundo.getPontos());
        if (primeiro.getPontos() > segundo.getPontos()) {
            System.out.println("Vencedor: " + primeiro);
        } else if (segundo.getPontos() > primeiro.getPontos()) {
            System.out.println("Vencedor: " + segundo);
        } else {
            System.out.println("A partida terminou empatada.");
        }
    }
}
