package com.demo.ques2;

import java.util.*;

/**
 *
 * Naming convention violated for Stream class below.
 */
public class Stream {
    static void main() {
        List<Integer> num = Arrays.asList(15,12,31,41,46,18,97,32,13,52,76,32,54,22,65);
        System.out.println("Even Numbers");
        num.stream().filter(n->n%2==0).forEach(System.out::println);
        System.out.println("----------------");

        int sum = num.stream().reduce(0,(a,b)->a+b);
        /**
         * In the above using reduce on objects is not suggestible.
         * A mapToInt() could have been used here
         * Score: 8/10
         */
        System.out.println("Sum of numbers is  " + sum);
        System.out.println("-----------------------");

        num.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);

    }
}
