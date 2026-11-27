
public class Main {
    static void main(String[] args) {
        //Q: Store a roll number
        int a = 19;

        //Q: Store a person's name
        String name = "Dev";

        //Q: Store 5 roll numbers
        //Data Structure --> Arrays


        //Syntax
        //datatype[] variable_name = new datatype[size];
        int[] rnos = new int[5];
        //or directly
        int[] rnos2 = {23, 12, 45, 32, 12};

        int[] ros; //declaration of array. ros is getting defined in the stack
        ros = new int[5]; //initialization: actually here object is being created in the memory (heap)
        System.out.println(ros[1]);
        //by default 0 value

        String[] arr = new String[4];
        System.out.println(arr[0]);
        //by default null
    }
}