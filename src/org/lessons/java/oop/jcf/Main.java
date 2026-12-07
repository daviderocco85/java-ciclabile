package org.lessons.java.oop.jcf;

public class Main {

    public static void main(String[] args) {

        // Con Costruttore che prende come parametro un array di interi

        System.out.println("--Versione senza bonus--");

        int[] numeri = { 10, 20, 30, 40, 50 };

        ElencoNumeriInteri elencoNumeri1 = new ElencoNumeriInteri(numeri);

        while (elencoNumeri1.hasAncoraElementi()) {
            System.out.println("Numero estrapolato dall'array : " + elencoNumeri1.getElementoSuccessivo());
            System.out.println("Sono presenti ancora elementi nell'array ? : " + elencoNumeri1.hasAncoraElementi());

        }

        // Con Costruttore che non prende parametri e un metodo addElemento che permette
        // di aggiungere un nuovo intero all’elenco da ciclare

        System.out.println("--Versione con bonus--");

        ElencoNumeriInteri elencoNumeri2 = new ElencoNumeriInteri();

        elencoNumeri2.addElemento(15);
        elencoNumeri2.addElemento(30);
        elencoNumeri2.addElemento(60);
        elencoNumeri2.addElemento(120);
        elencoNumeri2.addElemento(240);

        while (elencoNumeri2.hasAncoraElementi()) {

            System.out.println("Numero estrapolato dall'array : " + elencoNumeri2.getElementoSuccessivo());
            System.out.println("Sono presenti ancora elementi nell'array ? : " + elencoNumeri2.hasAncoraElementi());

        }

    }

}
