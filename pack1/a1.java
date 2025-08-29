package pack1; 

interface Animal{
   void makesound();
   void eating();
}

 abstract class Dog implements Animal {
      public  void makesound()
      {
         System.out.println("Dog is barking through implement class");
      }
   
}

class subDog extends Dog{
   public void eating(){};
   
}

public class a1{
   public static void main(String[] args) {
     // Dog d = new Dog();
     // d.makesound();
     // d.eating();
   }
}


// public class a1 {
//    a obj = new a();
//    public static void main(String[] args) {
//     a obj = new a();
//     obj.num();
//     System.out.println(obj.num());
//    }

// }
   
