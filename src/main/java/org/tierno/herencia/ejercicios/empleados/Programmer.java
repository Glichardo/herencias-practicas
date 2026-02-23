package org.tierno.herencia.ejercicios.empleados;

import java.util.Arrays;
import java.util.Objects;

public class Programmer extends Employee{

    private String[] languages;
    private String project;

    public Programmer(String nif, String name, String surname, int hours, String[] languages, String project) {
        super(nif, name, surname, hours);
        this.languages = languages;
        this.project = project;
    }

    public String[] getLanguages() {
        return languages;
    }

    public void setLanguages(String[] languages) {
        this.languages = languages;
    }

    public String getProject() {
        return project;
    }

    public void setProject(String project) {
        this.project = project;
    }

    @Override
    public String toString() {
        return "Programmer{" +
                "languages=" + Arrays.toString(languages) +
                ", project='" + project + '\'' +
                '}';
    }

    //metodos

    @Override
    public void showInfo(){
        System.out.println(getNif() + ", " + getName() + ", " + getSurname() + ", " + getHours() + ", " + languages + ", " + project);
    }

    public boolean knowsLanguage(String askedLanguage){
        for (String language : languages){
            if (Objects.equals(language, askedLanguage)){
                return true;
            }
        }
        return false;
    }
}
