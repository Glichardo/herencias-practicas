package org.tierno.herencia.ejercicios.formas;

import java.util.Objects;

public class Square extends Shape {

    private double side;

    public Square(String color, double side) {
        super(color);
        this.side = side;
    }

    public double getSide() {
        return side;
    }

    public void setSide(double side) {
        this.side = side;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Square square = (Square) o;
        return Double.compare(side, square.side) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(side);
    }

    //metodos

    @Override
    public double area(){
        if (side > 0){
            double area = side * side;
            return area;
        } else {
            System.out.println("No se puede calcular el área");
            return 0;
        }
    }

    @Override
    public void showInfo(){
        System.out.println("El cuadrado es de color " + getColor() + " y el lado mide " + side + "cm");
    }

}
