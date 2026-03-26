package day4;

class GeometryCalculator {

    public double calculateArea(double radius) {
        return Math.PI * radius * radius;
    }

    public int calculateArea(int length, int width) {
        return length * width;
    }

    public double calculateArea(double base, double height, boolean isTriangle) {
        return 0.5 * base * height;
    }

    public static void main(String[] args) {
        GeometryCalculator obj = new GeometryCalculator();
        System.out.println("Circle Area: " + obj.calculateArea(5.0));

        System.out.println("Rectangle Area: " + obj.calculateArea(4, 6));
        System.out.println("Triangle Area: " + obj.calculateArea(3.0, 4.0, true));
    }
}
