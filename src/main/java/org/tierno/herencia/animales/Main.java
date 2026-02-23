package org.tierno.herencia.animales;

public class Main {

    public static void main(String[] args) {
        Lion leon = new Lion(32, "leonardo", "sabana");
        Dog perro = new Dog(43, "alcachofa", "rodri");

        leon.sleep();
        perro.sleep();

        leon.roar();
        perro.bark();

        leon.saySomething();
        perro.saySomething();

        leon.sleep();

        Ficus ficus = new Ficus(10, 5, "Silvestre");
        Vegetable vegetable = new Vegetable(4, 7);

        // Animal animal = new Animal(23, "cacao"); No compila porque es abstracto, Vegetable no

        perro.info();

    }

}
