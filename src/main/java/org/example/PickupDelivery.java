package org.example;

class PickupDelivery extends Delivery {

    public PickupDelivery(double weight) {
        super(weight);
    }

    @Override
    public double calculatePrice() {
        return 0; // самовивіз
    }
}
