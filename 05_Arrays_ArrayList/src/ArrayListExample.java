import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListExample {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        //Syntax
        ArrayList<Integer> list = new ArrayList<>(10);
        list.add(671);
        list.add(672);
        list.add(6744);
        list.add(647);
        list.add(23);

        list.addFirst(9);
        System.out.println(list);

        for(int i = 0; i<5; i++) {
            list.add(in.nextInt());
        }

        for(int i = 0; i<5; i++) {
            System.out.println(list.get(i));
        }

    }
}
