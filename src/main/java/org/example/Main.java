package org.example;

import java.util.function.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Greeting hello = ()-> System.out.println("Hello!");
        hello.sayHello();

        Calculator c = new Calculator();

        c.compute(10,20,(a,b)->a*b);



        Function<String,Integer> function = (s) -> s.length();
        System.out.println(function.apply("Hello"));

        Predicate<String> predicate = (s) -> s.length()>5;
        System.out.println(predicate.test("Hello"));

        Consumer<String> consumer = (s) -> System.out.println(s);
        consumer.accept("Hello");


        UnaryOperator<String> function2 = String::toUpperCase;
        String res2 = function2.apply("HelloWORLD");
        System.out.println(res2);

        BinaryOperator<Integer> function3 = Integer::sum;
        Integer res3 = function3.apply(10,20);
        System.out.println(res3);

        Predicate<String> predicate1 = (s) -> s.startsWith("S");
        System.out.println(predicate1.test("Sachin"));
        System.out.println(predicate1.test("Rahul"));
        System.out.println(predicate1.test("Greek"));
        System.out.println(predicate1.test("sachin"));

    }
}