import java.util.Arrays;


public class String_Exp {
    public static void main(String_example[] args) {
        // String message = greet();
        // System.out.println(message);
        // String r = 80+"ram"+'r';
        // System.out.println(r);
        // // int a,b = 20;
        // // System.out.println(a,b); Error

        int[] arr={1,2,3,45,5};
        change(arr);
        System.out.println(Arrays.toString(arr));
        
    }
    // static String greet(){
    //     String greeting = "Good morning";
    //     return greeting;
    // }
    static void change(int[] arr){
        arr[0]=99; // here the same value is changed
    }
}
