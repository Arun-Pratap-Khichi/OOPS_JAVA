class Animal {
   void sound() {
       System.out.println("Animals make sounds");
   }
}

class Dog extends Animal {
   @Override void sound()
    {
      System.out.println("Animal not make sound");
    }
}

public class arun {
   public static void main(String[] args) {
       Animal myAnimal = new Dog(); // Parent reference, Child object
       myAnimal.sound(); // Calls overridden method in Dog class
   }
}
