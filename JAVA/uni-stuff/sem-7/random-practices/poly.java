class Animal {
    void sound() {
        System.out.println("Animal makes sound");
    }
}

class Dog extends Animal {
    void sound2() {
        System.out.println("Dog barks");
    }
}

class poly {
    public static void main(String[] args) {
        Animal a = new Dog();
        a.sound();
    }
}
