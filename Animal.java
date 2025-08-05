public class Animal {
    public void eat(){
        System.out.println("I am eating");
    }
    public static void main(String args[]){
        System.out.println("1");
        Animal buzo=new Animal();
        buzo.eat(); //object k name k through refrence variable k through eat method ko call krwayge
        buzo.run();

        Birds sp=new Birds();
        sp.fly();

        //we can also do  it
        Animal aa=new Animal();
        aa.eat();
        aa.run();
        
    }
        public void run(){
        System.out.println("I am running");
        }  

        static class Birds{
             void fly(){
            System.out.println("I am flying");
            }
        }
}
