import java.util.ArrayList;
import java.util.Scanner;

public class Dimentional_ArrayList {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<ArrayList<Integer>> list = new ArrayList<>(5);

        //Fo initialisation of ArrayList where 3 array list create within an arraylist
        for (int i = 0; i < 3; i++) {
            list.add(new ArrayList<>(i));
        }

        //get input for array list using index values
        for (int i = 0; i <3; i++) {
            for (int j = 0; j < 3; j++) {
                list.get(i).add(sc.nextInt());
            }
        }

        // output of array list
        System.out.println(list);

        //output by indexes
        for (int i = 0; i <3; i++) {
                System.out.println(list.get(i));
        }


        for (int i = 0; i <3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.println(list.get(i));

            }
        }

    }
}
