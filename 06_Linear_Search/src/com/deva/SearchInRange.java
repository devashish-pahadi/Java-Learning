package com.deva;

public class SearchInRange {
    static void main(String[] args) {
        int[] digits = {1, 2, 4, 5, 6, 9};
        int lower = 1; //1st index
        int upper = 5; //5th index
        int target = 4;
        System.out.println(linearSearch(digits, lower, upper, target));
    }
    static int linearSearch(int[] arr, int lower, int upper, int target) {
        if(arr.length == 0) return -1;
        for (int i = lower; i <= upper; i++) {
            if(arr[i] == target) return i;
        }
        //return statement if nothing is found
        return -1;
    }
}
