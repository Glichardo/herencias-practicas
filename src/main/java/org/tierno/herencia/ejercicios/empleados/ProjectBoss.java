package org.tierno.herencia.ejercicios.empleados;

import java.util.Arrays;

public class ProjectBoss extends Employee{

    private String[] projects;

    public ProjectBoss(String nif, String name, String surname, int hours, String[] proyects) {
        super(nif, name, surname, hours);
        this.projects = proyects;
    }

    public String[] getProjects() {
        return projects;
    }

    public void setProjects(String[] projects) {
        this.projects = projects;
    }

    @Override
    public String toString() {
        return "ProjectBoss{" +
                "projects=" + Arrays.toString(projects) +
                '}';
    }

    //metodos

    @Override
    public void showInfo(){
        System.out.println(getNif() + ", " + getName() + ", " + getSurname() + ", " + getHours() + ", " + projects);
    }

    public boolean leadsProject(String askedProject){
        for (String project : projects){
            if (askedProject.equals(project)){
                return true;
            }
        }
        return false;
    }
}
