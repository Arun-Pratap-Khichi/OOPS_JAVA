package pack;
 

abstract class A{A(){}}
abstract class B{
    void x(){

    }
}

class C extends  A{}

  interface A1{  }      
 interface  B1{
    void x();
 }
 
 class AB1 implements A1,B1{
   public void x()
    {
        System.out.println("hello");
    }
 }

                                             
public class Z {
     public static void m1(int x)
      {
         System.out.print(x);
      }
   public static void main(String[] args) {

      m1(5);
      m1('a');

   //  B1 object1 = new AB1();
   //  A1 object2 = new AB1();
   //  C object3 = new C();
   //  object1.x();
    System.out.println("hi");
   }
}
