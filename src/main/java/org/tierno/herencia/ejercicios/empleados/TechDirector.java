package org.tierno.herencia.ejercicios.empleados;

public class TechDirector extends Employee{

    public TechDirector(String nif, String name, String surname, int hours) {
        super(nif, name, surname, hours);
    }

    //metodos

    @Override
    public void showInfo(){
        System.out.println(getNif() + ", " + getName() + ", " + getSurname() + ", " + getHours());
    }
}
