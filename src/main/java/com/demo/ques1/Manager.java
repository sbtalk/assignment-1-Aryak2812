package com.demo.ques1;

public class Manager extends Employee{
    double bonus;

    public Manager(Integer id, String name, Integer salary) {
        super(id, name, salary);
        this.bonus = bonus;
    }

    @Override
    public void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println("Bonus: " + bonus);
    }
}

