package org.example;

public class Jogo {
    private String fase;
    private int pontuacao;

    public void setFase(String fase) {
        this.fase = fase;
    }

    public void setPontuacao(int pontuacao) {
        this.pontuacao = pontuacao;
    }

    public String getFase() {
        return fase;
    }

    public int getPontuacao() {
        return pontuacao;
    }

    public SaveGame salvar() {
        return new SaveGame(this.fase, this.pontuacao);
    }

    public void restaurar(SaveGame save) {
        this.fase = save.getFase();
        this.pontuacao = save.getPontuacao();
    }
}