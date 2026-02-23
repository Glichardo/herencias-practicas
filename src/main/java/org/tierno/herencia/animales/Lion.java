package org.tierno.herencia.animales;

public class Lion extends Animal{
    private String jungleName;

    public Lion(int age, String name, String jungleName) {
        super(age, name);
        this.jungleName = jungleName;
    }

    public String getJungleName() {
        return jungleName;
    }

    public void setJungleName(String jungleName) {
        this.jungleName = jungleName;
    }

    public void roar(){
        System.out.println("grr");
    }

    @Override
    public void saySomething(){
        System.out.println("soy el león de " + jungleName);
    }

    @Override
    public final void sleep(){
        System.out.println("El león " + getName() + " esta dormido");
    }

    @Override
    public void info(){
        System.out.println(getName() + " es un leon de la " + jungleName);
    }
}
