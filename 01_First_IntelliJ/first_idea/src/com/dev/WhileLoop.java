package com.dev;

public class WhileLoop {
    static void main(String[] args) {
        int a = 5;
        if (a == 5) System.out.println("Hello World");
        while(a > 0){
            System.out.print(a + " ");
            a--;
        }
        System.out.println();
        int count = 5;
        for(int c = 1; c != 5; c++) {
            System.out.println(count);
        }
    }
}
