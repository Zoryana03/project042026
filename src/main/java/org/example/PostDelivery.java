package org.example;

class PostDelivery extends Delivery {

    PostDelivery(double weight) {
        super(weight);
    }

    @Override
    double calculatePrice() {
        return 30 + weight * 5;
    }
}