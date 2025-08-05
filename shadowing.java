public class shadowing {
    static int x =90;
    public static void main(String_example[] args) {
        System.out.println(x); // the upper variable x
        int x= 40;
        System.out.println(x); // 40 the local main variable
        print();
    }

    static void print(){
        System.out.println(x); // the upper variable x
    }
}
