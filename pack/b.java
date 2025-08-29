package pack;

class A {
    private String name = "John"; // Private variable

    private void display() { // Private method
        System.out.println("Name: " + name);
    }

    void accessDisplay() { // Public method to access private method
        display();
    }
}

public class b {


    public static void main(String[] args) {
        A p = new A();
       //  int name = 5;
        // System.out.println(p.name);  // ❌ Error: Cannot access private variable
        // p.display();                 // ❌ Error: Cannot access private method
        p.accessDisplay(); // ✅ Correct way to access private method
    }

}

