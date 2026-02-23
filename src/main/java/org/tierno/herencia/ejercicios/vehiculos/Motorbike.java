package org.tierno.herencia.ejercicios.vehiculos;

import java.util.Objects;

public class Motorbike extends Vehicle{

    private int engineSize;

    public Motorbike(int kilometres, String license, int engineSize) {
        super(kilometres, license);
        this.engineSize = engineSize;
    }

    public int getEngineSize() {
        return engineSize;
    }

    public void setEngineSize(int engineSize) {
        this.engineSize = engineSize;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Motorbike motorbike = (Motorbike) o;
        return engineSize == motorbike.engineSize;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), engineSize);
    }

    @Override
    public void showInfo(){
        System.out.println("Esta moto tiene " + getKilometres() + "km, su matricula es " + getLicense() + " y tiene una cilindrada de " + engineSize + "cm³");
    }
}
