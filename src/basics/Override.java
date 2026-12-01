package basics;

class Animals {

    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Dogs extends Animals {

@java.lang.Override
    void sound() {
        System.out.println("Dog barks");
    }
}
public class Override {
    public static void main(String[] args) {
        Dogs d = new Dogs();
        d.sound();
    }
}
