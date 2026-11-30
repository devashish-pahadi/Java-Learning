package com.dev;

public class CeilingOfANumber {
    static void main(String[] args) {
        int[] arr = {2, 3, 4, 6, 7, 8, 9, 12};
        int target = 4;
        int ans = Ceiling(arr, target);
        System.out.println(arr[ans]);
    }

    static int Ceiling(int[] arr, int target) {
        if (arr[arr.length-1] > target) return 0;
        int start = 0;
        int end = arr.length - 1;
        while(start<=end) {
            boolean isAsc = arr[0] < arr[arr.length-1];
            int mid = start + (end - start)/2;
            if(target == arr[mid]) return mid;

            if(isAsc) {
                if (target > arr[mid]) {
                    start = mid+1;
                }else end = mid - 1;
            }else {
                if (target>arr[mid]) {
                    end = mid - 1;
                } else start = mid + 1;
            }
        }
        return start;
    }
}
