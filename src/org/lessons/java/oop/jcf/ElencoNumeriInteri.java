package org.lessons.java.oop.jcf;

public class ElencoNumeriInteri {

    private int[] elencoNumeri;
    private int indiceNumeroCorrente;

    public ElencoNumeriInteri(int[] elencoNumeri) {

        this.elencoNumeri = elencoNumeri;
        this.indiceNumeroCorrente = 0;
    }

    public ElencoNumeriInteri() {
        this.elencoNumeri = new int[0];
        this.indiceNumeroCorrente = 0;
    }

    public void addElemento(int numero) {
        int[] nuovoArray = new int[elencoNumeri.length + 1];

        for (int i = 0; i < elencoNumeri.length; i++) {
            nuovoArray[i] = elencoNumeri[i];
        }

        nuovoArray[elencoNumeri.length] = numero;

        elencoNumeri = nuovoArray;
    }

    public boolean hasAncoraElementi() {
        return indiceNumeroCorrente < elencoNumeri.length;
    }

    public int getElementoSuccessivo() {
        return elencoNumeri[indiceNumeroCorrente++];
    }

}
