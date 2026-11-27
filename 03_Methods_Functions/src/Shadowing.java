
public class Shadowing {
    static int x = 90; //anything inside this block will be available to any block inside this block
    // this will be shadowed at line 7
    public static void main(String[] args) {
        System.out.println(x); // 90
        int x; // only available in this block as class variable in line 3 will be shadowed by this
        //scope will begin when value is initialised
        x = 40;
        System.out.println(x); //40
        fun();
    }
    static void fun() {
        System.out.println(x);
    }

}
