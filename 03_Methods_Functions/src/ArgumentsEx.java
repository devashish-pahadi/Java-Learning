
import java.util.Scanner;

public class ArgumentsEx {
    //arguments example
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int num1 = in.nextInt();
        System.out.print("Enter first number: ");
        int num2 = in.nextInt();
        sum(num1, num2);
    }
    //pass the value of numbers when you are calling the method in main()

    static void sum(int num1, int num2) {
        System.out.println(num1 + num2);
    }
}
