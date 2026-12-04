package org.lessons.java.oop.jcf;

public class Main {

    public static void main(String[] args) {

        // Con Costruttore che prende come parametro un array di interi

        int[] numeri = { 10, 20, 30, 40, 50 };
        int chiamata1 = 1;

        ElencoNumeriInteri elencoNumeri1 = new ElencoNumeriInteri(numeri);

        while (elencoNumeri1.hasAncoraElementi()) {
            System.out.println("Numero volte chiamata metodo getElementoSuccessivo()) : " + chiamata1);
            System.out.println("Numero estrapolato dall'array : " + elencoNumeri1.getElementoSuccessivo());
            chiamata1++;
            System.out.println("Sono presenti ancora elementi nell'array ? : " + elencoNumeri1.hasAncoraElementi());

        }

        // Con Costruttore che non prende parametri e un metodo addElemento che permette
        // di aggiungere un nuovo intero all’elenco da ciclare

        ElencoNumeriInteri elencoNumeri2 = new ElencoNumeriInteri();
        int chiamata2 = 1;

        elencoNumeri2.addElemento(15);
        elencoNumeri2.addElemento(30);
        elencoNumeri2.addElemento(60);
        elencoNumeri2.addElemento(120);
        elencoNumeri2.addElemento(240);

        while (elencoNumeri2.hasAncoraElementi()) {
            System.out.println("Numero volte chiamata metodo getElementoSuccessivo()) : " + chiamata2);
            System.out.println("Numero estrapolato dall'array : " + elencoNumeri2.getElementoSuccessivo());
            chiamata2++;
            System.out.println("Sono presenti ancora elementi nell'array ? : " + elencoNumeri2.hasAncoraElementi());

        }

    }
}
