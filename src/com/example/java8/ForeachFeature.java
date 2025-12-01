package com.example.java8;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ForeachFeature {
    public static void main(String [] args){
        List<Integer> values = Arrays.asList(4,5,6,7,8);
        values.forEach(i -> System.out.println(i));//internal loop each i is iterating inside with consumer interface
    }
}
