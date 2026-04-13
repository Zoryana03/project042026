package org.example;

public class Student {
    private String name;
    private int age;
    private double averageGrade;

    public Student(String name, int age, double averageGrade) {
        this.name = name;
        setAge(age);
        setAverageGrade(averageGrade);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 0) {
            System.out.println("Age cannot be negative");
            this.age = 0;
        } else {
            this.age = age;
        }
    }

    public double getAverageGrade() {
        return averageGrade;
    }

    public void setAverageGrade(double averageGrade) {
        if (averageGrade < 0 || averageGrade > 100) {
            System.out.println("Invalid grade");
            this.averageGrade = 0;
        } else {
            this.averageGrade = averageGrade;
        }
    }

    public boolean isExcellentStudent() {
        return averageGrade >= 90;
    }
}



