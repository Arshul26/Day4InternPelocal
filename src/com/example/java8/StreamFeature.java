package com.example.java8;

import java.util.ArrayList;
import java.util.List;

public class StreamFeature {
    public static void main(String [] args){
        List<Integer> values = new ArrayList<>();
        for(int i=0; i<10; i++){
            values.add(i);
        }

        System.out.println("1. Printing all values:");
        values.stream().forEach(System.out::println);

        System.out.println("\n2. Printing only even numbers:");
        values.stream()
                .filter( n -> n % 2 == 0)
                .forEach(System.out::println);

        System.out.println("\n3. Squaring each number:");
        values.stream()
                .map(n -> n * n)
                .forEach(System.out::println);

        System.out.println("\n4. Sum of numbers:");
        int sum = values.stream()
                .mapToInt(i -> i)
                .sum();
        System.out.println(sum);

        System.out.println("\n5. Collecting even numbers into a list:");
        List<Integer> evens = values.stream()
                .filter(n -> n % 2 == 0)
                .toList();

        System.out.println(evens);
    }
}
