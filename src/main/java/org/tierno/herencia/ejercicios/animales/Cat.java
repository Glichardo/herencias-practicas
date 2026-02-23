package org.tierno.herencia.ejercicios.animales;

import java.util.Objects;

public class Cat extends Animal{

    private String color;

    public Cat(int age, String color) {
        super(age);
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Cat cat = (Cat) o;
        return Objects.equals(color, cat.color);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), color);
    }

    //metodos

    public void talk(){
        System.out.println("miau miau");
    }

    public void showInfo(){
        System.out.println("este gato tiene " + getAge() + " años y es de color " + color);
    }
}
