package org.example;

class CourierDelivery extends Delivery {

    CourierDelivery(double weight) {
        super(weight);
    }

    @Override
    double calculatePrice() {
        return 50 + weight * 10;
    }
}