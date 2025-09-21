import java.awt.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        CalculateArea circle = new Circle(5);       // radius = 5
  Rectangle rectangle = new Rectangle(4, 6); // length = 4, width = 6
        CalculateArea triangle = new Triangle(3, 7);   // base = 3, height = 7

        System.out.println("AREA of Circle  for radius of 5 : " + circle.calculateArea());
        System.out.println(" AREA of Rectangle  for width of 4 and length of 6 : " + rectangle.calculateArea());
        System.out.println("AREA of Triangle  for base of 3 and height of 7 : " + triangle.calculateArea());

    }
}