package org.tierno.herencia.ejercicios.vehiculos;

import java.util.Objects;

public abstract class Vehicle {

    private int kilometres;
    private String license;

    public Vehicle(int kilometres, String license) {
        this.kilometres = kilometres;
        this.license = license;
    }

    public int getKilometres() {
        return kilometres;
    }

    public void setKilometres(int kilometres) {
        this.kilometres = kilometres;
    }

    public String getLicense() {
        return license;
    }

    public void setLicense(String license) {
        this.license = license;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Vehicle vehicle = (Vehicle) o;
        return kilometres == vehicle.kilometres && Objects.equals(license, vehicle.license);
    }

    @Override
    public int hashCode() {
        return Objects.hash(kilometres, license);
    }

    //metodos

    public void move(int distance){
        System.out.println("Recorridos " + distance + " kilómetros más");
        kilometres = kilometres + distance;
    }

    public abstract void showInfo();
}
