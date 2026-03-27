package br.com.meujogo;

import java.util.Random;

public class LutaDeDados {
    private int jogador1Vida;
    private int jogador2Vida;
    private Random dado;

    public LutaDeDados(int vidaInicial){
        this.jogador1Vida = vidaInicial;
        this.jogador2Vida = vidaInicial;
        this.dado = new Random();
    }

    private int lancarDados(){
        return dado.nextInt(6) + 1;
    }

    public String turno(int danoBase1, int danoBase2){
        int bonus1 = lancarDados();
        int bonus2 = lancarDados();

        int danoTotal1 = danoBase1 + bonus1;
        int danoTotal2 = danoBase2 + bonus2;

        this.jogador2Vida -= danoTotal1;
        this.jogador1Vida -= danoTotal2;

        return "Jogador 1 causou " + danoTotal1 + " de dano. Jogador 2 causou " + danoTotal2 + " de dano.";
    }

    public String verificarVencedor(){
        if (jogador1Vida <= 0 && jogador2Vida <= 0){
            return "Empate!";
        }
        else if (jogador1Vida <= 0 && jogador2Vida > 0){
        return "Jogador 2 vence!";
        }
        else if (jogador2Vida <= 0 && jogador1Vida > 0){
        return "Jogador 1 vence!";
        }
        else{
            return "O jogo continua.";
        }
    }
    public int getVidaJogador1() { return jogador1Vida; }
    public int getVidaJogador2() { return jogador2Vida; }

}
