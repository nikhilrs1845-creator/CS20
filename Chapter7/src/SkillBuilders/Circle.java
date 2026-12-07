package SkillBuilders;

public class Circle {
    private static final double PI = 3.14;
    private double radius;

    public Circle() {
        radius = 1;
    }

    public Circle(double newRadius) {
        radius = newRadius;
    }

    public void setRadius(double newRadius) {
        radius = newRadius;
    }

    public double area() {
        return PI * radius * radius;
    }

    public double circumference() {
        return 2 * PI * radius;
    }

    public double getRadius() {
        return radius;
    }

    public static void displayAreaFormula() {
        System.out.println("Area = PI * radius * radius");
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Circle) {
            Circle other = (Circle) obj;
            return radius == other.radius;
        }
        return false;
    }

    @Override
    public String toString() {
        return "Circle with radius " + radius;
    }
}