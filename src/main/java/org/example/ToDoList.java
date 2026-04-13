package org.example;

import java.util.ArrayList;
import java.util.List;

public class ToDoList {
    private ArrayList<String> tasks = new ArrayList<>();

    public void addTask(String task) {
        tasks.add(task);
    }

    public void removeTask(int index) {
        try {
            tasks.remove(index);
            System.out.println("Завдання видалено");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Помилка: такого індексу не існує");
        }
    }

    public void printTasks() {
        System.out.println("Список справ:");
        for (int i = 0; i < tasks.size(); i++) {
            System.out.println((i + 1) + ". " + tasks.get(i));
        }
    }

    public void searchTask(String keyword) {
        System.out.println("Результати пошуку:");
        for (String task : tasks) {
            if (task.toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println(task);
            }
        }
    }
}
