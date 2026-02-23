package org.tierno.herencia.ejercicios.empleados;

public class ProductManager extends Employee{

    private String project;

    public ProductManager(String nif, String name, String surname, int hours, String proyect) {
        super(nif, name, surname, hours);
        this.project = proyect;
    }

    public String getProyect() {
        return project;
    }

    public void setProyect(String proyect) {
        this.project = proyect;
    }

    @Override
    public String toString() {
        return "ProductManager{" +
                "project='" + project + '\'' +
                '}';
    }

    //metodos

    @Override
    public void showInfo(){
        System.out.println(getNif() + ", " + getName() + ", " + getSurname() + ", " + getHours() + ", " + project);
    }
}
