package org.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
   public static void main(String[] args) {

        //1
        BankAccount acc = new BankAccount("123", "Ivan", 100);

        acc.deposit(50);
        acc.withdraw(30);
        acc.showInfo();

        //2
        Employee e1 = new Employee("Ivan", 1000);
        Employee m1 = new Manager("Oleh", 2000, 5);
        Employee d1 = new Developer("Anna", 1500, "Java");

        System.out.println(e1.getDescription());
        System.out.println(m1.getDescription());
        System.out.println(d1.getDescription());

        //3
        Student s1 = new Student("Maria", 20, 95);
        Student s2 = new Student("Ivan", 15, 80);

        System.out.println(s1.isExcellentStudent());
        System.out.println(s2.getAge());
        System.out.println(s2.getAverageGrade());

        //4
        List<Shape> shapes = new ArrayList<>();

        shapes.add(new Circle(5));
        shapes.add(new Rectangle(4, 6));
        shapes.add(new Triangle(3, 8));

        for (Shape shape : shapes) {
            System.out.println("Площа: " + shape.calculateArea());
        }

        //5

        List<Delivery> deliveries = new ArrayList<>();

        deliveries.add(new CourierDelivery(2));
        deliveries.add(new PostDelivery(2));
        deliveries.add(new PickupDelivery(2));

        for (Delivery d : deliveries) {
            System.out.println(d.getClass().getSimpleName() + " price: " + d.calculatePrice());

        }

       //6
       ToDoList todo = new ToDoList();

       todo.addTask("Вивчити Java");
       todo.addTask("Зробити ДЗ");
       todo.addTask("Піти гуляти");

       todo.printTasks();

       todo.removeTask(1);

       todo.searchTask("Java");

       todo.printTasks();

       //7

       List<Integer> grades = new ArrayList<>(
               Arrays.asList(85, 92, 78, 96, 88, 100)
       );

       Statistic stats = new Statistic(grades);

       stats.printGrades();

       System.out.println("Мін: " + stats.getMin());
       System.out.println("Макс: " + stats.getMax());
       System.out.println("Середнє: " + stats.getAverage());

       System.out.println("Кількість > 90: " + stats.countAbove90());

       stats.sortGrades();
       System.out.println("Після сортування:");
       stats.printGrades();

       //8

       String text = "Привіт, друже! Як твої справи, друже?";

       WordCounter counter = new WordCounter();

       var result = counter.countWords(text);

       counter.printMap(result);

       //9

       SetDemo demo = new SetDemo();
       demo.showSets();

       //10

       ShopQueue shop = new ShopQueue();

       shop.addCustomer("Оля");
       shop.addCustomer("Іван");
       shop.addCustomer("Марія");

       shop.showNext();

       shop.serveCustomer();
       shop.serveCustomer();

       shop.showNext();

       shop.isEmpty();

    }
}

