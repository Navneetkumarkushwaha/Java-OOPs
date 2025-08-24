abstract class Shape1 {
    abstract void draw();  // abstract method (no body)

    void info() {          // concrete method
        System.out.println("All shapes have dimensions.");
    }
}
class Circle1 extends Shape1 {
    void draw() {
        System.out.println("Drawing a Circle.");
    }
}
class Rectangle1 extends Shape1 {
    void draw() {
        System.out.println("Drawing a Rectangle.");
    }
}
public class TestAbstraction {
    public static void main(String[] args) {
        Shape1 s;

        s = new Circle1();
        s.draw();   // Circle's implementation
        s.info();

        s = new Rectangle1();
        s.draw();   // Rectangle's implementation
        s.info();
    }
}
