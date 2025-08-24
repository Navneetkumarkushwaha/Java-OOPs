class Person{
    protected String fname="John";
    protected String lname="Doe";
}
public class ProtectedAccessModifier extends Person {
    public static void main(String[] args) {
        ProtectedAccessModifier obj=new ProtectedAccessModifier();
        System.out.println("Fname :- "+obj.fname);
        System.out.println("Lname :- "+obj.lname);
    }
}
