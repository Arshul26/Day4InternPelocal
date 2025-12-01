package com.example.java8;

import java.util.Arrays;
import java.util.List;

public class StreamPractice {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1,2,3,4);
        List<Integer> newList = numbers.stream()
                                        .map(n -> n + 5000)
                                        .toList();
        System.out.println(newList);
    }
}
