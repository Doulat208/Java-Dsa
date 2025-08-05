import java.util.ArrayList;

public class String_example {
    public static void main(String[] args) {
        // String a = "Doulat";
        // String b = "Doulat";
        // String n = a;
        // // Here a and b both refer to same object in heap memory inside the pool 
        // System.out.println(a==b); // return True
        // System.out.println(a==n); // return True

        // // but by using new create we can create diffrent object of same values in memory ouside the pool
        // String c= new String("Doulat");
        // String d= new String("Doulat");

        // System.out.println(c==d); // return False

        // // But by using .equals() method we can check the values
        // System.out.println(c.equals(d));// return true

        // charAt() 
        // System.out.println(a.charAt(0));        
        // System.out.println(b.charAt(4));  
        
        // Opertaors
        System.out.println('a'+'b');
        System.out.println("a"+"b");
        System.out.println('a'+ 3);
        System.out.println((char)('a'+ 3));
        System.out.println("abc"+'b');
        System.out.println("abc"+5);

        System.out.println("Doulat" + new ArrayList<>());
        System.out.println("Doulat" + new Integer(10));

        String ans = new Integer(10) + "" + new ArrayList<>();
        System.out.println(ans);


    }

    public boolean isEmpty() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'isEmpty'");
    }

    public int length() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'length'");
    }

    public char charAt(int i) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'charAt'");
    }
}
