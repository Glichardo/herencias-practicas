package org.tierno.herencia.animales;

public class Vegetable extends LivingBeing{

    protected int size;

    public Vegetable(int age, int size) {
        super(age);
        this.size = size;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    @Override
    public void info(){
        System.out.println("Es un vegetal de " + age + " años");
    }

    public void grow(){
        System.out.println("Vegetal esta creciendo");
        size = size + 1;
    }
}
