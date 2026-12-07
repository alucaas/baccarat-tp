import java.util.Scanner;

final class Entrada {
    private final Scanner scanner;

    Entrada(Scanner scanner) {
        this.scanner = scanner;
    }

    int lerInteiro(String mensagem, int minimo, int maximo) {
        while (true) {
            System.out.print(mensagem);
            try {
                int valor = Integer.parseInt(scanner.nextLine().trim());
                if (valor >= minimo && valor <= maximo) {
                    return valor;
                }
            } catch (NumberFormatException erro) {
                // A entrada não é um inteiro. O laço pede outra tentativa.
            }
            System.out.println("Digite um número inteiro de " + minimo + " a " + maximo + ".");
        }
    }

    boolean confirmar(String pergunta) {
        while (true) {
            System.out.print(pergunta + " (s/n): ");
            String resposta = scanner.nextLine().trim();
            if (resposta.equalsIgnoreCase("s")) {
                return true;
            }
            if (resposta.equalsIgnoreCase("n")) {
                return false;
            }
            System.out.println("Digite s ou n.");
        }
    }

    void pausar(String mensagem) {
        System.out.println(mensagem);
        scanner.nextLine();
    }
}
