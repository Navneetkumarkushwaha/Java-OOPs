class Vehicle1 {
    String type = "Vehicle";
}

class Car extends Vehicle1 {
    String type = "Car";

    void display() {
        System.out.println(type);       // refers to Car's variable
        System.out.println(super.type); // refers to Vehicle's variable
    }
}

public class TestSuper1 {
    public static void main(String[] args) {
        Car c = new Car();
        c.display();
    }
}
