package SkillBuilders;

public class RectangleClient {

    public static void main(String[] args) {
        Rectangle rectangle1 = new Rectangle();
        Rectangle rectangle2 = new Rectangle(5, 3);
        Rectangle rectangle3 = new Rectangle(5, 3);

        Rectangle.displayAreaFormula();

        System.out.println("\nRectangle 1:");
        System.out.println("Length: " + rectangle1.getLength());
        System.out.println("Width: " + rectangle1.getWidth());
        System.out.println("Area: " + rectangle1.area());
        System.out.println("Perimeter: " + rectangle1.perimeter());

        System.out.println("\nRectangle 2:");
        System.out.println("Length: " + rectangle2.getLength());
        System.out.println("Width: " + rectangle2.getWidth());
        System.out.println("Area: " + rectangle2.area());
        System.out.println("Perimeter: " + rectangle2.perimeter());

        System.out.println("\n" + rectangle2.toString());

        if (rectangle2.equals(rectangle3)) {
            System.out.println("Objects are equal");
        } else {
            System.out.println("Objects are not equal");
        }

        if (rectangle1.equals(rectangle2)) {
            System.out.println("Objects are equal");
        } else {
            System.out.println("Objects are not equal");
        }
    }
}