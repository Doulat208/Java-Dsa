import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListExample {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Syntax
        ArrayList<Integer> list = new ArrayList<>(2);

//        list.add(23);
//        list.add(2453);
//        list.add(233);
//        list.add(43);
//        list.add(256);
//
//        System.out.println(list);
//        System.out.println(list.contains(233));  // check if this content that value
//        System.out.println(list.contains(23563));  // check if this content that value
//
//        list.set(0, 99);  // to change the value of an index
//        list.remove(1);  // to remove an index
//        System.out.println(list);
//        list.set(2,99);
//        System.out.println(list);

        // to get input
        for (int i = 0; i < 5; i++) {
            list.add(sc.nextInt());
        }

        // to get item at any index use get()
        for (int i = 0; i <5; i++) {
            System.out.println(list.get(i));
        }

    }
}
