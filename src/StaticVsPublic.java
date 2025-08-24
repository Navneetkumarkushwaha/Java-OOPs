public class StaticVsPublic {
    // static method
    static void myMethod(){
        System.out.println("Hello World");
    }

    //Public method
    public void myPublicMethod(){
        System.out.println("PublicMethod");
    }

    //Main
    public static void main(String[] args) {
        myMethod(); // call the static method
        StaticVsPublic myObj = new StaticVsPublic(); // Create an object of Main
        myObj.myPublicMethod(); // Call the public method on the object
    }

}
