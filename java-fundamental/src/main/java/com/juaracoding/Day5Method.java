package com.juaracoding;

public class Day5Method {

    public static void main(String[] args) {

        // method
        drawKotak(7);
        System.out.println();
        drawKotak(8);
        System.out.println();
        drawKotak(9);

        System.out.println("luas kotak = " + luasKotak(5));

        Fruit pisang = new Fruit("pisang", 90, 1000);
        System.out.println(pisang.calculatorCals());

        Fruit apel = new Fruit("apel", 72, 500);
        System.out.println(apel.calculatorCals());
    }

    public static void drawKotak(int sisi) {
        for (int i = 0; i < sisi; i++) {
            for (int j = 0; j < sisi; j++) {
                System.out.print("x ");
            }
            System.out.println();
        }
    }

    public static int luasKotak(int sisi) {
        return sisi * sisi;
    }
}
