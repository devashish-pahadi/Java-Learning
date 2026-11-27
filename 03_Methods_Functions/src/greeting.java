import java.util.Scanner;

public class greeting {
    static void main(String[] args) {
        greeting();
        int ans = sum();
        System.out.println(ans);
        String personalised = myGreet("Devashish");
        System.out.println(personalised);
    }

    static void greeting() {
        System.out.println("Hello World");
    }

    static String myGreet(String name) {
        String message = "Hello" + name;
        return message;
    }

    //return the value
    static int sum(){
        Scanner in = new Scanner(System.in);
        System.out.print("Enter number 1: ");
        int num1 = in.nextInt();
        System.out.print("Enter number 2: ");
        int num2 = in.nextInt();
        int sum = num1 + num2;
        return sum;
        //function is over
    }
}
