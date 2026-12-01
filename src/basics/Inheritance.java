package basics;
class Animal {

    String name;

    void eat() {
        System.out.println("Animal is eating");
    }
    Animal(String name) {
        this.name = name;
        System.out.println(name + " constructor called");
    }
}

class Dog extends Animal {

    void bark() {
        System.out.println("Dog is barking");
    }
    Dog(String name) {
        super(name);
        System.out.println("Dog constructor called");
    }
}
public class Inheritance {
    public static void main(String[] args) {
        Dog d = new Dog("Tommy");
Animal a = new Animal("animal");
       // d.eat();  // Inherited from Animal

       // d.bark(); // Defined inside Dog

    }
}
