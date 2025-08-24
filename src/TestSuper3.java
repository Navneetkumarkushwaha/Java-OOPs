class Person2 {
    Person2(String name) {
        System.out.println("Person constructor: " + name);
    }
}

class Employee extends Person2 {
    Employee(String name, int id) {
        super(name);  // calls Person(String name) constructor
        System.out.println("Employee constructor: ID = " + id);
    }
}

public class TestSuper3 {
    public static void main(String[] args) {
        Employee e = new Employee("Navneet", 101);
    }
}
