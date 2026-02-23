package org.tierno.herencia.ejercicios.formas;

import java.util.Objects;

public class Circle extends Shape {

    private double radius;

    public Circle(String color, double radius) {
        super(color);
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Circle circle = (Circle) o;
        return Double.compare(radius, circle.radius) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(radius);
    }

    //metodos

    private static final double pi = 3.14159265359;

    @Override
    public double area(){
        if (radius > 0){
            double area = radius * radius * pi;
            return area;
        } else {
            System.out.println("No se puede calcular el área");
            return 0;
        }
    }

    @Override
    public void showInfo(){
        System.out.println("El círculo es de color " + getColor() + " y el radio mide " + radius + "cm");
    }

}
