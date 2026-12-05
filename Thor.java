final class Thor extends Jogador{
    public boolean sobrecarga = false;
    public int contador = 0;
    public Thor(){
        super("Thor", 500, 70, 10, 1, "Fogo");
        this.ataques.add(new Habilidade("Golpe básico", 20, "Físico",0, 0));
        this.ataques.add(new Habilidade("Ziodyne", 60, "Trovão", 0, 7));
        this.ataques.add(new Habilidade("Martelada Gigante", 120, "Físico",(int) (HP*0.4), 0));
        this.ataques.add(new Habilidade("Maziodyne", 100, "Trovão", 0, 20));
        
        this.inventario.add(new Itens_inventario("Poção de Cura", 5, 50, 0));
        this.inventario.add(new Itens_inventario("Poção de Recuperar PE", 4, 0, 10));

    }

    @Override 
    public void descricao(){
        System.out.println("==== "+ this.nome +" ====\n");
        System.out.println("O grande deus nórdico do trovão, empunhando seu martelo Mjolnir, está pronto para te ajudar em grandes batalhas. Ele possui alto poder físico e tem a habilidade elemental do trovão, mas tem uma agilidade 'normal' fraqueza contra ataque de fogo e gelo. ");
        caracteristicas();
    }
    @Override 
    public void mudanca(){
        this.sobrecarga = true;
        System.out.println("Sobrecarga Ativada!");
    }

    @Override 
    public void aplicarEstrategia(Jogador oponente, int valor, int id) {
        Habilidade atacar = null;
        int reiniciar_dano = 0;
        boolean sobrecarga_usada = false;

        // Antes de atacar: se a sobrecarga já estava pronta, vai buffar o golpe escolhido
        if (valor == 2 && id >= 0 && id < this.ataques.size()) {
            atacar = this.ataques.get(id);
            if (this.sobrecarga && atacar.getElemento().equals("Trovão") && this.PE >= atacar.getGasta_PE() && !oponente.Esquivar(this)) {
                reiniciar_dano = atacar.getDano();
                atacar.dano = (int) (atacar.dano * 1.3);
                sobrecarga_usada = true;
                this.sobrecarga = false;
                System.out.println("OVERCHARGE! O dano de " + atacar.getNome() + " aumentou em 30%!(" + atacar.dano +" de dano)");
            }
        }

        int hp_oponente_antes = oponente.getHP();
        super.aplicarEstrategia(oponente, valor, id); // Executa o golpe com o dano buffado ou não

        // Restaura o dano do mesmo ataque que foi buffado
        if (sobrecarga_usada) {
            atacar.dano = reiniciar_dano;
        }

        // DEPOIS de atacar: só conta carga se era Trovão e o inimigo realmente tomou dano
        if (atacar != null && atacar.getElemento().equals("Trovão") && oponente.getHP() < hp_oponente_antes && !sobrecarga_usada) {
            contador++;
            if (contador == 2) {
                mudanca(); // Prepara a sobrecarga para o PRÓXIMO ataque
                contador = 0; // zera o contador
            }
        }
    }

}