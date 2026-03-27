package br.com.meujogo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LutaDadosTest {
    private LutaDeDados jogo;

    @BeforeEach
    void setUp(){
        jogo = new LutaDeDados(100);
    }

    @Test
    void testInicializacao(){
        assertEquals(100, jogo.getVidaJogador1());
        assertEquals(100, jogo.getVidaJogador2());
    }

    @Test
    void testDanoNoTurno(){
        jogo.turno(10, 10);
        assertTrue(jogo.getVidaJogador1() < 100);
        assertTrue(jogo.getVidaJogador2() < 100);
    }

    @Test
    void testVitoriaJogador1(){
        jogo.turno(100, 0);
        assertEquals("Jogador 1 vence!", jogo.verificarVencedor());
    }

    @Test
    void testVitoriaJogador2(){
        jogo.turno(100, 0);
        assertEquals("Jogador 2 vence!", jogo.verificarVencedor());
    }

    @Test
    void testEmpate(){
        jogo.turno(100, 100);
        assertEquals("O jogo empatou!", jogo.verificarVencedor());
    }

    @Test
    void testJogoEmAndamento(){
        jogo.turno(5, 5);
        assertEquals("O jogo continua.", jogo.verificarVencedor());
    }

}
