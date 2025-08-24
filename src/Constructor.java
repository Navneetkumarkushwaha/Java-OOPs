public class Constructor {
    int modelYear;
    String modelName;

    //constructor
    public Constructor(int modelYear, String modelName){
        this.modelYear = modelYear;
        this.modelName = modelName;
    }

    public static void main(String[] args) {
        Constructor myCar = new Constructor(1, "Car");
        System.out.println(myCar.modelYear);
        System.out.println(myCar.modelName);
    }
}
