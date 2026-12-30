package com.dev;

public class BitwiseOperators {
    public static void main(String[] args) {
//        int a = 0b1010;
//        int b = 0b1101;
//        int n = 13;
//
//        System.out.println(Integer.toBinaryString(n));
//        System.out.println(a);
//        System.out.println(b);
        int[] arr = {3, 0, 1};
//        System.out.println(singleNumber(arr));
//        binaryConvert(24);
//        System.out.println(Integer.toBinaryString(24));
        System.out.println(missingNumber(arr));
    }
    static boolean isOdd(int n) {
        return (n & 1) == 1;
    }
    static boolean isEven(int n) {
        return (n & 1) != 1;
    }
    static void binaryConvert(int num) {
        while(num > 0) {
            System.out.print(num%2);
            num = num / 2;
        }
    }
    static int singleNumber(int[] arr) {
        int answer = 0;
        for(int num : arr) {
            answer = answer ^ num;
        }
        return answer;
    }
    static int missingNumber(int[] arr) {
        int missingNumber = 0;
        for(int i = 0; i < arr.length ; i++) {
            missingNumber = missingNumber ^ i ^ arr[i];
        }
        missingNumber = missingNumber ^ arr.length;
        return missingNumber;
    }
}

/*
++++++++++++++++++++++ NOTES ++++++++++++++++++++++++++++
| Decimal | Binary (4 bits) |
|---:|---|
| 0 | `0000` |
| 1 | `0001` |
| 2 | `0010` |
| 3 | `0011` |
| 4 | `0100` |
| 5 | `0101` |
| 6 | `0110` |
| 7 | `0111` |
| 8 | `1000` |
| 9 | `1001` |
| 10 | `1010` |
| 11 | `1011` |
| 12 | `1100` |
| 13 | `1101` |
| 14 | `1110` |
| 15 | `1111` |

| A | B | A & B |
|---|---|---|
| 0 | 0 | 0 |
| 0 | 1 | 0 |
| 1 | 0 | 0 |
| 1 | 1 | 1 |

| Property | Example |
|---|---|
| `a ^ a = 0` | `7 ^ 7 = 0` |
| `a ^ 0 = a` | `7 ^ 0 = 7` |
| Commutative | `a ^ b = b ^ a` |
| Associative | `(a ^ b) ^ c = a ^ (b ^ c)` |
 */

/*
Part A:-
1. 1001
2. 0111
3. 11001
4. 10011
5. 000001

Part B:-
Q1: 4
Q2: 13
Q3: 8
Q4: 1
Q5: 25
Q6: 0

Part C:-
C1:
static boolean isEven(int n) {
        return (n & 1) != 1;
    }
C2:
static int singleNumber(int[] arr) {
        if(arr == null) return 0;
        int answer = 0;
        for(int num : arr) {
            answer = answer ^ num;
        }
        return answer;
    }

C3:
static int missingNumber(int[] arr) {
        if(arr == null || arr.length == 0) return 0;
        int missingNumber = 0;
        for(int i = 0; i < arr.length ; i++) {
            missingNumber = missingNumber ^ i ^ arr[i];
        }
        missingNumber = missingNumber ^ arr.length;
        return missingNumber;
    }

 */