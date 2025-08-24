class Outer1{
    static String greeting = "Welcome to static Nested Class";
    static class Inner{
        void show(){
            System.out.println(greeting);
        }
    }
}

public class TestStaticInner {
    public static void main(String[] args) {
        Outer1.Inner i =  new Outer1.Inner();// no need of Outer object
        i.show();
    }
}
