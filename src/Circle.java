public class Circle extends CalculateArea{
float radius;
    public Circle(float radius) {
        super(2,4);
        this.radius = radius;
    }




@Override
public double calculateArea() {
    return Math.PI * radius * radius;
}



}











//public class  Circle extends CalculateArea{
//    public Circle() {
//        super();
//        double area;
//       double radius;
//        double PI;
//        new Circle();
//
//    }
//}
//@Override
//  double CalculateArea();
//
//    return Math.PI*radius*radius;

