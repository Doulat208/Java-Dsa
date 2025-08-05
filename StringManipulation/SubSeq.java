package StringManipulation;

import java.util.ArrayList;

public class SubSeq {

    public static void main(String[] args) {
        subSeq("", "abcd");
        // ArrayList<String> set = subSeqRet("", "abc");
        // System.out.println(set);
        // subSeqAscii("", "ab");
        // ArrayList<String> set = subSeqAsciiRet("", "abc");
        // System.out.println(set);
    }
    
    

    static void subSeq(String p, String up){
        if(up.isEmpty()){
            System.out.println(p);
            return;
        }

        // For geting a char
        char ch = up.charAt(0);

        // For ignore the char
        subSeq(p, up.substring(1));
        
        
        // For add the char with it 
        subSeq(p+ch, up.substring(1));
        
    }

    static ArrayList<String> subSeqRet(String p, String up){
        if(up.isEmpty()){
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }

        // For geting a char
        char ch = up.charAt(0);
        
        // For add the char with it 
        ArrayList<String> left = subSeqRet(p+ch, up.substring(1));
        
        // For ignore the char
        ArrayList<String> right = subSeqRet(p, up.substring(1));

        left.addAll(right);
        return left;
        
    }


    static void subSeqAscii(String p, String up){
        if(up.isEmpty()){
            System.out.println(p);
            return;
        }

        // For geting a char
        char ch = up.charAt(0);

        // For ignore the char
        subSeq(p, up.substring(1));
        
        
        // For add the char with it 
        subSeq(p+ch, up.substring(1));

        // For ASCII
        subSeq(p + (ch+0), up.substring(1));
        
    }

    static ArrayList<String> subSeqAsciiRet(String p, String up){
        if(up.isEmpty()){
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }

        // For geting a char
        char ch = up.charAt(0);
        
        // For add the char with it 
        ArrayList<String> first = subSeqAsciiRet(p+ch, up.substring(1));
        
        // For ignore the char
        ArrayList<String> second = subSeqAsciiRet(p, up.substring(1));

        // For Ascii vlue
        ArrayList<String> third = subSeqAsciiRet(p+ (ch+0), up.substring(1));

        first.addAll(second);
        first.addAll(third);
        return first;
        
    }
}
