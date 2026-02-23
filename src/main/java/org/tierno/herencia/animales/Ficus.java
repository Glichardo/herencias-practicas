package org.tierno.herencia.animales;

public class Ficus extends Vegetable{

    private String type;

    public Ficus(int age, int size, String type) {
        super(age, size);
        this.type = type;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
