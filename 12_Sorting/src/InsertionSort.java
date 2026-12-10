import java.util.Arrays;

public class InsertionSort {
    static void main(String[] args) {
        int[] arr = {5, 1, 4, 2, 3};
        sorting(arr);
        System.out.println(Arrays.toString(arr));
    }

    static void sorting(int[] arr){
        for(int i = 0; i <= arr.length-1; i++){
            int num = i;
            while(num>0 && arr[num]<arr[num-1]){
                swap(arr, num);
                num--;
            }
        }
    }
    static void swap(int[] arr,int num){
        int temp = arr[num];
        arr[num] = arr[num-1];
        arr[num-1] = temp;
    }
}
