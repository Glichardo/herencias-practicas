package org.tierno.herencia.ejercicios.empleados;

import java.util.Objects;

public abstract class Employee {

    private String nif;
    private String name;
    private String surname;
    private int hours;

    public Employee(String nif, String name, String surname, int hours) {
        this.nif = nif;
        this.name = name;
        this.surname = surname;
        this.hours = hours;
    }

    public String getNif() {
        return nif;
    }

    public void setNif(String nif) {
        this.nif = nif;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public int getHours() {
        return hours;
    }

    public void setHours(int hours) {
        this.hours = hours;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return Objects.equals(nif, employee.nif);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(nif);
    }



    //metodos

    public abstract void showInfo();

    public void addHours(int addedHours){
        if (addedHours > 0){
            hours = hours + addedHours;
        } else {
            System.out.println("No se pueden añadir las horas");
        }
    }
}
