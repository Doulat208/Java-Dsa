package StringManipulation;

import java.util.ArrayList;

public class PhonePad {
    public static void main(String[] args) {
        // pad("", "12");
        System.out.println(padRet("", "12"));
    }

    static void pad(String p, String up){
        if(up.isEmpty()){
            System.out.println(p);
            return;
        }

        int digit = up.charAt(0) - '0'; // this will convert 2 into 2

        for(int i= (digit -1 ) * 3; i < digit * 3; i++){
            char ch = (char) ('a' + i);
            pad(p + ch , up.substring(1));
        }
    }
    
    static ArrayList<String> padRet(String p, String up){
        if(up.isEmpty()){
            ArrayList<String> res = new ArrayList<>();
            res.add(p);
            return res;
        }

        int digit = up.charAt(0) - '0'; // this will convert 2 into 2

        ArrayList<String> res = new ArrayList<>();

        for(int i= (digit -1 ) * 3; i < digit * 3; i++){
            char ch = (char) ('a' + i);
            res.addAll(padRet(p + ch , up.substring(1)));
        }

        return res;
    }
}
