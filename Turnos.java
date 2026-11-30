import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Turnos implements Jogo{
    private ArrayList<Jogador> jogadores;
    public Scanner tec;
    public Jogador jogador1;
    public Jogador jogador2;

    public void setJogadores(ArrayList<Jogador> jogadores) {
        if(jogadores != null){
            this.jogadores = jogadores;
            
        }
    }

    public Turnos(){
        this.jogadores = new ArrayList<>();
        this.tec = new Scanner(System.in);
    }

    public boolean MudarPersonagem(int valor){
        try {
            System.out.println("Tem certeza da sua escolha? Digite 0 para não ou 1 para sim");
            int op2 = tec.nextInt();
            if(op2 == 1){
                return true;
            }
            else if(op2 == 0){
                return false;
            }
        } catch (InputMismatchException e) {
            System.out.println("Erro, escreva somente números!");
            // tec.nextInt();
        } 
        return false;
    }
    
    @Override 
    public ArrayList<Jogador> iniciarJogo(){
        System.out.println("BEM VINDO AO MYTHOS TURN!");
        System.out.println("\nJogador 1, escolha seu personagem:");
        this.jogadores = new ArrayList<>();
        this.jogador1 = null;
        this.jogador2 = null;

        System.out.println("Digite 1: Thor");
        System.out.println("Digite 2: Melquisedeque");    
        System.out.println("Digite 3: Loki");
        System.out.println("Digite 0: Fechar jogo");


        while (jogador1 == null){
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
            }
        }
        System.out.println("\nJogador 2, escolha seu personagem:");

        System.out.println("Digite 1: Thor");
        System.out.println("Digite 2: Melquisedeque");    
        System.out.println("Digite 3: Loki");
        System.out.println("Digite 0: Voltar");
        while (jogador2 == null) {
        
            int opcao2 = tec.nextInt();
            switch (opcao2) {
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
            }
        }
        this.jogadores.add(jogador1);
        this.jogadores.add(jogador2);

        return this.jogadores;

    }

    @Override 
    public void jogarTurno(Jogador jogador1, Jogador oponente){
        // Usei a lógica do Gemini para testes
    
    try {
        do {
            jogador1.defender = false; // Reseta a defesa da rodada anterior
            System.out.println("\nVez de " + jogador1.nome + ":");
            
            jogador1.pensarEstrategia();
            int valor = tec.nextInt();
            int id = 0;

            // Se for ataque (1 a 3), mostra as habilidades para escolher o índice
            if (valor >= 1 && valor <= 3) {
                System.out.println("Escolha o número da habilidade:");
                for (int i = 0; i < jogador1.ataques.size(); i++) {
                    System.out.println(i + " - " + jogador1.ataques.get(i).getNome());
                }
                id = tec.nextInt();
            } 
            // Se for inventário (5), mostra os itens
            else if (valor == 5) {
                System.out.println("Escolha o número do item:");
                for (int i = 0; i < jogador1.inventario.size(); i++) {
                    System.out.println(i + " - " + jogador1.inventario.get(i).getNome() + " (x" + jogador1.inventario.get(i).getQuantidade() + ")");
                }
                id = tec.nextInt();
            }

            jogador1.aplicarEstrategia(oponente, valor, id);

        } while (jogador1.turno_extra && oponente.getHP() > 0); 
    } catch (IndexOutOfBoundsException e) {
            System.out.println("Valor inválido");
        }   
    }

    @Override 
    public boolean jogoAcabou(){
            if (jogador1.getHP() <= 0) {
                System.out.println("=== FIM DE JOGO ===");
                System.out.println(jogador2.nome + " venceu por nocaute!");
                return true;
            } else if (jogador2.getHP() <= 0) {
                System.out.println("=== FIM DE JOGO ===");
                System.out.println(jogador1.nome + " venceu por nocaute!");
                return true;
            } else {
                // if (jogador1.getHP() > jogador2.getHP()) {
                //     System.out.println("Limite de turnos atingido! " + jogador1.nome + " venceu com mais HP!");
                // } else if (jogador2.getHP() > jogador1.getHP()) {
                //     System.out.println("Limite de turnos atingido! " + jogador2.nome + " venceu com mais HP!");
                //     return true;
                // } else {
                //     System.out.println("Empate!");
                //     return true;
                // }
            return false;
            }
    }


}



    
