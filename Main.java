import java.util.*;
public class Main {
    public static void main(String[] args) {
        Turnos jogo = new Turnos();
<<<<<<< HEAD
=======

>>>>>>> fe61da29a2a757c364140d54779c0c5ffdd5e4c2
        ArrayList<Jogador> jogadores = jogo.iniciarJogo();
        Jogador jogador1 = jogadores.get(0);
        Jogador jogador2 = jogadores.get(1);

        int turno = 0;
        int maxTurnos = 20;

        System.out.println("=== BATALHA INICIADA ===\n");

        while (!jogo.jogoAcabou() && turno < maxTurnos) {
            Jogador jogadorAtual;
            Jogador oponente;

            if (turno % 2 == 0) {
                jogadorAtual = jogador1;
                oponente = jogador2;

            } else {
                jogadorAtual = jogador2;
                oponente = jogador1;
            }

            System.out.println("\n--- Turno " + (turno + 1) + " | " + jogadorAtual.nome + " ---\n");
            // System.out.println("HP: " + jogadorAtual.getHP() + " | PE: " + jogadorAtual.PE);
            jogadorAtual.status();
            oponente.status();

            // System.out.println("HP do oponente: " + (jogadorAtual == jogador1 ? jogador2.getHP() : jogador1.getHP()));
            System.out.println();

            jogo.jogarTurno(jogadorAtual, oponente);

            if (jogadorAtual.turno_extra) {
                System.out.println("\n[TURNO EXTRA] " + jogadorAtual.nome + " joga novamente!\n");
                jogo.jogarTurno(jogadorAtual, oponente);
            }

            turno++;
        }

<<<<<<< HEAD
        if(turno >= maxTurnos && jogador1.getHP() > 0 && jogador2.getHP() > 0){
            if (jogador1.getHP() > jogador2.getHP()) {
                System.out.println("Limite de turnos atingido! " + jogador1.nome + " venceu com mais HP!");
            } else if (jogador2.getHP() > jogador1.getHP()) {
                System.out.println("Limite de turnos atingido! " + jogador2.nome + " venceu com mais HP!");
            } else {
                System.out.println("Empate!");
            }
=======

>>>>>>> fe61da29a2a757c364140d54779c0c5ffdd5e4c2
        }

        }
    }

/* 
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner tec = new Scanner(System.in);

        
        System.out.println("Escolha um personagem:\nDigite 1: Thor\nDigite 2: Melquesideque\nDigite 3: Loki");
        int personagem = tec.nextInt();
        if (personagem == 1) {
            Jogador jogador3 = new Thor();
        }
        if (personagem == 2) {
            Jogador jogador3 = new Melquisedeque();
        }
        if (personagem == 3) {
            Jogador jogador3 = new Loki();
>>>>>>> 43ddb2d47bbf71f2eb1d768b1c513d25ca8cbfb0
        }

    }
}
    */