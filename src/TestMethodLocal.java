class Outer3{
    void outerMethod(){
        class Inner{
            void innerMethod(){
                System.out.println("Hello from Method-local Inner Class");
            }
        }
        Inner inner = new Inner(); // can only use here
        inner.innerMethod();
    }
}

public class TestMethodLocal {
    public static void main(String[] args) {
        Outer3 outer = new Outer3();
        outer.outerMethod();
    }
}
