import java.util.Arrays;

public class Insertion_sort {
    public static void main(String_example[] args) {
        int[] arr = {};
        insertion(arr);
        System.out.println(Arrays.toString(arr));
    }

    public static void insertion(int[] arr){
        for(int i = 0; i< arr.length -1; i++){
            for(int j=i+1; j>0; j--){
                if(arr[j] < arr[j-1]){
                    swap(arr, j, j-1);
                }else{
                    break;
                }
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
