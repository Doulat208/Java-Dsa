import java.util.Scanner;

public class Grade {
    public static void main(String_example[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the marks one by another: /n");
        int[] marks = new int[5];
        int sum = 0;
        for (int i = 0; i < 5; i++) {
            marks[i]= input.nextInt();
//            System.out.println(marks[i]);
            sum = sum + marks[i];
        }
        System.out.println("Total Mark Of student: "+sum);
        int per = (sum*100)/500;
        System.out.println("Persentage Of a Student: "+per);

        if (per >= 60) {
            System.out.println("The student has score first division");
        } else if (per >= 45) {
            System.out.println("The student has score second division");
        } else if (per >= 30) {
            System.out.println("The student has score third division");
        }else {
            System.out.println("The student has Failed the exam");
        }
        input.close();

    }
}
