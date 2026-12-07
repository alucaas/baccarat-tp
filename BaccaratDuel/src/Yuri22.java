final class Yuri22 extends Jogador {
    Yuri22() {
        super("Yuri 22");
    }

    @Override
    void contarHistoria() {
        System.out.println(this + ", 25 anos. É ousado e gosta de arriscar.");
        System.out.println("   " + modificaRegra());
    }

    @Override
    String modificaRegra() {
        return "Pode apostar até 3 pontos em cada rodada.";
    }

    @Override
    int limiteAposta() {
        return 3;
    }
}
