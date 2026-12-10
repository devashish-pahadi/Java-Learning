import java.util.Arrays;

public class SelectionSort {
    static void main(String[] args) {
        int[] arr = {5, 1, 4, 2, 3};
        sorting(arr);
        System.out.println(Arrays.toString(arr));
    }

    static void sorting(int[] arr){

        for (int i = 0; i <= arr.length-2; i++) {
            int mini = i;
            for (int j = i; j <= arr.length-1; j++) {
                if(arr[j] < arr[mini]) mini = j;
            }
            swap(arr,i, mini);
        }
    }
    static void swap(int[] arr,int num1,int num2){
        int temp = arr[num1];
        arr[num1] = arr[num2];
        arr[num2] = temp;
    }

}
