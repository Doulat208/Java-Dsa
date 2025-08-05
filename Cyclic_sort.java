import java.util.Arrays;

public class Cyclic_sort {
     public static void main(String_example[] args) {
        int[] arr = {4,3,2,7,8,2,3,1};
        cyclic(arr);
        System.out.println(Arrays.toString(arr));
    }

    public static void cyclic(int[] arr){
        int i=0;
        while(i<arr.length){
            int correct = arr[i] - 1;
            if(arr[i] != arr[correct]) {
                swap(arr, i, correct);
            }
            else{
                i++;
            }
        }
    }
    // public static int getMaxIndex(int[] arr, int start, int end){
    //     int max = start;
    //     for(int i=start; i <= end; i++){
    //         if(arr[max] < arr[i]) max = i;
    //     }
    //     return max;
    // }

    public static void swap(int[] arr, int first, int second){
        int temp = arr[first];
        arr[first] = arr[second];
        arr[second] = temp;
    }
}
