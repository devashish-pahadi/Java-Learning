
import java.util.Arrays;
import java.util.Scanner;

public class Input {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int[] arr = new int[5];

        System.out.println(arr[3]);

        for (int i = 0; i<arr.length; i++) {
            arr[i] = in.nextInt();
        }
        //first method
        for (int i = 0; i<arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        //second method
        for(int num: arr) {
            System.out.print(num + " ");
        }
        System.out.println();
        //third method
        System.out.println(Arrays.toString(arr));


    }
}
