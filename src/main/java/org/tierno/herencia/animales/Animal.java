package org.tierno.herencia.animales;

import lombok.AllArgsConstructor;
import lombok.Data;

public abstract class Animal extends LivingBeing{
    private String name;

    public Animal(int age, String name) {
        super(age);
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void eat(){
        System.out.println("Estoy comiendo");
    }

    public void sleep(){
        System.out.println(name + " está durmiendo");
    }

    public abstract void saySomething();

    @Override
    public void grow(){
        System.out.println(name + " esta creciendo");
    }
}
