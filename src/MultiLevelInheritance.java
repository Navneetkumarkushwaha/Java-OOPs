class AnimalClass {
    void eat() {
        System.out.println("eating...");
    }
}

class DogClass extends AnimalClass {
    void bark() {
        System.out.println("barking...");
    }
}

class Puppy extends DogClass {
    void weep() {
        System.out.println("weeping...");
    }
}

public class MultiLevelInheritance {
    public static void main(String[] args) {
        Puppy p = new Puppy();
        p.eat();   // from Animal
        p.bark();  // from Dog
        p.weep();  // from Puppy
    }
}
