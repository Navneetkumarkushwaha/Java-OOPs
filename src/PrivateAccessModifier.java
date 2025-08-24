public class PrivateAccessModifier {
    private String fname ="John";
    private String lname="Doe";

    public static void main(String[] args) {
        PrivateAccessModifier obj = new PrivateAccessModifier();
        System.out.println("Fname :- "+obj.fname);
        System.out.println("Lname :- "+obj.lname);

    }
}
