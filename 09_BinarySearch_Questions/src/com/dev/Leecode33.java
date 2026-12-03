package com.dev;

public class Leecode33 {
    static void main(String[] args) {
        int[] nums = new int[]{3, 4, 5, 6, 1, 2};
        int target = 5;
        System.out.println(answer(nums, target));
    }

    static int answer(int[] arr, int target) {
        int pivot = pivot(arr);
        if(pivot == -1) {
            return orderAgnosticBS(arr, target, 0, arr.length-1);
        }

        int answer = orderAgnosticBS(arr, target, 0, pivot);
        if(answer!=-1){
            return answer;
        }
        return orderAgnosticBS(arr, target, pivot + 1, arr.length-1);

    }

    static int pivot(int[] arr){
        int start = 0;
        int end = arr.length-1;
        while(start<=end){
            int mid = start + (end-start)/2;
            if(mid < end && arr[mid]>arr[mid + 1]) {
                return mid;
            }else if(mid > start && arr[mid] < arr[mid -1]){
                return mid - 1;
            }else if(arr[0] <= arr[mid]) {
                start = mid + 1;
            }else{
                end = mid -1;
            }
        }
        return -1;

    }
    static int orderAgnosticBS(int[] arr, int target, int start, int end) {
        boolean isAsc = arr[start] <= arr[end];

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
