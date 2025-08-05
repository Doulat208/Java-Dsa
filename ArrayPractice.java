import java.util.Arrays;
import java.util.Scanner;

public class ArrayPractice {
    public static void main(String[] args) {
        int[] arr =  new int[5];
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter numbers\n");
        for (int i = 0; i < 5; i++) {
            arr[i] = sc.nextInt();
        }

//        System.out.println("Output numbers\n");
//        for (int i = 0; i < 5; i++) {
//            System.out.println(arr[i]);
//        }

//        for(int num : arr){  // for every element  in array , print array
//            System.out.println(num+ " "); // here num represent element of array
//        }

        System.out.println(Arrays.toString(arr));

        sc.close();
    }    
}
