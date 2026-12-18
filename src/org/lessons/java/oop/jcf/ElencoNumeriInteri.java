package org.lessons.java.oop.jcf;

public class ElencoNumeriInteri {

    private int[] elencoNumeri;
    private int indiceNumeroCorrente;
    private final boolean modificabile;

    public ElencoNumeriInteri(int[] elencoNumeri) {

        this.elencoNumeri = elencoNumeri;
        this.indiceNumeroCorrente = 0;
        this.modificabile = false;
    }

    public ElencoNumeriInteri() {

        this.elencoNumeri = new int[0];
        this.indiceNumeroCorrente = 0;
        this.modificabile = true;
    }

    public boolean hasAncoraElementi() {
        return this.indiceNumeroCorrente < this.elencoNumeri.length;
    }

    public int getElementoSuccessivo() {

        if (!hasAncoraElementi()) {
            throw new IllegalStateException("Non ci sono più elementi da estrarre!");
        }
        return this.elencoNumeri[this.indiceNumeroCorrente++];
    }

    public void addElemento(int aggiungiNumero) {

        if (!this.modificabile) {
            System.out.println("Non è possibile aggiungere elementi a questo elenco!");
            return;
        }

        int[] nuovoElenco = new int[this.elencoNumeri.length + 1];

        for (int i = 0; i < this.elencoNumeri.length; i++) {
            nuovoElenco[i] = this.elencoNumeri[i];
        }

        nuovoElenco[this.elencoNumeri.length] = aggiungiNumero;

        this.elencoNumeri = nuovoElenco;
    }

}
