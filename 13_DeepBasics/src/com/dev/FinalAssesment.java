package com.dev;

public class FinalAssesment {
    public static void main(String[] args) {
        int[] arr = {1,3,5,7,9};
        int target = 9;
        System.out.println(binarySearch(arr, target));
    }
    static int lastOccurrence(int[] arr, int target) {
        int lastO = -1;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] == target) {
                lastO = i;
            }
        }
        return lastO;
    }
    static int binarySearch(int[] arr, int target) {
        if (arr.length == 0) return -1;
        int start = 0;
        int end = arr.length - 1;
        while(start <= end) {
            int mid = start + (end - start)/2;
            if(arr[mid] > target) {
                end = mid - 1;
            }else if(arr[mid] < target) {
                start = mid + 1;
            }else return mid;
        }

        return -1;
    }

    static int orderAgnosticBS(int[] arr, int target) {
        int start = 0;
        int end = arr.length - 1;
        boolean isAsc = arr[start] < arr[end];

        while(start <= end) {
            int mid = start + (end - start)/2;
            if(arr[mid] == target) return mid;
            if(isAsc) {
                if(arr[mid] > target) {
                    end = mid - 1;
                }else if(arr[mid] < target) {
                    start = mid + 1;
                }
            } else {
                if(arr[mid] > target) {
                    start = mid + 1;
                }else if(arr[mid] < target) {
                    end = mid - 1;
                }
            }
        }
        return -1;
    }
}
/*
Q1:
A - O(n)
B - O(n^2)
C - O(log2(n))
D - O(n)

Q2:
A - 2
B - O(log(n))
C - 4
D - O(1)

Q3:
static int lastOccurrence(int[] arr, int target) {
        int lastO = -1;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] == target) {
                lastO = i;
            }
        }
        return lastO;
    }

Q4:
static int binarySearch(int[] arr, int target) {
        int start = 0;
        int end = arr.length - 1;
        while(start <= end) {
            int mid = start + (end - start)/2;
            if(arr[mid] > target) {
                end = mid - 1;
            }else if(arr[mid] < target) {
                start = mid + 1;
            }else return mid;
        }

        return -1;
    }

Q5:
static int orderAgnosticBS(int[] arr, int target) {
        int start = 0;
        int end = arr.length - 1;
        boolean isAsc = arr[start] < arr[end];

        while(start <= end) {
            int mid = start + (end - start)/2;
            if(arr[mid] == target) return mid;
            if(isAsc) {
                if(arr[mid] > target) {
                    end = mid - 1;
                }else if(arr[mid] < target) {
                    start = mid + 1;
                }
            } else {
                if(arr[mid] > target) {
                    start = start + 1;
                }else if(arr[mid] < target) {
                    end = end - 1;
                }
            }
        }
        return -1;
    }
*/

/*
My assessment:
| Problem | Missed consideration |
|---|---|
| Maximum element | All-negative array |
| Count occurrences | Zero |
| Prime checker | One and perfect squares |
| Armstrong number | Different digit counts |
| Second largest | Duplicates and descending arrays |
| Order-agnostic search | Empty arrays |
| Palindrome | Integer overflow |
* */