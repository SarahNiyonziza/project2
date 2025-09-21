public class Rectangle extends CalculateArea {
    //field class
    double length;
    double width;
    //method
    public Rectangle(double width, double length) {
        super(2, 9);
        this.length = length;
        this.width = width;
    }
        @Override
        public double calculateArea() {
            return 0.5 * length * width;
    }

}
