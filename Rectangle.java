package Lab_4.rectangle;
class Rectangle {
    private double length;
    private double width;
    // Constructor with default values
    public Rectangle() {
        length = 1.0;
        width = 1.0;
    }
    // Setters with validation
    public void setLength(double l) {
        if (l > 0.0 && l < 20.0) {
            length = l;
        } else {
            System.out.println("Invalid length. Must be > 0.0 and < 20.0");
        }
    }
    public void setWidth(double w) {
        if (w > 0.0 && w < 20.0) {
            width = w;
        } else {
            System.out.println("Invalid width. Must be > 0.0 and < 20.0");
        }
    }
    // Getters
    public double getLength() {
        return length;
    }
    public double getWidth() {
        return width;
    }
    // Method to calculate area
    public double area() {
        return length * width;
    }
    // Method to calculate perimeter
    public double perimeter() {
        return 2 * (length + width);
    }
}
 class Main {
    public static void main(String[] args) {
        Rectangle rect = new Rectangle();
        // Setting values
        rect.setLength(10.5);
        rect.setWidth(5.2);
        // Displaying results
        System.out.println("Length: " + rect.getLength());
        System.out.println("Width: " + rect.getWidth());
        System.out.println("Area: " + rect.area());
        System.out.println("Perimeter: " + rect.perimeter());
    }
}