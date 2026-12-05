final class Melquisedeque extends Jogador{
    public boolean escudo = false;
    public Melquisedeque(){
        super("Melquisedeque", 400, 75, 15, 1, "Trevas");
        this.ataques.add(new Habilidade("Golpe básico", 10, "Físico",0, 0));
        this.ataques.add(new Habilidade("Luz divina", 45, "Luz", 0, 7));
        this.ataques.add(new Habilidade("Mão de Deus", 80, "Físico",50, 0));
        this.ataques.add(new Habilidade("Luz mitológica", 180, "Luz", 0, 30));
        
        this.inventario.add(new Itens_inventario("Poção de Cura", 3, 50, 0));
        this.inventario.add(new Itens_inventario("Poção de Recuperar PE", 7, 0, 10));

    }

    @Override 
    public void descricao(){
        System.out.println("==== "+ this.nome +" ====\n");
        System.out.println("O antigo Rei de Salém e sacerdote supremo citado nas tradições bíblicas, retratado como um guerreiro sábio de aura celestial justo. Possui atributos equilibrados e domínio sobre habilidades de Luz suporte, tendo fraqueza contra ataques de Trevas. ");
        caracteristicas();
    }

    // Muda a regra de defesa
    @Override 
    public void mudanca(){
        this.escudo = true;
        this.defender = false;
        System.out.println("Égide de Salém Ativada! \n(50% a menos de dano e 30% refletem no inimigo)");
    }

    @Override 
    public void defesa() {
        mudanca();
    }

    @Override 
    public void receberDano(int dano, Jogador oponente){
        if (this.escudo == true) {
            int dano_sofrido = (int) (dano * 0.5); // defender 50% do ataque
            int reflexao = (int) (dano * 0.3); // refletir 30%
            setHP(this.getHP() - dano_sofrido); 
            oponente.setHP(oponente.getHP() - reflexao); 
            System.out.println("\nPassiva 'Égide de Salém' ativada!\nDefende 50% do ataque (sofreu "+ dano_sofrido +" de dano) e reflete 30% (refletiu "+ reflexao +" de dano)");
            System.out.println(this.nome+ " perdeu " + dano_sofrido + " de vida " + " e refletiu " + reflexao + " de dano ao inimigo!");
            this.escudo = false;
            this.turno_extra = false; // Não vai ter turno extra!
            oponente.atordoado = false;

        }else{
            super.receberDano(dano,oponente);
        }
    }

    @Override 
    public void aplicarEstrategia(Jogador oponente,int valor, int id) {
        if (valor != 4) {
            this.escudo = false;
        }
        // int pe_antigo = getPE();
        int hp_antigo_op = oponente.getHP();

        super.aplicarEstrategia(oponente, valor, id);
        
        // recupera 5 PE se realmente atacou 
        if(valor >= 1 && valor <= 3 && oponente.getHP() < hp_antigo_op){
            setPE(this.getPE() + 5);
            // Recupera PE a cada ataque
            System.out.println(this.nome + " +5PE");
        }
    }
}
