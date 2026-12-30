package com.dev;

public class TypeConversionBasic {
    public static void main(String[] args) {
        int[] arr = {};
        System.out.println(calculateAverage(arr));
    }
    static double calculateAverage(int[] arr) {
        int n = arr.length;
        if(arr.length == 0) return 0.0;
        long sum = 0;
        for(int nums : arr) {
            sum += nums;
        }
        return (double) sum/n;
    }
}
/*------------------- Notes ---------------------------
| Operation | Meaning |
|---|---|
| `(int)` | Truncates towards zero for ordinary in-range values |
| `Math.round()` | Rounds to the nearest integer, ties towards positive infinity |
| `Math.floor()` | Rounds down towards negative infinity |
| `Math.ceil()` | Rounds up towards positive infinity |

The 'final' keyword prevents reassignment.
final byte a = 10;
final byte b = 20;
byte c = a + b;

*/
