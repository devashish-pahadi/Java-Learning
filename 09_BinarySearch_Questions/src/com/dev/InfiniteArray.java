package com.dev;

public class InfiniteArray {
    static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 12, 14, 16, 20};
        int target = 4;
        System.out.println(ans(arr,target));
    }


    static int ans(int[] arr, int target) {
        int start = 0;
        int end = 1;
//        int answer = binarySearch(arr, target, start, end);
        int answer = binarySearch(arr,target, start, end);

        while(answer == -1){
            answer = binarySearch(arr, target, start, end);
            int newStart = end + 1;
            end += (end - start + 1) * 2;
            start = newStart;
        }
        return answer;
    }
    static int binarySearch(int[] arr,int target, int start, int end) {

        while(start<=end) {
            int mid = start + (end - start)/2;
            if(target < arr[mid]){
                end = mid - 1;
            } else if (target > arr[mid]) {
                start = mid +1;
            }else return mid;
        }


        return -1;
    }
}
