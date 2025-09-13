package oops.staticExample;


public class Main {
    public static void main(String[] args) {
        
        Human doulat = new Human(22, "Doulat", 18000, true);
        Human krishna = new Human(21, "Krishna", 18000, false);
    
        System.out.println(Human.population);
 
        Human s = new Human(0, null, 0, false);

        System.out.println(Human.population);


        // This two obj1 & obj2 both have same reference means they pointing to the same object
        SingletonClass obj1 = SingletonClass.getInstance();
        SingletonClass obj2 = SingletonClass.getInstance();


    }

}
