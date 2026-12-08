package com.dev;

public class Leetcode1095 {
    static void main(String[] args) {
        int[] arr = {1,2,3,4,5,3,1};
        int target = 3;
    }
//solution can't be used directly, once we know OOPs we can solve it completely since we require implementation

    static int search(int[] arr, int target ){
        int peak = peakInArray(arr);
        int ans = orderAgnosticBS(arr, target, 0, peak);
        if(ans!=-1){
            return ans;
        }

        return orderAgnosticBS(arr, target, peak+1, arr.length-1);


    }
    
    static int orderAgnosticBS(int[] arr, int target, int start, int end) {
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


    static int peakInArray(int[] arr) {
        int start = 0;
        int end = arr.length - 1;
        while (start < end) {
            int mid = start + (end - start) / 2;
            if (arr[mid] > arr[mid + 1]) {
                end = mid;
            } else {
                start = mid + 1;
            }

        }

        //now we'll have start == end and pointing to the largest number because of the 2 cases
        return start;
    }
}
