package StringManipulation;

import java.util.ArrayList;
import java.util.List;

public class permutation {
    public static void main(String[] args) {
        // perm("", "abc");
        List<String> ans = perm2("", "abc");
        System.out.println(ans);
    }

    static void perm(String p, String up){
        if(up.isEmpty()){
            System.out.println(p);
            return;
        }

        char ch = up.charAt(0);

        for(int i=0; i <= p.length(); i++){
            String s = p.substring(0, i);
            String e = p.substring(i,p.length());
            perm(s+ch+e, up.substring(1));
        }
    }

    static List<String> perm2(String p, String up){
        if(up.isEmpty()){
            ArrayList<String> res = new ArrayList<>();
            res.add(p);
            return res;
        }

        char ch = up.charAt(0);

        ArrayList<String> res =  new ArrayList<>();

        for(int i=0; i <= p.length(); i++){
            String s = p.substring(0, i);
            String e = p.substring(i, p.length());
            res.addAll(perm2(s+ch+e, up.substring(1)));
        }

        return res;
    }
}
