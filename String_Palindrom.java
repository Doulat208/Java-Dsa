public class String_Palindrom {
    public static void main(String[] args) {
        String str = "";
        System.err.println(isPalindrom(str));
    }

    static boolean isPalindrom(String str){
        str = str.toLowerCase();
        int start = 0;
        int end = str.length() - 1;
        while (start <= end){
            if(str.charAt(start) != str.charAt(end)) {
                return false;
            }
            start++;
            end--;
        }
        return true;
    }
}
