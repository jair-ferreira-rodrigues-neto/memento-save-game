package org.example;

import java.util.Stack;

public class GerenciadorDeSaves {
    private Stack<SaveGame> historicoDeSaves = new Stack<>();

    public void adicionarSave(SaveGame save) {
        historicoDeSaves.push(save);
    }

    public SaveGame obterUltimoSave() {
        if (!historicoDeSaves.isEmpty()) {
            return historicoDeSaves.pop();
        }
        return null;
    }
}