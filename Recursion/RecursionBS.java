package Recursion;
public class RecursionBS {
    public static void main(String[] args) {
        int[] arr = {1,2,4,6,7,45,67,89};
        int res = BS(arr, 1, 0, (arr.length-1));
        System.out.println(res);
    }

    static int BS(int[] arr,int target, int start, int end){
        if( start > end){
            return -1;
        }

        int mid = start + (end-start)/2;
        
        if(arr[mid]==target)
            return mid;
        else if(arr[mid] > target)
            return BS(arr, target, start, mid-1);
        else
            return BS(arr, target, mid+1, end);
        
    }
}
