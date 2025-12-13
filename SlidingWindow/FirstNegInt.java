package SlidingWindow;

import java.util.ArrayList;
import java.util.List;

public class FirstNegInt {
    
    static List<Integer> firstNegInt(int arr[], int k) {
        List<Integer> res = new ArrayList<>();
        List<Integer> l = new ArrayList<>();
        int i=0;
        int j=0;

        while(j < arr.length){
            if(arr[j] < 0) l.add(arr[j]);   // The first line is used for calculation
            if(j-i+1 < k) j++;  // This lisne is used to get the window size then we can mantain it 
            else{
                // here the first part is for finding any ans from the calculation before sliding the window
                if(l.isEmpty()){
                    res.add(0);
                }else{
                    res.add(l.getFirst());
                }

                // Here we remove any calculation for first element before sliding the window
                if(l.contains(arr[i])){
                    l.removeFirst();
                }

                // Here we slide the window by increasing the index of first and last element
                i++;
                j++;
            }
        }
        return res;
    }

    public static void main(String[] args) {
        // int[] arr = {-8,2,3,-6,10};
        int[] arr = {8,-2,3,-6,10};
        int k = 2;
        System.out.println(firstNegInt(arr, k));
    }
}
