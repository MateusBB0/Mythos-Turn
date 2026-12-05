

final class Loki extends Jogador{
    public Loki(){
        super("Loki", 300, 60, 25, 1, "Luz");
        this.ataques.add(new Habilidade("Golpe básico", 8, "Físico",0, 0));
        this.ataques.add(new Habilidade("Neblina escura", 65, "Trevas", 0, 5));
        this.ataques.add(new Habilidade("Lâmina fugaz", 70, "Físico",30, 0));
        this.ataques.add(new Habilidade("Arma de fogo", 80, "Fogo", 0, 20));
        
        this.inventario.add(new Itens_inventario("Poção de Cura", 10, 50, 0));
        this.inventario.add(new Itens_inventario("Poção de Recuperar PE", 10, 0, 10));

    }

    @Override 
    public void descricao(){
        System.out.println("==== "+ this.nome +" ====\n");
        System.out.println("O astuto deus nórdico da trapaça e das ilusões. Tem baixa resistência física, mas altíssima Agilidade e domínio sobre ataques de Trevas e Fogo, possuindo fraqueza contra as habilidades de Luz.");
        caracteristicas();
    }

    // Muda a regra de esquiva
    @Override 
    public void mudanca(){
        System.out.println("Passo Trapaceiro Ativada!\n(Aumenta a probabilidade de esquivar e, quando desvia, drena 15HP do inimigo)");
    }

    @Override
    // Mudança em esquivar: Loki terá um bônus de 15%!
    public boolean Esquivar(Jogador oponente) {

        if (this.atordoado) {
            System.out.println("\n"+this.nome + " está atordoado e não consegue esquivar!");
            return false;
        }

        int agilidade_defensor = getAgilidade();
        int chance_de_esquivar = 10 + agilidade_defensor + 15;
        if(chance_de_esquivar < 10){
            chance_de_esquivar = 10;
        }
        else if(chance_de_esquivar > 60){
            chance_de_esquivar = 60;
        }
        int dado = random.nextInt(1, 101);

        boolean esquivou = dado <= chance_de_esquivar;
        if (esquivou) {
            mudanca();
            // Passiva: drenar 15 HP do oponente
            oponente.setHP(oponente.getHP() - 15);
            this.HP += 15;
            System.out.println("Drenou 15HP do inimigo");
        }
        return esquivou;
    }
    
}