package com.dev;

import java.sql.Array;
import java.util.Arrays;

public class ArrayPractise {
    public static void main(String[] args) {
        int[] arr = {5, 5, 5, 5, 5};
        System.out.println(secondLargest(arr));
    }

    static int secondLargest(int[] arr) {
        int n = arr.length;
        if(n < 2) return -1;
        int largest = arr[0];
        int secondLargest = Integer.MIN_VALUE;
        boolean found = false;
        for(int i = 0; i < n; i++) {
            if(arr[i] > largest) {
                secondLargest = largest;
                largest = arr[i];
                found = true;
            } else if(arr[i] < largest && (!found || arr[i] > secondLargest)) {
                secondLargest = arr[i];
                found = true;
            }
        }
        return found ? secondLargest : -1;
    }
    static void moveZeroes(int[] arr) {

        int write = 0;

        for (int read = 0; read < arr.length; read++) {

            if (arr[read] != 0) {

                // Place the non-zero element
                arr[write] = arr[read];
                // Update write
                write++;
            }
        }

        while (write < arr.length) {

            // Fill remaining positions with zeroes
            arr[write] = 0;
            // Update write
            write++;
        }
    }
    static int[] search(int[][] arr, int target) {
        for(int i = 0; i < arr.length; i++) {
            for(int j = 0; j < arr[i].length; j++) {
                if(arr[i][j] == target) {
                    return new int[]{i, j};
                }
            }
        }
        return new int[]{-1, -1};
    }
}
/*
Q1:
[100, 2, 300]
[100, 2, 300]
[1, 200, 3]

Q2:
[10, 100, 30, 40]
4

Q3:
static int secondLargest(int[] arr) {
        int n = arr.length;
        if(n == 0 || n == 1) return -1;
        int largest = arr[0];
        for(int i = 0; i < n; i++) {
            if(arr[i] > largest) {
                largest = arr[i];
            }
        }
        int secondLargest = arr[0];
        for(int i = 0; i < n; i++) {
            if(arr[i] > secondLargest && arr[i] < largest) {
                secondLargest = arr[i];
            }
        }
        if(secondLargest == largest) return -1;
        else return secondLargest;
    }

Q4: I was not able to solve this myself, I know some approaches and I can solve in one of them (brute force where we create another array to store the non-negative integers but space complexity will increase) and I know the other method is two pointer approach but I wasn't able to solve it.
Q5:
static int[] search(int[][] arr, int target) {
        for(int i = 0; i < arr.length; i++) {
            for(int j = 0; j < arr[i].length; j++) {
                if(arr[i][j] == target) {
                    return new int[]{i, j};
                }
            }
        }
        return new int[]{-1, -1};
    }

*/

/*
Q1:
static int secondLargest(int[] arr) {
        int n = arr.length;
        if(n < 2) return -1;
        int largest = arr[0];
        int secondLargest = Integer.MIN_VALUE;
        boolean found = false;
        for(int i = 0; i < n; i++) {
            if(arr[i] > largest) {
                secondLargest = largest;
                largest = arr[i];
                found = true;
            } else if(arr[i] > secondLargest) {
                secondLargest = arr[i];
                found = true;
            }
            if(largest == secondLargest) found = false;
        }
        if(found) return secondLargest;
        else return -1;
    }
Q2:
static void moveZeroes(int[] arr) {

        int write = 0;

        for (int read = 0; read < arr.length; read++) {

            if (arr[read] != 0) {

                // Place the non-zero element
                arr[write] = arr[read];
                // Update write
                write++;
            }
        }

        while (write < arr.length) {

            // Fill remaining positions with zeroes
            arr[write] = 0;
            // Update write
            write++;
        }
    }


*/





























