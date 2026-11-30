package com.dev;

public class Leetcode744{
    static void main(String[] args) {
        char[] letters = {'a', 'b', 'd', 'j'};
        char target = 'd';
        System.out.println(smallestLetter(letters, target));
    }


        static char smallestLetter(char[] letters, int target) {
            int start = 0;
            int end = letters.length - 1;
            while(start<=end) {
                int mid = start + (end - start)/2;
                if(target >= letters[mid]) {
                    start = mid + 1;
                }else end = mid - 1;
            }
            return letters[start % letters.length];
    }
}
