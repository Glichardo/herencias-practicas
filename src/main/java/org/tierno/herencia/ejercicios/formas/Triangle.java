package org.tierno.herencia.ejercicios.formas;

import java.util.Objects;

public class Triangle extends Shape {

    private double base;
    private double height;

    public Triangle(String color, double base, double height) {
        super(color);
        this.base = base;
        this.height = height;
    }

    public double getBase() {
        return base;
    }

    public void setBase(double base) {
        this.base = base;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Triangle triangle = (Triangle) o;
        return Double.compare(base, triangle.base) == 0 && Double.compare(height, triangle.height) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(base, height);
    }

    //metodos

    @Override
    public double area(){
        if (base > 0 && height > 0){
            double area = (base * height) / 2;
            return area;
        } else {
            System.out.println("No se puede calcular el área");
            return 0;
        }
    }

    @Override
    public void showInfo(){
        System.out.println("El triángulo es de color " + getColor() + ", la base mide " + base + "cm y la altura mide " + height + "cm");
    }

}
