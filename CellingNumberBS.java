// import java.util.*;

public class CellingNumberBS {
    public static void main(String_example[] args) {
        int[] arr= {1, 3, 5, 7, 9, 44, 66, 77, 84, 88};
        // int[] arr= {88, 84, 77 , 66, 44, 9, 7,6, 3,1};
        int target = 88 ;
        int ans = seacrchCelling(arr, target);
        System.out.println(ans);
    }
    
    static int seacrchCelling(int[] arr, int target){
        int start = 0;
        int end = arr.length-1;

        boolean b = arr[start] < arr[end];
        
            // For Assending order array..
            while(start <= end){
                // int mid = (start + end ) / 2; // it might be a biger integer than int
                int mid = start + (end -start) /2 ;

                if (arr[mid] == target){
                    return arr[mid];
                }
                
                if(b){
                    if(target < arr[mid]){
                        end = mid -1;
                    }else{
                        start = mid +1;
                    }
                }else{
                    if(target > arr[mid]){
                        end = mid -1;
                    }else{
                        start = mid +1;
                    }
                }
            }
            // System.out.println(arr[start]+","+arr[end]);
            if(b){
                return arr[start];
            }else{
                return arr[end];
            }
    }
    
}
