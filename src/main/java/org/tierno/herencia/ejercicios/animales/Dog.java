package org.tierno.herencia.ejercicios.animales;

import java.util.Objects;

public class Dog extends Animal{

    private String breed;

    public Dog(int age, String breed) {
        super(age);
        this.breed = breed;
    }

    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Dog dog = (Dog) o;
        return Objects.equals(breed, dog.breed);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(breed);
    }

    //metodos

    public void talk(){
        System.out.println("guau guau");
    }

    public void showInfo(){
        System.out.println("Este perro tiene " + getAge() + " y es de la raza " + breed);
    }
}
