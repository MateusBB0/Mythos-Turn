import java.util.ArrayList;
<<<<<<< HEAD
import java.util.InputMismatchException;
import java.util.Scanner;
// Bugs: Há ataques que não dão dano, nomes que não aparecem, passivas bugadas
public class Turnos implements Jogo {
=======

public class Turnos implements Jogo
{
>>>>>>> fe61da29a2a757c364140d54779c0c5ffdd5e4c2
    private ArrayList<Jogador> jogadores;
    public Scanner tec;
    public Jogador jogador1;
    public Jogador jogador2;

<<<<<<< HEAD
    public void setJogadores(ArrayList<Jogador> jogadores) {
        if (jogadores != null) {
            this.jogadores = jogadores;
        }
    }

    public Turnos() {
=======
    public Turnos()
    {
>>>>>>> fe61da29a2a757c364140d54779c0c5ffdd5e4c2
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

<<<<<<< HEAD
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
                            System.out.println("Saindo do jogo.");
                            return null;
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
                            if(jogador1.nome.equals("Melquisedeque")){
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
=======
        while (jogador1 == null)
        {
            
            int opcao1 = tec.nextInt();
            switch (opcao1) {
                case 1:
                    jogador1 = new Thor();
                    break;
                case 2:
                    jogador1 = new Melquisedeque();
                    break;
                case 3:
                    jogador1 = new Loki();
                    break;
                case 0:
                    return null;
                default:
                    System.out.println("Nenhum personagem foi escolhido! tente novamente!");
                    break;
        
>>>>>>> fe61da29a2a757c364140d54779c0c5ffdd5e4c2
        }
            while (jogador2 == null) 
            {
            
                int opcao2 = tec.nextInt();
                switch (opcao2) 
                {
                    case 1:
                        jogador2 = new Thor();
                        break;
                    case 2:
                        jogador2 = new Melquisedeque();
                        break;
                    case 3:
                        jogador2 = new Loki();
                        break;
                    case 0:
                        return null;
                    default:
                        System.out.println("Nenhum personagem foi escolhido! tente novamente!");
                        break;

<<<<<<< HEAD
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
                        // int a = 0;
                        for (int i = 0; i < jogadorAtual.ataques.size(); i++) {
                            
                            if(!jogadorAtual.ataques.get(i).getElemento().equals("Físico")){
                                String nome = jogadorAtual.ataques.get(i).getNome();
                                System.out.println(i + " - " + nome + " (Gasta "+ jogadorAtual.ataques.get(i).getGasta_PE() +"PE)");
                            }
                        }
                        id = tec.nextInt();
                        break;
                    case 3:
                        System.out.println("Escolha o número do ataque físico especial:");
                        // int b = 0;
                        for (int i = 0; i < jogadorAtual.ataques.size(); i++) {
                            if(jogadorAtual.ataques.get(i).getElemento().equals("Físico")){
                                String nome = jogadorAtual.ataques.get(i).getNome();
                                System.out.println(i+ " - " + nome + " (Gasta "+ jogadorAtual.ataques.get(i).getGasta_HP() +"HP)");
                            }
                        }
                        id = tec.nextInt();
                        break;
                    case 4:
                        // Defender
                        break;
                    case 5:
                        System.out.println("Escolha o número do item:");
                        for (int i = 0; i < jogadorAtual.inventario.size(); i++) {
                            System.out.println(i + " - " + jogadorAtual.inventario.get(i).getNome()
                                    + " (x" + jogadorAtual.inventario.get(i).getQuantidade() + ")");
                        }
                        System.out.println("0 - Voltar");
                        id = tec.nextInt();
                        break;
                    default:
                        System.out.println("Opção inválida! Escolha uma opção de 1 a 5");
                        jogadorAtual.turno_extra = true;
                        continue; // pula o Aplicar estratégia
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

        } while (jogadorAtual.turno_extra && oponente.getHP() > 0);
    }

    @Override
    public boolean jogoAcabou() {
        if (jogador1.getHP() <= 0) {
            System.out.println("=== FIM DE JOGO ===");
            System.out.println(jogador2.nome + " venceu por nocaute!");
            return true;
        } else if (jogador2.getHP() <= 0) {
            System.out.println("=== FIM DE JOGO ===");
            System.out.println(jogador1.nome + " venceu por nocaute!");
            return true;
        }
        return false;
    }
}
=======
                }
            }
    }
    public void jogarTurno(Jogador jogador){

        
    }
    public boolean jogoAcabou()
    {
            System.out.println("=== FIM DE JOGO ===");
            if (jogador1.getHP() <= 0) {
                System.out.println(jogador2.nome + " venceu por nocaute!");
                return true;
            } else if (jogador2.getHP() <= 0) {
                System.out.println(jogador1.nome + " venceu por nocaute!");
                return true;
            } else {
                if (jogador1.getHP() > jogador2.getHP()) {
                    System.out.println("Limite de turnos atingido! " + jogador1.nome + " venceu com mais HP!");
                } else if (jogador2.getHP() > jogador1.getHP()) {
                    System.out.println("Limite de turnos atingido! " + jogador2.nome + " venceu com mais HP!");
                    return true;
                } else {
                    System.out.println("Empate!");
                    return true;
                }
            return false;

    }




        return jogadores;
}
        


    
>>>>>>> fe61da29a2a757c364140d54779c0c5ffdd5e4c2
