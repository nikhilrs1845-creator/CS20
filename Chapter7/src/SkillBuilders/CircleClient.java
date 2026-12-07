package SkillBuilders;

public class CircleClient {

    public static void main(String[] args) {
        Circle spot = new Circle(3);
        Circle anotherSpot = new Circle(3);

        Circle.displayAreaFormula();

        System.out.println("Circle radius: " + spot.getRadius());
        System.out.println("Circle area: " + spot.area());
        System.out.println("Circle circumference: " + spot.circumference());

        System.out.println(spot.toString());

        if (spot.equals(anotherSpot)) {
            System.out.println("Objects are equal");
        } else {
            System.out.println("Objects are not equal");
        }
    }
}