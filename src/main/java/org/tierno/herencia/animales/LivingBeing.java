package org.tierno.herencia.animales;

public abstract class LivingBeing {

    protected int age;

    public LivingBeing(int age) {
        this.age = age;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public abstract void grow();

    public abstract void info();
}
