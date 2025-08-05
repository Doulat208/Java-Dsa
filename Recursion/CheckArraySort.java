package Recursion;

public class CheckArraySort {
    public static void main(String[] args) {
        int[] arr = {5};
        System.out.println(check(arr, 0));
    }

    public static boolean check(int[] arr,int i){
        if(i == arr.length-1){
            return true;
        }

        return arr[i] <= arr[i+1] && check(arr, i+1);
    }
}
