package com.pluralsight;

import java.sql.SQLOutput;

public class GeometryCalculator {
    public static void main(String[] args) {
        double Circle_radius = 5.5;
        double Area_circle = Math.PI * Math.pow(Circle_radius, 2);
        double Circle_circumference = 2 * Math.PI * Circle_radius;
        System.out.println("Circle" + "(radius: "+ Circle_radius + ")" );
        System.out.println("Area: " + Math.round(Area_circle * 100.0) / 100.0);
        System.out.println("Circumference: " + Math.round(Circle_circumference * 100.0) / 100.0);

        double Rectangle_length = 8.2;
        double Rectangle_width = 3.7;
        double Area_rectangle = Rectangle_length * Rectangle_width;
        double Perimeter_rectangle = 2 * (Rectangle_length + Rectangle_width);
        System.out.println("Rectangle " + "(" + Rectangle_length + " * " + Rectangle_width + ")");
        System.out.println("Area: " + Math.round(Area_rectangle * 100.0) / 100.0);
        System.out.println("Perimeter: " + Math.round(Perimeter_rectangle * 100.0) / 100.0);







        double Triangle_base = 6.0;
        double Triangle_height = 4.5;
        double Area_triangle = 0.5 * Triangle_base * Triangle_height;
        double Hypotenuse = Math.sqrt(Math.pow(Triangle_base, 2) + Math.pow(Triangle_height, 2));
        System.out.println("Right Triangle " + "(base: " + Triangle_base + "," + "height: " + Triangle_height + ")");
        System.out.println("Area: " + Math.round(Area_triangle * 100.0) / 100.0);
        System.out.println("Hypotenuse: " + Math.round(Hypotenuse * 100.0) / 100.0);
    }
}
