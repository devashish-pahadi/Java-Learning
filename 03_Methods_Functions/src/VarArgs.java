
import java.util.Arrays;

public class VarArgs {
    static void main(String[] args) {
        fun(2, 3, 4, 5, 6, 7, 8); //stores in array
        multiple(2, 3, "Dev", "Pro");
    }

    static void multiple(int a, int b, String ...v) {
        System.out.println(a + " " + b + " " + Arrays.toString(v));

    }

    static void fun(int ...v) { //if we don't know how many arguments might be here, we do int ...v which stores array of strings
        System.out.println(Arrays.toString(v));

    }
}
