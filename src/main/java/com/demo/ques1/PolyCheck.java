package com.demo.ques1;

public class PolyCheck {
    static void main() {
        Employee e = new Employee(12,"Aryak",20000);
        Employee m = new Manager(13,"Ujjwal",300000);
        System.out.println("Employee Details");
        e.display();
        System.out.println("--------------------");
        System.out.println("Manager details ");
        m.display();

        /**
         *  score : 9/10
         */
    }
}
