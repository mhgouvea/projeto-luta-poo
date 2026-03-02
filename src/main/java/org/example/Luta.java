package org.example;
import java.util.Random;

public class Luta {
    Random vencedor = new Random();

    private Lutador desafiado;
    private Lutador desafiante;
    private int rounds;
    private boolean aprovada;

    public void setDesafiado(Lutador dd) {
        this.desafiado = dd;
    }
    public String getDesafiado(){
        return this.desafiado.toString();
    }
    public void setDesafiante(Lutador desafiante){
        this.desafiante = desafiante;
    }
    public String getDesafiante(){
        return this.desafiante.toString();
    }
    public void setRounds(int rounds){
        this.rounds = rounds;
    }
    public int getRounds(){
        return this.rounds;
    }
    public void setAprovada(boolean aprovada){
        this.aprovada = aprovada;
    }
    public boolean getAprovada(){
        return this.aprovada;
    }


    public void marcarLuta(Lutador l1, Lutador l2){
        if(l1.getCategoria() == l2.getCategoria() && l1 != l2){
            System.out.println("Luta marcada entre: " + this.desafiado.getNome() + "e" + this.desafiante.getNome());
            this.desafiado = l1;
            this.desafiante = l2;
        }else{
            this.aprovada = false;
            this.desafiante = null;
            this.desafiado = null;
        }

    }

    public void lutar(){
        if(this.aprovada){
            desafiado.apresentar();
            desafiante.apresentar();
            int vencedor = this.vencedor.nextInt(2);

            switch (vencedor) {
                case 0:
                    System.out.println("Empate");
                    desafiado.empatarLuta();
                    desafiante.empatarLuta();
                    break;

                case 1:
                    System.out.println("Desafiado venceu");
                    desafiado.ganharLuta();
                    desafiante.perderLuta();
                    break;

                case 2:
                    System.out.println("Desafiante venceu");
                    desafiante.ganharLuta();
                    desafiado.perderLuta();
                    break;
            }

        }else{
            System.out.println("Lamentamos, mas a luta não pode acontecer.");
        }


    }
}
