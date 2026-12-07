package SkillBuilders;

public class Rectangle {
    private double length;
    private double width;

    public Rectangle() {
        length = 1;
        width = 1;
    }

    public Rectangle(double newLength, double newWidth) {
        length = newLength;
        width = newWidth;
    }

    public void setLength(double newLength) {
        length = newLength;
    }

    public void setWidth(double newWidth) {
        width = newWidth;
    }

    public double getLength() {
        return length;
    }

    public double getWidth() {
        return width;
    }

    public double area() {
        return length * width;
    }

    public double perimeter() {
        return 2 * (length + width);
    }

    public static void displayAreaFormula() {
        System.out.println("Area = length * width");
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Rectangle) {
            Rectangle other = (Rectangle) obj;
            return length == other.length && width == other.width;
        }
        return false;
    }

    @Override
    public String toString() {
        return "Rectangle with length " + length + " and width " + width;
    }
}