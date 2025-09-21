class Triangle extends CalculateArea {
    double base;
    double height;

    public Triangle(double base, double height) {
        super(2,9);
        this.base = base;
        this.height = height;
    }

    @Override
    public double calculateArea() {
        return 0.5 * base * height;
    }}