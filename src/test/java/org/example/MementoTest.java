package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MementoTest {

    @Test
    public void testSalvarERestaurarJogo() {
        Jogo jogo = new Jogo();
        GerenciadorDeSaves gerenciador = new GerenciadorDeSaves();

        jogo.setFase("Fase 1 - Floresta");
        jogo.setPontuacao(100);
        gerenciador.adicionarSave(jogo.salvar());

        jogo.setFase("Fase 2 - Caverna");
        jogo.setPontuacao(250);
        gerenciador.adicionarSave(jogo.salvar());

        jogo.setFase("Fase 3 - Chefe (Game Over)");
        jogo.setPontuacao(0);

        jogo.restaurar(gerenciador.obterUltimoSave());

        assertEquals("Fase 2 - Caverna", jogo.getFase());
        assertEquals(250, jogo.getPontuacao());

        jogo.restaurar(gerenciador.obterUltimoSave());

        assertEquals("Fase 1 - Floresta", jogo.getFase());
        assertEquals(100, jogo.getPontuacao());
    }
}