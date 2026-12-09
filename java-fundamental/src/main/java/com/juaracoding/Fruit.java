package com.juaracoding;

public class Fruit {

    String name;
    double grams;
    double cals;

    public Fruit(String name, double grams, double cals) {
        this.name = name;
        this.grams = grams;
        this.cals = cals;
    }

    public double calculatorCals() {
        return this.grams * this.cals;
    }
}
