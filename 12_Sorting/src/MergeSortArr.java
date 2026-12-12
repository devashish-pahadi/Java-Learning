import java.util.Arrays;

public class MergeSortArr {
    public static void main(String[] args) {
        int[] arr = {38, 27, 43, 10};
        mergeSort(arr);
        System.out.println(Arrays.toString(arr)); // [10, 27, 38, 43]
    }

    static void mergeSort(int[] arr) {
        if (arr.length < 2) return;
        int[] temp = new int[arr.length];   // allocated once
        sort(arr, temp, 0, arr.length - 1);
    }

    static void sort(int[] arr, int[] temp, int low, int high) {
        if (low >= high) return;
        int mid = low + (high - low) / 2;
        sort(arr, temp, low, mid);
        sort(arr, temp, mid + 1, high);
        merge(arr, temp, low, mid, high);
    }

    static void merge(int[] arr, int[] temp, int low, int mid, int high) {
        int left = low, right = mid + 1, k = low;

        while (left <= mid && right <= high) {
            if (arr[left] <= arr[right]) temp[k++] = arr[left++];  // <= keeps it stable
            else temp[k++] = arr[right++];
        }
        while (left <= mid)   temp[k++] = arr[left++];
        while (right <= high) temp[k++] = arr[right++];

        for (int i = low; i <= high; i++) arr[i] = temp[i];
    }
}


