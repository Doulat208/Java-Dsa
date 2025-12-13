package SlidingWindow;

import java.util.HashMap;

public class MinimumSubstring {

    static int minSubstring(String s, String t){
        int min = 10000;
        HashMap<Character, Integer> tfreq = new HashMap<>();
        for(int i=0; i < t.length(); i++){
            tfreq.put(t.charAt(i), tfreq.getOrDefault(t.charAt(i), 0)+1);
        }

        int i=0;
        int j=0;

        int count = tfreq.size();

        while(j < s.length()){
            if(!tfreq.containsKey(s.charAt(j))){
                j++;
            }else{
                tfreq.put(s.charAt(j), tfreq.get(s.charAt(j))-1);
                if(tfreq.get(s.charAt(j)) == 0){
                    count--;
                }

                if(count == 0){
                    while (count ==  0) {
                        if(tfreq.containsKey(s.charAt(i))){
                            tfreq.put(s.charAt(i), tfreq.get(s.charAt(i))+1);
                            if(tfreq.get(s.charAt(i)) > 0){
                                count++;
                            }
                        }
                        i++;
                    }
                    min = Math.min(min, j-i+2);
                }
                j++;


            }
        }

        return min;
    }
    public static void main(String[] args) {
        String s = "totoataaatt";
        String t = "tattt";
        System.out.println(minSubstring(s, t));
    }
}
