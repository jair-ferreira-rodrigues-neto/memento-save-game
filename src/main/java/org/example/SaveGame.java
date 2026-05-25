package org.example;

public class SaveGame {
    private final String fase;
    private final int pontuacao;

    public SaveGame(String fase, int pontuacao) {
        this.fase = fase;
        this.pontuacao = pontuacao;
    }

    public String getFase() {
        return fase;
    }

    public int getPontuacao() {
        return pontuacao;
    }
}