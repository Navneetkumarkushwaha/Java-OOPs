class Outer {
    private String message = "Hello from Outer class";

    class Inner {
        void display() {
            System.out.println(message); // can access outer private members
        }
    }
}

public class TestInner {
    public static void main(String[] args) {
        Outer outer = new Outer();
        Outer.Inner inner = outer.new Inner(); // create inner object
        inner.display();
    }
}
