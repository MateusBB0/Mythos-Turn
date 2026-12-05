import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;
public class Turnos implements Jogo {
    private ArrayList<Jogador> jogadores;
    public Scanner tec;
    public Jogador jogador1;
    public Jogador jogador2;
    public MusicPlayer musicaMenu = new MusicPlayer();

    public void setJogadores(ArrayList<Jogador> jogadores) {
        if (jogadores != null) {
            this.jogadores = jogadores;
        }
    }

    public Turnos() {
        this.jogadores = new ArrayList<>();
        this.tec = new Scanner(System.in);
    }

    public boolean MudarPersonagem(Jogador escolhido) {
        System.out.println("\n--- PERSONAGEM SELECIONADO ---");
        escolhido.descricao();

        while (true) {
            try {
                System.out.println("\nTem certeza da sua escolha? Digite 1 para SIM ou 0 para MUDAR:");
                int op2 = tec.nextInt();

                if (op2 == 1) {
                    return true;
                } else if (op2 == 0) {
                    System.out.println("Escolha cancelada. Escolha outro personagem!");
                    return false;
                } else {
                    System.out.println("Opção inválida! Digite apenas 1 ou 0.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Erro, escreva somente números!");
                tec.nextLine();
            }
        }
    }

    @Override
    public ArrayList<Jogador> iniciarJogo() {
        musicaMenu.tocar("sounds/menu.wav");
        musicaMenu.setVolume(0.3f);

        System.out.println("BEM VINDO AO MYTHOS TURN!");
        this.jogadores = new ArrayList<>();
        this.jogador1 = null;
        this.jogador2 = null;

        while (jogador1 == null || jogador2 == null) {
            // Escolha do Jogador 1
            if (jogador1 == null) {
                System.out.println("\nJogador 1, escolha seu personagem:");
                System.out.println("Digite 1: Thor");
                System.out.println("Digite 2: Melquisedeque");
                System.out.println("Digite 3: Loki");
                System.out.println("Digite 0: Fechar jogo");

                try {
                    int opcao1 = tec.nextInt();
                    Jogador escolhido = null;

                    switch (opcao1) {
                        case 1:
                            escolhido = new Thor();
                            break;
                        case 2:
                            escolhido = new Melquisedeque();
                            break;
                        case 3:
                            escolhido = new Loki();
                            break;
                        case 0:
                            musicaMenu.parar();
                            System.out.println("\nSaindo do jogo...");
                            System.exit(0); // Saindo do programa
                        default:
                            System.out.println("Nenhum personagem foi escolhido! Tente novamente!");
                            break;
                    }

                    if (escolhido != null && MudarPersonagem(escolhido)) {
                        jogador1 = escolhido;
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Digite apenas números!");
                    tec.nextLine();
                }
            }
            // Escolha do Jogador 2
            else {
                System.out.println("\nJogador 2, escolha seu personagem:");
                if(!jogador1.nome.equals("Thor")){System.out.println("Digite 1: Thor");}
                if(!jogador1.nome.equals("Melquisedeque")){System.out.println("Digite 2: Melquisedeque");}
                if(!jogador1.nome.equals("Loki")){System.out.println("Digite 3: Loki");}
                System.out.println("Digite 0: Voltar para o Jogador 1");

                try {
                    int opcao2 = tec.nextInt();
                    Jogador escolhido = null;

                    switch (opcao2) {
                        case 1:
                            if(jogador1.nome.equals("Thor")){
                                System.out.println("Não pode escolher o mesmo personagem!");
                                jogador2 = null;
                                continue;
                            }else{
                                escolhido = new Thor();
                                break;
                            }
                        case 2:
                            if(jogador1.nome.equals("Melquisedeque")){
                                System.out.println("Não pode escolher o mesmo personagem!");
                                jogador2 = null;
                                continue;
                            }else{
                                escolhido = new Melquisedeque();
                                break;
                            }
                        case 3:
                            if(jogador1.nome.equals("Loki")){
                                System.out.println("Não pode escolher o mesmo personagem!");
                                jogador2 = null;
                                continue;
                            }else{
                                escolhido = new Loki();
                                break;
                            }
                        case 0:
                            System.out.println("Voltando para a escolha do Jogador 1...");
                            jogador1 = null;
                            continue;
                        default:
                            System.out.println("Nenhum personagem foi escolhido! Tente novamente!");
                            break;
                    }

                    if (escolhido != null && MudarPersonagem(escolhido)) {
                        jogador2 = escolhido;
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Digite apenas números!");
                    tec.nextLine();
                }
            }
        }

        this.jogadores.add(jogador1);
        this.jogadores.add(jogador2);

        return this.jogadores;
    }

    @Override
    public void jogarTurno(Jogador jogadorAtual, Jogador oponente) {
        do {
            jogadorAtual.defender = false;
            jogadorAtual.turno_extra = false;
            System.out.println("\nVez de " + jogadorAtual.nome + ":");

            try {
                jogadorAtual.pensarEstrategia();
                int valor = tec.nextInt();
                int id = 0;
                switch (valor) {
                    case 1:
                       id = 0;
                        break;
                    case 2:
                        System.out.println("Escolha o número do ataque elementar:");
                        for (int i = 0; i < jogadorAtual.ataques.size(); i++) {
                            if(!jogadorAtual.ataques.get(i).getElemento().equals("Físico")){
                                String nome = jogadorAtual.ataques.get(i).getNome();
                                System.out.println(i + " - " + nome + " " + jogadorAtual.ataques.get(i).getDano() + " de dano (Gasta "+ jogadorAtual.ataques.get(i).getGasta_PE() +"PE)");
                            }
                        }
                        System.out.println("0 - Voltar");
                        id = tec.nextInt();
                        
                        if(id == 0){
                            jogadorAtual.turno_extra = true;
                            continue; //acaba o loop e volta com outro turno
                        }

                        if(jogadorAtual.ataques.get(id).getElemento().equals("Físico")){
                            System.out.println("Opção inválida! Escolha um ataque elemental da lista.");
                            jogadorAtual.turno_extra = true;
                            continue;
                        }

                        break;
                    case 3:
                        System.out.println("Escolha o número do ataque físico especial:");

                        for (int i = 1; i < jogadorAtual.ataques.size(); i++) {
                            if(jogadorAtual.ataques.get(i).getElemento().equals("Físico")){
                                String nome = jogadorAtual.ataques.get(i).getNome();
                                System.out.println(i+ " - " + nome + " " + jogadorAtual.ataques.get(i).getDano() + " de dano (Gasta "+ jogadorAtual.ataques.get(i).getGasta_HP() +"HP)");
                            }
                        }
                        System.out.println("0 - Voltar");
                        id = tec.nextInt();

                        if(id == 0){
                            jogadorAtual.turno_extra = true;
                            continue; //acaba o loop e volta com outro turno
                        }

                        if(!jogadorAtual.ataques.get(id).getElemento().equals("Físico")){
                            System.out.println("Opção inválida! Escolha um ataque físico especial da lista.");
                            jogadorAtual.turno_extra = true;
                            continue;
                        }

                        break;
                    case 4:
                        break;
                    case 5:
                        if(!jogadorAtual.inventario.isEmpty()){
                            System.out.println("Escolha o número do item:");
                            for (int i = 0; i < jogadorAtual.inventario.size(); i++) {
                                System.out.println(i+1 + " - " + jogadorAtual.inventario.get(i).getNome()
                                        + " (x" + jogadorAtual.inventario.get(i).getQuantidade() + ")");
                            }
                            System.out.println("0 - Voltar");
                            id = tec.nextInt();
                            int escolha_temporario = id;
                            if(escolha_temporario == 0){
                                jogadorAtual.turno_extra = true;
                                continue; //acaba o loop e volta com outro turno
                            }
                            id = escolha_temporario-1; // ajuste para voltar ao item 0 e contar
                            break;
                        }else{
                            System.out.println("Não há itens utilizáveis!");
                            jogadorAtual.turno_extra = true;
                            continue;
                        }
                        
                    default:
                        System.out.println("Opção inválida! Escolha uma opção de 1 a 5");
                        jogadorAtual.turno_extra = true;
                        continue;
                }

                jogadorAtual.aplicarEstrategia(oponente, valor, id);

            } catch (IndexOutOfBoundsException e) {
                System.out.println("Opção inválida! Escolha um id da lista.");
                jogadorAtual.turno_extra = true;
            } catch (InputMismatchException e) {
                System.out.println("Valor inválido! Digite apenas números.");
                tec.nextLine();
                jogadorAtual.turno_extra = true;
            }

        } while (jogadorAtual.turno_extra && oponente.getHP() > 0 && jogadorAtual.getHP() > 0);
        oponente.atordoado = false;
    }

    @Override
    public boolean jogoAcabou() {
        if (jogador1.getHP() <= 0) {
            System.out.println("=== FIM DE JOGO ===");
            System.out.println(jogador2.nome + " venceu por nocaute!");
            musicaMenu.parar();
            MusicPlayer musicaVitoria = new MusicPlayer();
            musicaVitoria.tocarUmaVez("sounds/vitoria.wav");
            return true;
        } else if (jogador2.getHP() <= 0) {
            System.out.println("=== FIM DE JOGO ===");
            System.out.println(jogador1.nome + " venceu por nocaute!");
            musicaMenu.parar();
            MusicPlayer musicaVitoria = new MusicPlayer();
            musicaVitoria.tocarUmaVez("sounds/vitoria.wav");
            return true;
        }
        return false;
    }
}
