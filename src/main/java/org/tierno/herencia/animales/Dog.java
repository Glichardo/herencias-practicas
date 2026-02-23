package org.tierno.herencia.animales;

public class Dog extends Animal{
    private String owner;

    public Dog(int age, String name, String owner) {
        super(age, name);
        this.owner = owner;
    }

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public void bark(){
        System.out.println("guau");
    }

    @Override
    public void saySomething(){
        System.out.println("mi dueño es " + owner);
    }

    @Override
    public void info(){
        System.out.println(getName() + " es el perro de " + owner);
    }
}
