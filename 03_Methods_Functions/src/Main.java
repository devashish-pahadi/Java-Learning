
import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        sum();
    }
    static void sum() {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter number 1: ");
        int num1 = in.nextInt();
        System.out.print("Enter number 2: ");
        int num2 = in.nextInt();
        int sum = num1 + num2;
        System.out.println("The sum = " + sum);

    }
    //anything you want to use in static must be static itself
    /*
    access modifier (covered in OOPs)  return_type name() {
        //code here
        return statement;
    }
      */

}
