package com.demo.ques1;

public class Employee {
    int id;
    String name;
    double salary;

    public Employee(Integer id, String name, Integer salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public void display(){

        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);

        /**
         * The above output could have been written in one println method
         */
    }
}


