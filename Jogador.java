import java.util.*;
public abstract class Jogador{
    protected String nome;
    protected int HP; //pontos de vida
    protected int PE; // pontos de energia
    protected ArrayList<Habilidade> ataques = new ArrayList<>();
    protected ArrayList<Itens_inventario> inventario = new ArrayList<>();
    protected int agilidade;
    protected int idPersonagem;
    protected String fraqueza;
    protected boolean defender = false; //defesa desativada

    Random random = new Random();

    // Não tem como colocar ArrayList como parâmetro
    public Jogador(String nome, int HP, int PE, int agilidade, int idPersonagem, String fraqueza){
        this.nome = nome;
        setHP(HP);
        this.PE = PE;
        this.ataques = new ArrayList<>();
        this.inventario = new ArrayList<>();
        setAgilidade(agilidade);
        this.idPersonagem = idPersonagem;
        this.fraqueza = fraqueza;
    }

    // Resolver o bug da passiva do Melquisedeque
    public void receberDano(int dano, Jogador oponente){
        HP -= dano;
    }


    public void receberDano(int dano){
        HP -= dano;
    }

    public void defesa(){
        this.defender = true;
        System.out.println("Defesa ativada!");
    }

    public void setHP(int HP){
        if (HP >= 0) {
            this.HP = HP;
        }else{
            throw new IllegalArgumentException("HP abaixo de 0!");
        }
    }

    public int getHP() {
        return HP;
    }

    public int getPE() {
        return PE;
    }

    public void setPE(int PE) {
        if(PE >= 0){
            this.PE = PE;
        }else{
            throw new IllegalArgumentException("PE abaixo de 0!");
        }
    }

    public void setAgilidade(int agilidade){
        if (agilidade >= 1 && agilidade <=100) {
            this.agilidade = agilidade;
        }
    }   

    public int getAgilidade(){
        return agilidade;
    }

    public void setPersonagem(int idPersonagem){
        this.idPersonagem = idPersonagem;
    }

    public void pensarEstrategia(){
        Habilidade ataque_base = ataques.get(0);

        System.out.println("Escolha a estratégia");
        System.out.println("Digite\n1 - Ataque básico " + ataque_base.getDano()+ " de dano");
        System.out.println("2 - Ataques Elementais");
        System.out.println("3 - Ataques Físicos Especiais");
        System.out.println("4 - Defender");
        System.out.println("5 - Abrir Inventário");
    }

    public boolean turno_extra;

    public void aplicarEstrategia(Jogador oponente,int valor, int id){
        this.turno_extra = false;

        if((valor >= 1 && valor <= 3) && oponente.Esquivar(this) == true){
            System.out.println(oponente.nome + " Esquiva!");
            return;
        } 

        Habilidade atacar = this.ataques.get(id);
        switch (valor) {
            case 0:
                break;
            // Ataque básico
            case 1:
                if(atacar.getElemento().equals("Físico") && atacar.getGasta_HP() == 0){
                    if(oponente.defender == true){
                        // int dano_reduzido = (int) (atacar.getDano() + (0.3*atacar.getDano()));
                        int dano_reduzido = (int) (atacar.getDano() - (0.3*atacar.getDano()));
                        // oponente.HP -= dano_reduzido;    
                        receberDano(dano_reduzido);
                        System.out.println("\nATAQUE! "+ atacar.getNome()+"\n");
                        System.out.println("DEFESA! \n"+ oponente.nome+" perdeu "+ dano_reduzido +"HP");    
                    }
                    else{
                        oponente.HP -= atacar.getDano();
                        System.out.println("\nATAQUE! "+ atacar.getNome()+"\n");
                        System.out.println(oponente.nome+" perdeu "+ atacar.getDano() +"HP");    
                    }
                    
                    // Se o golpe é igual a fraqueza do adversário, terá turno extra
                    if(atacar.getElemento().equals(oponente.fraqueza)){
                        this.turno_extra = true;
                        System.out.println("\nATAQUE! "+ atacar.getNome() +"\n");
                        System.out.println("FRAQUEZA! Inimigo atordoado!");
                    }
                }
                break;

            // Ataques elementais
            case 2:
                if(!atacar.getElemento().equals("Físico") && atacar.getGasta_PE() > 0){
                    if(oponente.defender == true){
                        // oponente.HP -= (int) (0.3*atacar.getDano());      
                        // int dano_reduzido = (int) (atacar.getDano() + (0.3*atacar.getDano()));
                        int dano_reduzido = (int) (atacar.getDano() - (0.3*atacar.getDano()));
                        // oponente.HP -= dano_reduzido;  
                        receberDano(dano_reduzido);
                        this.PE -= atacar.getGasta_PE();  
                        System.out.println("\nATAQUE! "+ atacar.getNome()+"\n");
                        System.out.println("DEFESA! \n"+ oponente.nome+" perdeu "+ dano_reduzido +"HP"); 
                    }
                    else{
                        oponente.HP -= atacar.getDano(); 
                        this.PE -= atacar.getGasta_PE(); 
                        System.out.println("\nATAQUE! "+ atacar.getNome()+"\n");
                        System.out.println(oponente.nome+" perdeu "+ atacar.getDano() +"HP");
                    }

                    // Se o golpe é igual a fraqueza do adversário, terá turno extra
                    if(atacar.getElemento().equals(oponente.fraqueza)){
                        this.turno_extra = true;
                        System.out.println("\nATAQUE! "+ atacar.getNome() +"\n");
                        System.out.println("FRAQUEZA! Inimigo atordoado!");
                    }
                }
                break;

            // Ataques físicos especiais
            case 3:
                if(atacar.getElemento().equals("Físico") && atacar.getGasta_HP() > 0){
                    if(oponente.defender == true){
                        // oponente.HP -= (int) (0.3*atacar.getDano()); 
                        // int dano_reduzido = (int) (atacar.getDano() + (0.3*atacar.getDano()));
                        int dano_reduzido = (int) (atacar.getDano() - (0.3*atacar.getDano()));
                        // oponente.HP -= dano_reduzido;    
                        receberDano(dano_reduzido);
                        this.HP -= atacar.getGasta_HP();
                        System.out.println("\nATAQUE! "+ atacar.getNome()+"\n");
                        System.out.println("DEFESA! \n"+ oponente.nome+" perdeu "+ dano_reduzido +"HP");  
                    }
                    else{
                        oponente.HP -= atacar.getDano(); 
                        this.HP -= atacar.getGasta_HP(); 
                        System.out.println("\nATAQUE! "+ atacar.getNome()+"\n");
                        System.out.println(oponente.nome+" perdeu "+ atacar.getDano() +"HP");
                    }
                    // Se o golpe é igual a fraqueza do adversário, terá turno extra
                    if(atacar.getElemento().equals(oponente.fraqueza)){
                        this.turno_extra = true;
                        // System.out.println("\nATAQUE! "+ atacar.getNome() +"\n");
                        System.out.println("FRAQUEZA! Inimigo atordoado!");
                    }
                }
                break;

            // Defender
            case 4:
                this.defesa();
                break;
                
            // Inventário
            case 5:
                if (inventario.isEmpty()) {
                    System.out.println("Não há itens utilizáveis!");
                    break;
                }

                Itens_inventario usado = this.inventario.get(id);
                HP += usado.getRecuperar_hp();
                PE += usado.getRecuperar_pe();
                usado.reduzirQtd();
                

                if(usado.getQuantidade() <= 0){
                    this.inventario.remove(id);
                    System.out.println(usado.getNome()+" acabou!");
                }
                break;
            
        }
    }

