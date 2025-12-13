package SlidingWindow;

import java.util.HashMap;

public class PickToys {

    static int maxToys(String str){
        char[] arr = str.toCharArray();
        int max = 0;
        HashMap<Character, Integer> hm = new HashMap<>();
        int i=0;
        int j = 0;
        while(j < arr.length){
            hm.put(arr[j], hm.getOrDefault(arr[j], 0)+1);

            while(hm.size() > 2){
                if(hm.get(arr[i]) > 1){
                    hm.put(arr[i], hm.get(arr[i])-1);
                }else{
                    hm.remove(arr[i]);
                }
                i++;
            }
            
            max = max < j-i+1 ?j-i+1 : max;
            j++;
        }
        return max;
    }
    public static void main(String[] args) {
        String str = "aaccab";
        System.out.println(maxToys(str));
    }
}
