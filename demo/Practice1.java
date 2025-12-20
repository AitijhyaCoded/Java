package demo;
interface Shape {
    double area();
}

class Rectangle implements Shape {
    double length, breadth;

    Rectangle(double l, double b) {
        if (l < 0 || b < 0)
            throw new IllegalArgumentException("Length and Breadth cannot be negative!");
        length = l;
        breadth = b;
    }

    public double area() {
        return length * breadth;
    }
}

public class Practice1 {
    public static void main(String[] args) {
        try {
            double l = 34.8;
            double b = -56.5;  
            Shape rectangle = new Rectangle(l, b);
            System.out.println("Area of Rectangle: " + rectangle.area());
        } 
        catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } 
        catch (Exception e) {
            System.out.println("Something went wrong!");
        }
    }
}
