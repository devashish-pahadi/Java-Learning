public class Scope {
    static void main(String[] args) {
        int a = 10; //global variable
        int b = 20; //global variable
//        random(70);

        {
            a = 78; //already initialised outside the block reassign the original ref variable to some other value

            int c = 99; //initialised in this block will remain in this block
        }

        System.out.println(a); // c cannot be used if inside the above block
    }
    static void random(int marks) {
        int num = 67; //local variable
        System.out.println(num);
        System.out.println(marks);

    }
}
