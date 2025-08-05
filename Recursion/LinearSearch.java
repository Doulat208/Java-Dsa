package Recursion;

import java.util.ArrayList;

public class LinearSearch {
    public static void main(String[] args) {
        int[] arr = {1,5,3,4,5,5,6,7};
        // System.out.println(search(arr, 1, 0));
        System.out.println(findIndex(arr, 5, 0));

        // findAllIndex(arr, 5, 0);
        // System.out.println(list);

        // System.out.println(findAllIndex(arr, 5, 0,list));
        System.out.println(findAllIndex2(arr, 5, 0));

    }

    static  boolean search(int[] arr,int target, int i){
        if(i == arr.length){
            return false;
        }
        return arr[i] == target || search(arr, target, i+1);
    }

    static  int findIndex(int[] arr,int target, int i){
        if(i == arr.length){
            return -1;
        }else if(arr[i] == target){
            return i; 
        }else {
            return findIndex(arr, target, i+1);
        }
    }

    
    static ArrayList<Integer> list = new ArrayList<>();
    static  void findAllIndex(int[] arr,int target, int i){
        if(i == arr.length){
            return;
        }else if(arr[i] == target){
            list.add(i);
        }
        findAllIndex(arr, target, i+1);
    }

    // Return a list of the indexes
    static  ArrayList<Integer> findAllIndex(int[] arr,int target, int i, ArrayList<Integer> list){
        if(i == arr.length){
            return list;
        }
        if(arr[i] == target){
            list.add(i);
        }
        return findAllIndex(arr, target, i+1, list);
    }

    // Create and return the list inside the  body
    static  ArrayList<Integer> findAllIndex2(int[] arr,int target, int i){
        ArrayList<Integer> list = new ArrayList<>();
        if(i == arr.length){
            return list;
        }
        if(arr[i] == target){
            list.add(i);
        }
        ArrayList<Integer> ans = findAllIndex2(arr, target, i+1); // Save the item of below function list
        list.addAll(ans);  // Add it to the current list

        return list;  // Return the list
    }
}
