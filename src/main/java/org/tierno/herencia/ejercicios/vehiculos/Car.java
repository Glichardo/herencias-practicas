package org.tierno.herencia.ejercicios.vehiculos;

import java.util.Objects;

public class Car extends Vehicle{

    private int doors;
    private int horsepower;

    public Car(int kilometres, String license, int doors, int horsepower) {
        super(kilometres, license);
        this.doors = doors;
        this.horsepower = horsepower;
    }

    public int getDoors() {
        return doors;
    }

    public void setDoors(int doors) {
        this.doors = doors;
    }

    public int getHorsepower() {
        return horsepower;
    }

    public void setHorsepower(int horsepower) {
        this.horsepower = horsepower;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Car car = (Car) o;
        return doors == car.doors && horsepower == car.horsepower;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), doors, horsepower);
    }

    @Override
    public void showInfo(){
        System.out.println("Este coche tiene " + getKilometres() + "km, su matrícula es " + getLicense() + ", tiene " + doors + " puertas y tiene " + horsepower + "cv.");
    }
}