    public void status(){
        System.out.println("===============");
        System.out.println(nome);
        System.out.println(getHP() + " de HP");
        System.out.println(PE + " de PE");
        if(!inventario.isEmpty()){
            System.out.println("Itens:");
            for (Itens_inventario item : this.inventario) {
                System.out.print(item.nome + " x"+item.getQuantidade());
                if(item.recuperar_hp > 0){
                    System.out.print(" (Recupera " + item.getRecuperar_hp() + " pts de HP)\n");
                }
                else if(item.recuperar_pe > 0){
                    System.out.print(" (Recupera " + item.getRecuperar_pe() + " pts de PE)\n");
                }
            }
        }else{
            System.out.println("Nenhum item");
        }
        System.out.println("===============\n");
    }

    // Esquivar(%) = Chance Base(10%) + (agilidade defensor)
    public boolean Esquivar(Jogador oponente){
        int agilidade_defensor = getAgilidade();
        int chance_de_esquivar = 10 + agilidade_defensor;
        if(chance_de_esquivar < 10){
            chance_de_esquivar = 10;
        }
        else if(chance_de_esquivar > 50){
            chance_de_esquivar = 50;
        }
        int dado = random.nextInt(1, 101); // Pega um número entre 1 e 100
        return dado <= chance_de_esquivar; // Se for true, esquivou, se for false, levou um golpe
    }

    public abstract void mudanca(); // mudar as regras de acordo com o personagem
    public abstract void descricao(); // História do personagem

    protected void caracteristicas(){
        System.out.println("Fraqueza: " + this.fraqueza);
        System.out.println();
        System.out.println("===== Habilidades =====");
        
        System.out.println("Ataques Elementais: ");
        for(Habilidade golpes : ataques){
            if(!golpes.getElemento().equals("Físico")){
                System.out.println(golpes.getNome() + " " +golpes.getDano() +" de dano    " + golpes.getElemento() +" "+golpes.getGasta_PE() + "PE");
            }
        }

        System.out.println("\nAtaques Físicos Especiais: ");
        for (Habilidade golpes : ataques) {
            if(golpes.getElemento().equals("Físico")){
                System.out.println(golpes.getNome() +" "+ golpes.getDano() +" de dano    " + golpes.getElemento() +" "+ golpes.getGasta_HP()+"HP");
            }
        }
        System.out.println("=============");
        System.out.println("\nInventário: ");
        if(!inventario.isEmpty()){
            System.out.println("Itens:");
            for (Itens_inventario item : this.inventario) {
                System.out.print(item.nome + " x"+item.getQuantidade());
                if(item.recuperar_hp > 0){
                    System.out.print(" (Recupera " + item.getRecuperar_hp() + " pts de HP)\n");
                }
                else if(item.recuperar_pe > 0){
                    System.out.print(" (Recupera " + item.getRecuperar_pe() + " pts de PE)\n");
                }
            }
        }else{
            System.out.println("Nenhum item");
        }
    }

    
    
}