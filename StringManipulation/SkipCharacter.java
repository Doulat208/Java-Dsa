package StringManipulation;

public class SkipCharacter {
    public static void main(String[] args) {
        // skip("", "abccad");
        // System.out.println(skip("abccad"));
        // System.out.println(skipApple("apple","abccadapplebchf"));
        System.out.println(skipAppNotApple("abccadappbchf"));
        
    }

    static void skip(String p, String up){
        if(up.isEmpty()){

            
            System.out.println(p);
            return;
        }

        char ch = up.charAt(0);
        if(ch == 'a'){
            skip(p, up.substring(1));
        }else{
            skip(p+ch, up.substring(1));
        }
    }

    static String skip(String up){
        if(up.isEmpty()){
            return "";
        }

        char ch = up.charAt(0);
        
        if(ch == 'a'){
            return skip(up.substring(1));
        }else{
            return ch + skip(up.substring(1));
        }
    }

    static String skipApple(String p, String up){
        if(up.isEmpty()){
            return "";
        }

        // char ch = up.charAt(0);

        if(up.startsWith(p)){
            return skipApple(p,up.substring(3));
        }else{
            return up.charAt(0) + skipApple(p,up.substring(1));
        }
    }


    static String skipAppNotApple(String up){
        if(up.isEmpty()){
            return "";
        }

        // char ch = up.charAt(0);

        if(up.startsWith("app") && !up.startsWith("apple")){
            return skipAppNotApple(up.substring(5));
        }else{
            return up.charAt(0) + skipAppNotApple(up.substring(1));
        }
    }
}
