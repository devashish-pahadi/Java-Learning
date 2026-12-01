package com.dev;

import java.util.Arrays;

public class Leeccode34 {
    static void main(String[] args) {
     int[] nums = {1, 3, 3, 3, 4, 4, 6};
     int target = 2;
     int[] ans = searchRange(nums, target);
        System.out.println(Arrays.toString(ans));
    }
    static int[] searchRange(int[] nums, int target) {

        int[] ans = {first(nums, target), second(nums, target)};
        return ans;

    }

    static int first(int[] nums, int target) {
        int start = 0;
        int end = nums.length - 1;
        int ans = -1;
        while(start <= end) {
            int mid = start + (end - start)/2;
            if(target == nums[mid]) {
                ans = mid;
            }
            if(target <=  nums[mid]) {
                end = mid - 1;
            }else{
                start = mid + 1;
            }

        }
        return ans;
    }
    static int second(int[] nums, int target) {
        int start = 0;
        int end = nums.length - 1;
        int ans = -1;
        while(start <= end) {
            int mid = start + (end - start)/2;
            if(target == nums[mid]) {
                ans = mid;
            }
            if(target >= nums[mid]) {
                start = mid + 1;
            }else{
                end = mid - 1;
            }

        }
        return ans;
    }
}
