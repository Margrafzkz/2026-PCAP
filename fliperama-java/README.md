# Fliperama em Java (MeuApp v5.0)

## O que e
Sistema de fliperama via terminal que gerencia o cadastro de jogadores, ranking e contabiliza partidas em tres minijogos.
O projeto e a evolucao em Java de um sistema desenvolvido originalmente em C++ (`fliperama.cpp`).

## Como compilar e rodar
javac Fliperama.java
java Fliperama

## Arquivos
- Fliperama.java: Codigo-fonte com a logica dos tres jogos, CRUD de jogadores, ranking e persistencia.
- jogadores.csv: Guarda o apelido na primeira coluna e o numero de partidas na segunda.

## C++ x Java: o que mudou
| O que | No fliperama.cpp (linha) | No Fliperama.java (linha) |
|---|---|---|
| guardar um jogador | apelidos.push_back(novo) (l. 96) | jogadores.add(novo) (l. 131) |
| comparar apelidos | == (l. 56) | .equals(...) (l. 66) |
| a funcao que cadastra | void cadastrar(... &apelidos, ...) (l. 85) | static void cadastrar(ArrayList<Jogador> jogadores) (l. 114) |
| gravar no arquivo | ofstream arquivo(ARQUIVO) (l. 64) | PrintWriter arquivo = new PrintWriter(ARQUIVO) (l. 73) |
| arquivo que nao existe | while (getline(arquivo, ...)) (l. 77) | if (!arquivo.exists()) return; (l. 89) |
| lista passada ao metodo | vector<string> &apelidos (l. 53) | ArrayList<Jogador> jogadores (l. 62) |

## O que o Java decidiu por mim
Em C++, eu precisava passar vetores por referencia com `&` e limpar o buffer do teclado manualmente.
Em Java, objetos como `ArrayList` sao passados por referencia automaticamente e o Garbage Collector gerencia a memoria.
A clausula `throws IOException` avisa ao compilador que o metodo pode falhar ao ler ou gravar arquivos no disco.
Com isso, o Java delega a responsabilidade de tratar erros de entrada e saida para quem chamou o metodo, sem exigir `try-catch` local.

## O que continua comigo
- Comparar textos com `.equals()` (l. 66): o Java nao compara o conteudo de Strings com `==`, entao eu continuo decidindo usar `.equals()`.
- Recusar apelido repetido (l. 124): a regra de negocio de verificar `buscar(...) != -1` antes de cadastrar continua sendo responsabilidade da minha logica.

## O Fliperama em cinco versoes
- Blocos: introduziu a logica sequencial, condicionais e lacos visuais sem preocupacao com sintaxe.
- Python: trouxe tipagem dinamica e listas nativas faceis de manipular sem declarar tamanhos ou tipos.
- C: exigiu controle manual de memoria, arrays de tamanho fixo e manipulacao direta de ponteiros e strings.
- C++: permitiu listas dinamicas com `vector` e leitura de arquivos com `fstream`, mas exigiu passagem por referencia (`&`).
- Java: uniu dados em objetos (`Jogador`), trouxe `ArrayList` e `Scanner`, e assumiu o gerenciamento de memoria automaticamente.

## Exemplo de execucao
3 jogador(es) carregado(s) do arquivo.
========================================
   FLIPERAMA DO MARGRAF
========================================
[1] Adivinhe o Numero
[2] Pedra, Papel e Tesoura
[3] Par ou Impar
[4] Cadastrar jogador
[5] Listar jogadores
[6] Ranking de partidas
[7] Alterar apelido
[8] Excluir jogador
[0] Sair
========================================
Sua escolha: 3
========================================
   PAR OU IMPAR
========================================
Quem vai jogar: Margraf
Escolha [1] Par ou [2] Impar: 1
Digite um numero de 0 a 10: 4
Eu joguei 2. Soma = 6.
Deu PAR! Voce venceu, Margraf!

## Autoavaliação
| Criterio | conceito que espero | Onde se prova (arquivo e linha) |
|---|---|---|
| 1. estrutura, compilação e Git | A | Fliperama.java (l. 1 a 24 e l. 342 a 371) | 
| 2. Cadastro: fichas e lista | A | Fliperama.java (l. 14 a 17 e l. 114 a 227) | 
| 3. Jogos e partidas | A | Fliperama.java (l. 229 a 329) | 
| 4. Persistencia | A |  Fliperama.java (l. 72 a 112) | 
| 5. Documentaçao e comparaçao | A | README.md (l. 1 a 68) | 