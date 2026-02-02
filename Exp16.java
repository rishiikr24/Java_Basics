class Rectangle {
    double length;
    double width;

    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    double calculateArea() {
        return length * width;
    }

    double calculatePerimeter() {
        return 2 * (length + width);
    }

    void display() {
        System.out.println("Rectangle Details:");
        System.out.println("Length: " + length);
        System.out.println("Width: " + width);
        System.out.println("Area: " + calculateArea());
        System.out.println("Perimeter: " + calculatePerimeter());
    }
}

public class Exp16 {
    public static void main(String[] args) {
    
        Rectangle rect1 = new Rectangle(10.5, 7.2);
        Rectangle rect2 = new Rectangle(5.0, 3.0);

        rect1.display();
        System.out.println();
        rect2.display();
    }
}
