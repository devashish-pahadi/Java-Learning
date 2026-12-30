package com.dev;

public class Operators {
    public static void main(String[] args) {
        int[] arr = {};
        System.out.println(countOdd(arr));
    }
    static int largest(int a, int b, int c) {
        if(a > b && a > c){
            return a;
        }else if(b > c){
            return b;
        }else return c;
    }
    static boolean isLeapYear(int year) {
        return year % 400 == 0 || (year % 4 == 0 && year % 100 != 0);

    }
    static int countOdd(int[] arr) {
        if(arr == null || arr.length == 0) return 0;
        int count = 0;
        for(int num : arr) {
            if(num % 2 != 0) count ++;
        }
        return count;
    }
}
/*
--------------------------NOTES-----------------------
| Category | Operators |
|---|---|
| Arithmetic | `+` `-` `*` `/` `%` |
| Unary | `+` `-` `++` `--` `!` `~` |
| Relational | `<` `>` `<=` `>=` |
| Equality | `==` `!=` |
| Logical | `&&` `\|\|` `!` |
| Assignment | `=` `+=` `-=` `*=` `/=` `%=` |
| Bitwise | `&` `\|` `^` `~` |
| Shift | `<<` `>>` `>>>` |
| Ternary | `? :` |
| Type comparison | `instanceof` |

\[
a\%b=a-(a/b)\times b
\]

| Priority | Operators |
|---:|---|
| 1 | Postfix `x++`, `x--` |
| 2 | Unary `++x`, `--x`, `!`, `~`, casts |
| 3 | `*`, `/`, `%` |
| 4 | `+`, `-` |
| 5 | `<<`, `>>`, `>>>` |
| 6 | `<`, `<=`, `>`, `>=`, `instanceof` |
| 7 | `==`, `!=` |
| 8 | `&` |
| 9 | `^` |
| 10 | `\|` |
| 11 | `&&` |
| 12 | `\|\|` |
| 13 | `? :` |
| 14 | Assignment operators |

Practical assessment:
Part A:-
Q1: -3, compilation error
Q2: 7, 12
Q3: 10
Q4: 5, true
Q5: 6, false
Q6: 6, 28
Q7: false
Q8: Zero Division error at runtime

Part B:-
Q1:
static boolean isOdd(int n) {
    return n % 2 != 0;
}
Q2:
static boolean isEmpty(int[] arr) {
    return arr == null || arr.length == 0;
}
Q3:
int marks = 35;
if (marks >= 40)
{
    System.out.println("Pass");
} // output is always Pass

Part C:-
Q1:
static int largest(int a, int b, int c) {
        if(a > b && a > c){
            return a;
        }else if(b > c){
            return b;
        }else return c;
    }
Q2:
static boolean isLeapYear(int year) {
        if(year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)){
            return true;
        }else return false;
    }

Q3:
static int countOdd(int[] arr) {
        if(arr == null || arr.length == 0) return 0;
        int count = 0;
        for(int num : arr) {
            if(num % 2 != 0) count ++;
        }
        return count;
    }
 */
