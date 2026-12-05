import java.util.*;
public class Main {
    // Bug: A passiva do Melquisedeque está com erro: não ativa e depois de outro turno ativa
    public static void main(String[] args) {
        Turnos jogo = new Turnos();
        ArrayList<Jogador> jogadores = jogo.iniciarJogo();
        if (jogadores == null) {
            return;
        }
        jogo.musicaMenu.parar();
        MusicPlayer musica = new MusicPlayer();
        musica.tocar("sounds/batalha.wav");
        musica.setVolume(0.3f);


        Jogador jogador1 = jogadores.get(0);
        Jogador jogador2 = jogadores.get(1);

        int turno = 0;
        int maxTurnos = 20;

        System.out.println("\n=== BATALHA INICIADA ===\n");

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
            jogadorAtual.status();
            oponente.status();

            System.out.println();

            jogo.jogarTurno(jogadorAtual, oponente);

            // if (jogadorAtual.turno_extra && oponente.getHP() > 0) {
            //     System.out.println("\n[TURNO EXTRA] " + jogadorAtual.nome + " joga novamente!\n");
            //     jogo.jogarTurno(jogadorAtual, oponente);
            // }

            turno++;
        }

        musica.parar();

        if(turno >= maxTurnos && jogador1.getHP() > 0 && jogador2.getHP() > 0){
            if (jogador1.getHP() > jogador2.getHP()) {
                System.out.println("Limite de turnos atingido! " + jogador1.nome + " venceu com mais HP!");
            } else if (jogador2.getHP() > jogador1.getHP()) {
                System.out.println("Limite de turnos atingido! " + jogador2.nome + " venceu com mais HP!");
            } else {
                System.out.println("Empate!");
            }
        }

    }
}