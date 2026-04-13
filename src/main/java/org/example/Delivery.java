package org.example;

abstract class Delivery {
    double weight;

    Delivery(double weight) {
        this.weight = weight;
    }

    abstract double calculatePrice();
}