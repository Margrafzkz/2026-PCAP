/*
- Disciplina: 2026-PCAP
- Projeto   : MeuApp v5.0 - o Fliperama em Java (Aula 33 e 34)
- Autor     : Matheus Margraf
- LIAC      : Sistema completo com menu validado, cadastro dinamico, alteracao, exclusao com confirmacao, ranking sem alterar ordem original, tres jogos que salvam partidas imediatamente e persistencia completa em CSV.
 */
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

class Jogador {
    String apelido;
    int partidas;
}

public class Fliperama {
    static final String DONO = "MARGRAF";
    static final String ARQUIVO = "jogadores.csv";
    static Scanner teclado = new Scanner(System.in);
    static Random sorteio = new Random();

    static void linha() {
        System.out.println("========================================");
    }

    static void titulo(String texto) {
        linha();
        System.out.println("   " + texto);
        linha();
    }

    static int lerInteiro() {
        int numero = -1;

        if (teclado.hasNextInt()) {
            numero = teclado.nextInt();
        }
        teclado.nextLine();
        return numero;
    }

    static int lerNumero(String mensagem, int minimo, int maximo) {
        int numero;

        System.out.print(mensagem + ": ");
        numero = lerInteiro();
        while (numero < minimo || numero > maximo) {
            System.out.print("Opcao invalida! Tente de novo: ");
            numero = lerInteiro();
        }
        return numero;
    }

    static String lerTexto(String mensagem) {
        System.out.print(mensagem + ": ");
        return teclado.nextLine().trim();
    }

    static int buscar(ArrayList<Jogador> jogadores, String procurado) {
        int i, qtd = jogadores.size();

        for (i = 0; i < qtd; i++) {
            if (jogadores.get(i).apelido.equals(procurado)) {
                return i;
            }
        }
        return -1;
    }

    static void salvar(ArrayList<Jogador> jogadores) throws IOException {
        PrintWriter arquivo = new PrintWriter(ARQUIVO);
        Jogador j;
        int i, qtd = jogadores.size();

        for (i = 0; i < qtd; i++) {
            j = jogadores.get(i);
            arquivo.println(j.apelido + "," + j.partidas);
        }
        arquivo.close();
    }

    static void carregar(ArrayList<Jogador> jogadores) throws IOException {
        File arquivo = new File(ARQUIVO);
        Scanner leitor;
        String[] partes;
        Jogador j;

        if (!arquivo.exists()) {
            System.out.println("Nenhum arquivo encontrado. Cadastro comecou vazio.");
            return;
        }
        leitor = new Scanner(arquivo);
        while (leitor.hasNextLine()) {
            String linhaLida = leitor.nextLine().trim();
            if (!linhaLida.isEmpty()) {
                partes = linhaLida.split(",");
                j = new Jogador();
                j.apelido = partes[0];
                j.partidas = Integer.parseInt(partes[1]);
                jogadores.add(j);
            }
        }
        leitor.close();

        int qtd = jogadores.size();
        if (qtd == 0) {
            System.out.println("Arquivo vazio. Cadastro comecou vazio.");
        } else {
            System.out.println(qtd + " jogador(es) carregado(s) do arquivo.");
        }
    }

    static void cadastrar(ArrayList<Jogador> jogadores) throws IOException {
        Jogador novo = new Jogador();

        titulo("NOVO JOGADOR");
        novo.apelido = lerTexto("Apelido");

        if (novo.apelido.isEmpty() || novo.apelido.contains(",")) {
            System.out.println("Apelido invalido! Nao pode ser vazio nem conter virgula.");
            return;
        }
        if (buscar(jogadores, novo.apelido) != -1) {
            System.out.println("Apelido ja cadastrado!");
            return;
        }

        novo.partidas = 0;
        jogadores.add(novo);
        salvar(jogadores);
        System.out.println("Jogador " + novo.apelido + " cadastrado.");
    }

