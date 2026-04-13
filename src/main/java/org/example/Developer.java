package org.example;

public class Developer extends Employee {

    private String programmingLanguage;

    public Developer(String name, double salary, String programmingLanguage) {
        super(name, salary);
        this.programmingLanguage = programmingLanguage;
    }

    @Override
    public String getDescription() {
        return "Developer: " + name +
                ", salary: " + salary +
                ", language: " + programmingLanguage;
    }
}
