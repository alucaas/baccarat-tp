import java.util.Map;

abstract class Jogador {
    private final String nome;
    private int pontos;
    private int previsaoEscolhida;
    private int apostaEscolhida;
    private int previsao;
    private int aposta;
    private boolean usouSegundaChance;

    Jogador(String nome) {
        this.nome = nome;
    }

    static Jogador setPersonagem(int idPersonagem, Map<Integer, Jogador> disponiveis) {
        return disponiveis.remove(idPersonagem);
    }

    void pensarEstrategia(Entrada entrada) {
        previsaoEscolhida = lerPrevisao(entrada);
        apostaEscolhida = entrada.lerInteiro("Quanto vai apostar (1 a " + limiteAposta()
                + ")? ", 1, limiteAposta());
    }

    void aplicarEstrategia() {
        previsao = previsaoEscolhida;
        aposta = apostaEscolhida;
    }

    private int lerPrevisao(Entrada entrada) {
        return entrada.lerInteiro("Previsão (1 Jogador, 2 Banco, 3 Empate): ", 1, 3);
    }

    void usarSegundaChance(Entrada entrada) {
        if (!usouSegundaChance && entrada.confirmar(nome + ", deseja mudar sua previsão?")) {
            int novaPrevisao = lerPrevisao(entrada);
            while (novaPrevisao == previsao) {
                System.out.println("Escolha uma previsão diferente da atual.");
                novaPrevisao = lerPrevisao(entrada);
            }
            previsao = novaPrevisao;
            usouSegundaChance = true;
        }
    }

    int registrarResultado(int resultado, int multiplicador) {
        int ganho;
        if (previsao == resultado) {
            ganho = aposta * multiplicador;
        } else {
            ganho = calcularPerda(aposta);
        }
        pontos += ganho;
        return ganho;
    }

    int getPontos() {
        return pontos;
    }

    int limiteAposta() {
        return 2;
    }

    int calcularPerda(int valorApostado) {
        return -valorApostado;
    }

    void espiarCarta(Entrada entrada, Carta carta) {
        // Só Hudson tem esta habilidade.
    }

    abstract void contarHistoria();

    abstract String modificaRegra();

    @Override
    public String toString() {
        return nome;
    }
}
