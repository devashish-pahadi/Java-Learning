package com.dev;
public class practice {
    public static void main(String[] args) {
        pyramid(5);
    }
    static boolean isPalindrome(int n) {
        int original = n;
        int reverse = 0;
        while(n > 0){
            int last_digit = n % 10;
            n = n / 10;
            reverse = reverse * 10 + last_digit;
        }
        if(reverse == original) {
            return true;
        }else return false;
    }
    static int countDigit(int n, int digit) {
        if(n == 0 && digit == 0) return 1;
        int count = 0;
        while(n > 0) {
            int lastDigit = n % 10;
            n = n / 10;
            if(lastDigit == digit) {
            count++;
            }
        }
        return count;
    }
    static boolean isPrime(int n) {
        if(n <= 1) return false;
        boolean primeCheck = true;
        for (int i = 2; i <= n / i; i++) {
            if(n % i == 0) {
                return false;
            }
        }
        return primeCheck;
    }
    static void pattern(int n) {
        for(int i = 1; i <= n; i++) {
            for(int j = 1;j <= i; j++ ){
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }
    static boolean isArmstrong(int n) {
        if(n < 0) return false;
        int original = n;
        int digits = countDigits(n);
        long armStrong = 0;
        while(n > 0){
            int lastDigit = n % 10;
            n = n / 10;
            armStrong = armStrong + (long)Math.pow(lastDigit, digits);
        }
        return original == armStrong;
    }
    static void pyramid(int n) {
        for(int i = 1; i <= n;i++ ){
            for(int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for(int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");
            }
            for(int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            System.out.println();

        }
    }
    static int countDigits(int n) {
        return n; // return number of digits;
    }
}




