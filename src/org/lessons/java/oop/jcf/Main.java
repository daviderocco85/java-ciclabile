package org.lessons.java.oop.jcf;

public class Main {

    public static void main(String[] args) {
        int[] numeri = { 10, 20, 30, 40, 50 };
        int chiamata = 1;

        ElencoNumeriInteri elencoNumeri = new ElencoNumeriInteri(numeri);

        while (elencoNumeri.hasAncoraElementi()) {
            System.out.println("Numero volte chiamata metodo getElementoSuccessivo()) : " + chiamata);
            System.out.println("Numero estrapolato dall'array : " + elencoNumeri.getElementoSuccessivo());
            chiamata++;
            System.out.println("Sono presenti ancora numeri nell'array ? : " + elencoNumeri.hasAncoraElementi());

        }

    }
}