    static void alterar(ArrayList<Jogador> jogadores) throws IOException {
        String atual, novoApelido;
        int pos;

        titulo("ALTERAR APELIDO");
        atual = lerTexto("Apelido atual");
        pos = buscar(jogadores, atual);

        if (pos == -1) {
            System.out.println("Jogador nao encontrado.");
            return;
        }

        novoApelido = lerTexto("Novo apelido");
        if (novoApelido.isEmpty() || novoApelido.contains(",")) {
            System.out.println("Apelido invalido! Nao pode ser vazio nem conter virgula.");
            return;
        }
        if (buscar(jogadores, novoApelido) != -1) {
            System.out.println("Esse novo apelido ja esta em uso!");
            return;
        }

        jogadores.get(pos).apelido = novoApelido;
        salvar(jogadores);
        System.out.println("Apelido alterado para " + novoApelido + ".");
    }

    static void excluir(ArrayList<Jogador> jogadores) throws IOException {
        String alvo;
        int pos, confirmacao;

        titulo("EXCLUIR JOGADOR");
        alvo = lerTexto("Apelido para excluir");
        pos = buscar(jogadores, alvo);

        if (pos == -1) {
            System.out.println("Jogador nao encontrado.");
            return;
        }

        confirmacao = lerNumero("Tem certeza que deseja excluir " + alvo + "? [1] Sim [0] Nao", 0, 1);
        if (confirmacao == 1) {
            jogadores.remove(pos);
            salvar(jogadores);
            System.out.println("Jogador " + alvo + " excluido.");
        } else {
            System.out.println("Exclusao cancelada.");
        }
    }

    static void listar(ArrayList<Jogador> jogadores) {
        Jogador j;
        int i, qtd = jogadores.size();

        titulo("JOGADORES CADASTRADOS");
        if (qtd == 0) {
            System.out.println("Nenhum jogador cadastrado ainda.");
        }
        for (i = 0; i < qtd; i++) {
            j = jogadores.get(i);
            System.out.println(j.apelido + " | " + j.partidas + " partidas");
        }
    }

    static void ranking(ArrayList<Jogador> jogadores) {
        int i, k, qtd = jogadores.size();
        ArrayList<Jogador> copia = new ArrayList<Jogador>();

        titulo("RANKING DE PARTIDAS");
        if (qtd == 0) {
            System.out.println("Nenhum jogador cadastrado ainda.");
            return;
        }

        for (i = 0; i < qtd; i++) {
            copia.add(jogadores.get(i));
        }

        for (i = 0; i < qtd - 1; i++) {
            for (k = i + 1; k < qtd; k++) {
                if (copia.get(k).partidas > copia.get(i).partidas) {
                    Jogador temp = copia.get(i);
                    copia.set(i, copia.get(k));
                    copia.set(k, temp);
                }
            }
        }

        for (i = 0; i < qtd; i++) {
            Jogador j = copia.get(i);
            System.out.println((i + 1) + "o lugar: " + j.apelido + " | " + j.partidas + " partidas");
        }
    }

    static void jogarAdivinhe(ArrayList<Jogador> jogadores) throws IOException {
        Jogador jogador;
        String quem;
        int pos, segredo, palpite, tentativas;

        titulo("ADIVINHE O NUMERO");
        quem = lerTexto("Quem vai jogar");
        pos = buscar(jogadores, quem);
        if (pos == -1) {
            System.out.println("Cadastre esse apelido antes de jogar.");
            return;
        }

        segredo = sorteio.nextInt(100) + 1;
        System.out.println("Pensei num numero de 1 a 100.");

        palpite = lerNumero("Seu palpite", 1, 100);
        tentativas = 1;
        while (palpite != segredo) {
            if (palpite < segredo) {
                System.out.println("Maior!");
            } else {
                System.out.println("Menor!");
            }
            palpite = lerNumero("Seu palpite", 1, 100);
            tentativas = tentativas + 1;
        }
        System.out.println("Acertou em " + tentativas + " tentativas, " + quem + "!");

        jogador = jogadores.get(pos);
        jogador.partidas = jogador.partidas + 1;
        salvar(jogadores);
    }

    static String sortearJogada() {
        int n = sorteio.nextInt(3);

        if (n == 0) {
            return "pedra";
        } else if (n == 1) {
            return "papel";
        }
        return "tesoura";
    }

    static boolean vence(String a, String b) {
        return (a.equals("pedra") && b.equals("tesoura"))
            || (a.equals("papel") && b.equals("pedra"))
            || (a.equals("tesoura") && b.equals("papel"));
    }

