

public class String_Method {
    public static void main(String[] args) {
        
        // String name = "Doulat Biswal";
        // name.valueOf(1)
        // System.out.println(name.toCharArray());
        // System.out.println(Arrays.toString(name.toCharArray()));

        // System.out.println("length : "+name.length());
        // System.out.println("lowercase : "+name.toLowerCase());
        // System.out.println("Uppercase : "+name.toUpperCase());
        // System.out.println("Chr at 5 : "+name.charAt(5)); // give the char vakue at that index
        // System.out.println("Index of a : "+name.indexOf('a'));  // give char first index
        // System.out.println("Index of a : "+name.lastIndexOf('a'));  // give char last index
        // System.out.println("strip method : "+"   Doulat Biswal    ".strip());  //remove the extra spaces of both the end

        String myStr = "Split a string by spaces, and also punctuation.";
        String regex = "[,\\.\\s]";
        String[] myArray = myStr.split(regex);
        for (String s : myArray) {
            System.out.println(s);
        }

    }
}

