public class Reverse {
    static void main(String[] args) {
        int n = 23597;
        int result = 0;
        while(n!=0) {
            int ls = n%10;
            result = result*10 + ls;
            n = n/10;
        }
        System.out.println(result);
    }
}
