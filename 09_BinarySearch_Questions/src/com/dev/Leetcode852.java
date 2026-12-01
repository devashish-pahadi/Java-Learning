package com.dev;

public class Leetcode852 {
    static void main(String[] args) {
        int[] arr = {0, 2, 1, 0};
        System.out.println(binarySearch(arr));
    }
//runtime error
    static int binarySearch(int[] arr) {
        int start = 0;
        int end = arr.length - 1;
        while (start < end) {
            int mid = start + (end - start) / 2;
            if (arr[mid] > arr[mid + 1]) {
                end = mid;
            } else{
                start = mid + 1;
            }

        }

        //now we'll have start == end and pointing to the largest number because of the 2 cases
        return start; //or return end
    }
}
