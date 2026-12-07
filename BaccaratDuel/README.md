# Baccarat Duel

Jogo para dois participantes no console. Cada classe e a interface têm seu próprio arquivo em `src/`. O ponto de entrada é `main.java`.

## Abrir no IntelliJ IDEA

1. Abra a pasta `main` pelo menu **File → Open**.
2. Se o IntelliJ pedir um SDK, selecione um JDK 17 ou 21 em **File → Project Structure → Project → SDK**. A IDE também oferece **Download JDK** nesse seletor.
3. Abra `src/main.java` e clique no triângulo verde ao lado de `main`.
4. Digite as escolhas no console da aba **Run**. Os dois participantes usam o mesmo teclado e devem olhar para a tela apenas no próprio turno se quiserem manter as escolhas e a espiada em segredo.

## Como o jogo funciona

- Escolham personagens diferentes. Em cada rodada, cada pessoa prevê **Jogador**, **Banco** ou **Empate** e aposta 1 ou 2 pontos. Yuri 22 pode apostar 3.
- A previsão pode ser trocada uma vez por participante em toda a partida, após os dois turnos e antes da revelação. O valor apostado continua o mesmo.
- Cada mão recebe duas cartas. O valor final é a soma das cartas módulo 10. O resultado corresponde à mão com o maior valor, ou a empate quando forem iguais.
- Acertos somam o valor apostado e erros subtraem esse valor. O placar começa em zero e pode ficar negativo. Nas rodadas 3, 6 e 9 há um sorteio com 50% de chance de dobrar somente os ganhos.
- Valentina mantém os pontos quando erra pela primeira vez. Hudson pode espiar a primeira carta da mão do Jogador uma vez por partida, antes de prever. O maior placar após dez rodadas vence.

## Onde está cada parte

| Parte | Onde encontrar |
| --- | --- |
| Inicialização e laço das rodadas | `main.java`, método `main()` |
| Contrato do jogo e `Random.nextInt()` | Interface `Jogo.java`, método `criarNumeroAleatorio()` |
| Sorteio sem reposição | `Baralho.sortearCarta()`. O `Carta[]` guarda as 52 cartas. A carta sorteada é substituída pela última disponível e a quantidade restante diminui. |
| Escolha exclusiva dos personagens | `JogoBaccarat.iniciarJogo()` monta o `Map<Integer, Jogador>`. `Jogador.setPersonagem()` retira do mapa o personagem escolhido. |
| Ordem dos participantes | O `ArrayList<Jogador>` guarda os dois objetos selecionados na ordem dos turnos. |
| Herança e polimorfismo | `Jogador` é abstrata. O jogo usa o tipo `Jogador` para chamar a habilidade da subclasse selecionada. Cada personagem concreto é `final`. |
| Habilidades | `Valentina.java`, `HudsonAmorim.java` e `Yuri22.java` |
| Entrada inválida | `Entrada.java` pede o valor novamente se o texto não for inteiro, estiver fora da faixa ou se a resposta fugir de s/n. |

Abra `UML.svg` no navegador para ver as classes e suas relações. Consulte `REFERENCIAS.txt` para o registro do enunciado e do prompt usado.
