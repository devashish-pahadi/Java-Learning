package com.dev;

import java.util.Arrays;

public class BinarySearch {
    static void main(String[] args) {
        int[] arr = {-18, -12, -4, 0, 1, 3, 4, 5, 7, 8, 9};
        int target = 7;
        int ans = binarySearch(arr, target);
        System.out.println(ans);

    }

    //return the index
    //return -1 if not exists
    static int binarySearch(int[] arr, int target) {
        int start = 0;
        int end = arr.length - 1;

        while(start<=end) {
            //find middle element
            //int mid = (start + end) / 2 ; //might be possible that start + end can exceed integer limit
            int mid = start + (end - start)/2;
            if(target < arr[mid]) {
                end = mid - 1;
            } else if(target > arr[mid]){
                start = mid + 1;
            }else {
                return mid;
            }

        }
        return -1;
    }
}
