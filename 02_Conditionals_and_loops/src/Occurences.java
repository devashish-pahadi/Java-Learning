public class Occurences {
    static void main(String[] args) {
        int n = 1385757879;
        int count = 0;
        while (n!=0) {
            int p = n%10;
            n = n/10;
            if(p == 8) {
                count++;
            }
        }
        System.out.println(count);
    }
}
