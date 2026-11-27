import java.util.Scanner;
public class Fibonacci {
    static void main(String[] args) {
        //fibonacci
        Scanner in = new Scanner(System.in);
        int a = 0;
        int b = 1;
        int c = 1;
        int n = 7;
        System.out.println(a);
        for(int i = 1; i <= n; i++) {
            System.out.println(c);
            c = a + b;
            a = b;
            b = c;

        }
    }
}
