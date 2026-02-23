package org.tierno.herencia.ejercicios.animales;

import java.util.Objects;

public class Pig extends Animal{

    private String food;

    public Pig(int age, String food) {
        super(age);
        this.food = food;
    }

    public String getFood() {
        return food;
    }

    public void setFood(String food) {
        this.food = food;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Pig pig = (Pig) o;
        return Objects.equals(food, pig.food);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), food);
    }

    //metodos

    public void talk(){
        System.out.println("oink oink");
    }

    public void showInfo(){
        System.out.println("este cerdo tiene " + getAge() + " años y come " + food);
    }
}
