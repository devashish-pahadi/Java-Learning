package com.deva;

import java.util.ArrayList;

public class findMaxEvenNum {
    static void main(String[] args) {
        int a = findNumbers(new int[]{12,345,2,6,7896});
        System.out.println(a);

    }
    static int findNumbers(int[] nums) {

        int check = 0;
        for(int i = 0; i<nums.length; i++) {

            int a = nums[i];
            int count = 0;
            while(a!=0) {
                a/=10;
                count++;

            }

            if(count%2==0) check++;
        }
        return check;
    }
}

