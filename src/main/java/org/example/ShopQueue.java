package org.example;

import java.util.LinkedList;
import java.util.Queue;

public class ShopQueue {
    private Queue<String> queue = new LinkedList<>();

    public void addCustomer(String name) {
        queue.offer(name);
        System.out.println(name + " став у чергу");
    }

    public void showNext() {
        if (queue.isEmpty()) {
            System.out.println("Черга пуста");
        } else {
            System.out.println("Наступний: " + queue.peek());
        }
    }

    public void serveCustomer() {
        if (queue.isEmpty()) {
            System.out.println("Немає покупців");
        } else {
            String customer = queue.poll();
            System.out.println(customer + " обслужений");
        }
    }

    public void isEmpty() {
        System.out.println(queue.isEmpty() ? "Черга пуста" : "Є покупці");
    }
}
