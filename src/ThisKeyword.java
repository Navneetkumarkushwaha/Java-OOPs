public class ThisKeyword {
    int x;
    //constructor with one parameter x
    public ThisKeyword(int x) {
        this.x = x;   // refers to the class variable x.
    }
    public static void main(String[] args) {
        ThisKeyword obj = new ThisKeyword(5);
        System.out.println("Value of :- "+obj.x);
    }
}
