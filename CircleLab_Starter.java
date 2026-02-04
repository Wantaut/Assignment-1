/*
In-Class Activity (Student Starter with TODOs)
Part B: Circle Class (radius, area, circumference)

Goal:
Create a Circle class with a radius attribute that you can access and modify.
Calculate and display area and circumference.

Run:
  javac CircleLab_Starter.java
  java CircleLab_Starter
*/

/*
In-Class Activity
Part B: Circle Class (radius, area, circumference)
*/

public class CircleLab_Starter {

    public static void main(String[] args) {

        // Create a Circle object with radius 5.0
        Circle c = new Circle(5.0);

        // Print radius, area, circumference (2 decimals)
        System.out.printf("Radius: %.2f%n", c.getRadius());
        System.out.printf("Area: %.2f%n", c.getArea());
        System.out.printf("Circumference: %.2f%n%n", c.getCircumference());

        // Modify radius to 8.5 using setter
        c.setRadius(8.5);

        System.out.printf("Updated Radius: %.2f%n", c.getRadius());
        System.out.printf("Updated Area: %.2f%n", c.getArea());
        System.out.printf("Updated Circumference: %.2f%n", c.getCircumference());
    }
}

/*
Circle class (outside CircleLab_Starter)
*/
class Circle {

    // radius attribute
    private double radius;

    // constructor
    public Circle(double radius) {
        setRadius(radius);
    }

    // getter
    public double getRadius() {
        return radius;
    }

    // setter (prevents negative radius)
    public void setRadius(double radius) {
        if (radius >= 0) {
            this.radius = radius;
        } else {
            this.radius = 0;
        }
    }

    // calculate area
    public double getArea() {
        return Math.PI * radius * radius;
    }

    // calculate circumference
    public double getCircumference() {
        return 2 * Math.PI * radius;
    }
}