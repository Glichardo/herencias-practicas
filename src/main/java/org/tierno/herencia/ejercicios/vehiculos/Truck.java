package org.tierno.herencia.ejercicios.vehiculos;

import java.util.Objects;

public class Truck extends Vehicle{

    private int axles;

    public Truck(int kilometres, String license, int axles) {
        super(kilometres, license);
        this.axles = axles;
    }

    public int getAxles() {
        return axles;
    }

    public void setAxles(int axles) {
        this.axles = axles;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Truck truck = (Truck) o;
        return axles == truck.axles;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), axles);
    }

    @Override
    public void showInfo(){
        System.out.println("Este camión tiene " + getKilometres() + "km, su matrícula es " + getLicense() + " y tiene " + axles + " ejes");
    }
}
