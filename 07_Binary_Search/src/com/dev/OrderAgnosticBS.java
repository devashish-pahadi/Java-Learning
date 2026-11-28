package com.dev;

public class OrderAgnosticBS {
    static void main(String[] args) {
        int[] arr = {-18, -9, -6, -5, 0, 2, 3, 4, 5, 6, 7, 8}; //ascending
        int target = -9;
        int ans = orderAgnosticBS(arr, target);
        System.out.println(ans);
    }

    static int orderAgnosticBS(int[] arr, int target) {
        int start = 0;
        int end = arr.length - 1;
        boolean isAsc = arr[0] <= arr[arr.length -1 ];

        while(start<=end) {
            //find middle element
            //int mid = (start + end) / 2 ; //might be possible that start + end can exceed integer limit
            int mid = start + (end - start)/2;
            if(arr[mid] == target) return mid;
            if(isAsc) {
                if(target < arr[mid]) {
                    end = mid - 1;
                } else if(target > arr[mid]){
                    start = mid + 1;
                }
            } else {
                if(target < arr[mid]) {
                    start = mid + 1;
                } else if(target > arr[mid]){
                    end = mid - 1;
                }
            }


        }
        return -1;
    }
}
