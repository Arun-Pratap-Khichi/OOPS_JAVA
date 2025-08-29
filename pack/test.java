package pack;
abstract class Vehicle {  
    abstract void start(); 
    void stop() { 
        System.out.println("Vehicle stopped.");
    }
}
class Car extends Vehicle {  
    void start() {  
        System.out.println("Car is starting...");
    }
   void stop() { 
       System.out.println("Vehicle not stopped.");
   }
}
public class test {
    public static void main(String[] args) {
        System.out.println("i m testing classes");
        Car myCar = new Car();
       myCar.start();  
        myCar.stop();
    }
}
