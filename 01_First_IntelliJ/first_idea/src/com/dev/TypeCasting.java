package com.dev;
import java.util.Scanner;
public class TypeCasting {
    static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        int a = 257;
//        byte b = (byte)(a); //257 % 256 = 1
//        System.out.println(b+a);
//        int number = 'A';
//        System.out.println(number); //65
//        System.out.println(3 * 5.6); //The bigger type dominates


        byte b = 42;
        char c = 'a';
        short s = 1024;
        int i = 50000;
        float f = 5.67f;
        double d = 0.1234;
        double result = (f*b) + (i / c) - (d * s);
        //float + integer - double = double (This is what's happening)
        System.out.println((f*b) + " " + (i/c) + " " + (d * s));
        System.out.println(result);
    }
}
