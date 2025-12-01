package com.example.java8;

// Call By Method

interface Parser{
    String parse(String str);
}

class StringParser{
    public String convert(String s){
        if(s.length() <= 3){
            s = s.toUpperCase();
        }
        else{
            s = s.toLowerCase();
        }
        return s;
    }
}

class MyPrinter{
    public void Print(String str, Parser p){
        str = p.parse(str);
        System.out.println(str);
    }
}

public class MethodReference {
    public static void main(String[] args) {
        StringParser sp = new StringParser();
        String str = "Ars";
        MyPrinter mp = new MyPrinter();
        mp.Print(str,(sp::convert));
    }
}
