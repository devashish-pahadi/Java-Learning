public class Overloading {
    static void main(String[] args) {
        fun(67);
        fun("Devashish"); //will call the function recieving String argumentss
    }
    //even when the number of arguments varies, it'll call the function with the exact number of arguments that it's recieving


    static void fun(int a) {
        System.out.println(a);
    }

    static void fun(String name) {
        System.out.println(name);
    }
}