    static String lerJogada() {
        String jogada = lerTexto("pedra, papel ou tesoura").toLowerCase();

        while (!jogada.equals("pedra") && !jogada.equals("papel") && !jogada.equals("tesoura")) {
            jogada = lerTexto("Jogada invalida! pedra, papel ou tesoura").toLowerCase();
        }
        return jogada;
    }

    static void jogarPedraPapel(ArrayList<Jogador> jogadores) throws IOException {
        Jogador jogador;
        String quem, sua, minha;
        int pos;

        titulo("PEDRA, PAPEL e TESOURA");
        quem = lerTexto("Quem vai jogar");
        pos = buscar(jogadores, quem);
        if (pos == -1) {
            System.out.println("Cadastre esse apelido antes de jogar.");
            return;
        }

        sua = lerJogada();
        minha = sortearJogada();
        System.out.println("Eu joguei " + minha + ".");
        if (sua.equals(minha)) {
            System.out.println("Empate!");
        } else if (vence(sua, minha)) {
            System.out.println("Voce venceu, " + quem + "!");
        } else {
            System.out.println("Eu venci!");
        }

        jogador = jogadores.get(pos);
        jogador.partidas = jogador.partidas + 1;
        salvar(jogadores);
    }

    static boolean ehPar(int numero) {
        return numero % 2 == 0;
    }

    static void jogarParOuImpar(ArrayList<Jogador> jogadores) throws IOException {
        Jogador jogador;
        String quem;
        int pos, escolha, numJogador, numComputador, soma;

        titulo("PAR OU IMPAR");
        quem = lerTexto("Quem vai jogar");
        pos = buscar(jogadores, quem);
        if (pos == -1) {
            System.out.println("Cadastre esse apelido antes de jogar.");
            return;
        }

        escolha = lerNumero("Escolha [1] Par ou [2] Impar", 1, 2);
        numJogador = lerNumero("Digite um numero de 0 a 10", 0, 10);
        numComputador = sorteio.nextInt(11);
        soma = numJogador + numComputador;

        System.out.println("Eu joguei " + numComputador + ". Soma = " + soma + ".");
        boolean deuPar = ehPar(soma);

        if ((deuPar && escolha == 1) || (!deuPar && escolha == 2)) {
            System.out.println("Deu " + (deuPar ? "PAR" : "IMPAR") + "! Voce venceu, " + quem + "!");
        } else {
            System.out.println("Deu " + (deuPar ? "PAR" : "IMPAR") + "! Eu venci!");
        }

        jogador = jogadores.get(pos);
        jogador.partidas = jogador.partidas + 1;
        salvar(jogadores);
    }

    static void mostrarMenu() {
        linha();
        System.out.println("   FLIPERAMA DO " + DONO);
        linha();
        System.out.println("[1] Adivinhe o Numero");
        System.out.println("[2] Pedra, Papel e Tesoura");
        System.out.println("[3] Par ou Impar");
        System.out.println("[4] Cadastrar jogador");
        System.out.println("[5] Listar jogadores");
        System.out.println("[6] Ranking de partidas");
        System.out.println("[7] Alterar apelido");
        System.out.println("[8] Excluir jogador");
        System.out.println("[0] Sair");
        linha();
    }

    public static void main(String[] args) throws IOException {
        ArrayList<Jogador> jogadores = new ArrayList<Jogador>();
        int opcao;

        carregar(jogadores);
        mostrarMenu();
        opcao = lerNumero("Sua escolha", 0, 8);
        while (opcao != 0) {
            if (opcao == 1) {
                jogarAdivinhe(jogadores);
            } else if (opcao == 2) {
                jogarPedraPapel(jogadores);
            } else if (opcao == 3) {
                jogarParOuImpar(jogadores);
            } else if (opcao == 4) {
                cadastrar(jogadores);
            } else if (opcao == 5) {
                listar(jogadores);
            } else if (opcao == 6) {
                ranking(jogadores);
            } else if (opcao == 7) {
                alterar(jogadores);
            } else if (opcao == 8) {
                excluir(jogadores);
            }
            mostrarMenu();
            opcao = lerNumero("Sua escolha", 0, 8);
        }

        salvar(jogadores);
        titulo("Ate a proxima!");
    }
}