abstract class greeting{
    abstract void greet();
}
public class TestAnonymous {
    public static void main(String[] args) {
        greeting g =  new greeting(){
            @Override
            void greet() {
                System.out.println("Hello from Anonymous Inner Class");
            }
        };
        g.greet();
    }
}
