package com.example.java8;


interface A{
    private static void mobile(){
        System.out.println("This is  PRIVte method");
    }
    void show();
    static void moile(){
        System.out.println("Hello");
    }
    default void work(){
        System.out.println("See this is working with default in java 8");
    }
}

class B implements A{
    public void show(){
        System.out.println("Show is showing");
    }
    //A.mobile();
}



public class JavaInterfaceFeature {
    public static void main(String [] args){
        A.moile();
        A obj = new B();
        obj.show();
        obj.work();
    }
}
