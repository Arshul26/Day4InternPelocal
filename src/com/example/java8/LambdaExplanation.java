package com.example.java8;

interface AB
{
    void show();
}

//class BA implements AB{
//    public void show(){
//        System.out.println("Hello");
//    }
//}

public class LambdaExplanation {
    public static void main(String [] args){
        AB obj;
        obj = () -> {
            System.out.println("Hello");
        };

//        obj = new AB() { // Anonymous inner class
//            public void show() {
//                System.out.println("Hello");
//            }
//        };
        obj.show();
    }
}
