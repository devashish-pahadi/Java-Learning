import java.util.ArrayList;
import java.util.Arrays;

public class MergeSort {
    public static void main(String[] args) {
        Integer[] arr = {3, 4, 1, 2, 5};
        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(arr));
        mergeSort(list, 0, list.size()-1);
        System.out.println(list);
    }

    static void mergeSort(ArrayList<Integer> list, int low, int high){
        if(low>=high) return;
        int mid = low + (high-low)/2;
        mergeSort(list, low, mid);
        mergeSort(list,mid+1, high);
        merge(list, low, mid, high);
    }

    static void merge(ArrayList<Integer> list, int low, int mid, int high){
        ArrayList<Integer> temp = new ArrayList<>(high+1);
        int left = low;
        int right = mid+1;
        while(left<=mid && right<=high) {
            if(list.get(left) <= list.get(right)) {
                temp.add(list.get(left));
                left++;
            }else{
                temp.add(list.get(right));
                right++;
            }
        }
        while(left<=mid){
            temp.add(list.get(left));
            left++;
        }
        while(right<=high) {
            temp.add(list.get(right));
            right++;
        }
        for(int i = low; i<=high; i++){
            list.set(i, temp.get(i-low));
        }
    }
}
