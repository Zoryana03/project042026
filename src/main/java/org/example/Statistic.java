package org.example;

import java.util.Collections;
import java.util.List;

public class Statistic {
    private List<Integer> grades;

    public Statistic(List<Integer> grades) {
        this.grades = grades;
    }

    public int getMin() {
        return Collections.min(grades);
    }

    public int getMax() {
        return Collections.max(grades);
    }

    public double getAverage() {
        int sum = 0;
        for (int g : grades) {
            sum += g;
        }
        return (double) sum / grades.size();
    }

    public void sortGrades() {
        Collections.sort(grades);
    }

    public int countAbove90() {
        int count = 0;
        for (int g : grades) {
            if (g > 90) {
                count++;
            }
        }
        return count;
    }

    public void printGrades() {
        System.out.println("Оцінки: " + grades);
    }
}
