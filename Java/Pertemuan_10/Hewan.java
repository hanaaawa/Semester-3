package Pertemuan_10;
public class Hewan {
    
    class Animal {
    void animalSound() {
        System.out.println("Hewan itu membuat suara");
    }
}

class Cat extends Animal {
    @Override
    void animalSound() {
        System.out.println("Kucing itu berkata: meong meong");
    }
}

class Tiger extends Animal {
    @Override
    void animalSound() {
        System.out.println("Harimau itu berkata: auu awu");
    }
}

class Dog extends Animal {
    @Override
    void animalSound() {
        System.out.println("Anjing itu bersuara: woof woof");
    }
}