public class Swap {
    static void main(String[] args) {
        int a = 20;
        int b = 30;
        //swap numbers code
//        int temp = a;
//        a = b;
//        b = temp;
        swap(a, b);
        System.out.println(a + " " + b);

    }
    static void swap(int a, int b) {
        int temp = a;
        a = b;
        b = temp;
        System.out.println(a + " " + b);
        //this change will only be valid in this function scope only
    }
}
