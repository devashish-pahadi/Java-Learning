package com.dev;
import java.util.Scanner;
public class Patterns
{
    public static void main(String[] args)
    {
//        Scanner input = new Scanner(System.in);
//        int n = input.nextInt();
        pattern1(5);
    }

    public static void pattern1(int n)
    {
        for(int i = 0; i < 5; i++)
        {
            for(int j = 1; j < n - i + 1; j++)
            {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}



