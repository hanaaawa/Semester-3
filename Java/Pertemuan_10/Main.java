package Pertemuan_10;

public class Main {
    public static void main(String[] args) {

        Animal[] Hewan = {
            new Animal(),
            new Cat(),
            new Tiger(),
            new Dog()
        };

        for (Animal a : Hewan) {
            a.animalSound();
        }
    }
}