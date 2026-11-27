package com.deva;

public class FindMin {
    static void main(String[] args) {
        int[] arr = {1, 2, 4, 12, 42, 90, 100};
        System.out.println(minValue(arr));
    }

    //return the min value of arr
    static int minValue(int[] arr){
        if(arr.length==0) return -1;
        int minVal = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] < minVal) {
                minVal = arr[i];
            }
        }
        return minVal;
    }
}
