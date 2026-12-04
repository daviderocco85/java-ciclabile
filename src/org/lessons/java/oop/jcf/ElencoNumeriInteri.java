package org.lessons.java.oop.jcf;

public class ElencoNumeriInteri {

    private int[] elencoNumeri;
    private int indiceNumeroCorrente;

    public ElencoNumeriInteri(int[] elencoNumeri) {

        this.elencoNumeri = elencoNumeri;
        this.indiceNumeroCorrente = 0;
    }

    public boolean hasAncoraElementi() {
        return indiceNumeroCorrente < elencoNumeri.length;
    }

    public int getElementoSuccessivo() {
        return elencoNumeri[indiceNumeroCorrente++];
    }

}
