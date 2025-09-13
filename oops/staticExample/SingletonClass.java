package oops.staticExample;

public class SingletonClass {
    
    // We do it private so that no other file can call the Constructor and create objects
    private SingletonClass(){

    }

    // We create a single objet here with static so tha it will create whenever the class is load
    private static SingletonClass instance;

    // we craete a static method which create object if there is none 
    // other wise return the reference of only of object "instance" we have
    public static SingletonClass getInstance(){
        if(instance == null){
            instance = new SingletonClass();
        }

        return instance;
    }
}
