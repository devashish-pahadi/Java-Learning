package com.deva;

public class Main {
    static void main(String[] args) {
        int[] nums = {32, 4, 31, 3, 6, 12, 90};
        int target = 3;
        int ans = linearSearch(nums, target);
        System.out.println(ans);
        
    }
    //search in the array: return index if item found else return -1
    static int linearSearch(int[] arr, int target) {
        if (arr.length == 0) return -1;
        for(int i = 0; i < arr.length; i++) {
            //check for element at every index if it is target
            int element = arr[i];
            if(element == target) {
                return i;
            }
        }
        //return statement if nothing is found
        return -1;
    }
}
