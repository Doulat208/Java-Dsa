public class Linear_Search_String {
    public static void main(String_example[] args) {

       String str = "daulat";
//        String_example str = "";
//        char ch = 'a';
        char ch = 'z';
        System.out.println(linersearch(str,ch));

    }
    static boolean linersearch(String str, char target ){
        // if the string is empty
        if (str.isEmpty())  // str.length() == 0
            return false;

        for (int i = 0; i < str.length(); i++) {
            if(target == str.charAt(i))
                return true;
        }
        // if none of the above statement execute

        return false;
    }

}
