package labprograms.shapedriverruntimepoly04;

class Shape {

    double area() {
        return 0;
    }

    @Override
    public String toString() {
        return "Shape";
    }
}

class Circle extends Shape {

    double radius = 10;

    @Override
    double area() {
        return 3.14 * radius * radius;
    }

    @Override
    public String toString() {
        return "Circle";
    }
}

class Rectangle extends Shape {

    double length = 15;
    double width = 10;

    @Override
    double area() {
        return length * width;
    }

    @Override
    public String toString() {
        return "Rectangle";
    }
}

class Triangle extends Shape {

    double base = 15;
    double height = 8;

    @Override
    double area() {
        return 0.5 * base * height;
    }

    @Override
    public String toString() {
        return "Triangle";
    }
}
public class ShapeDriver {
    public static void main(String[] args) {
        Shape[] shapes = {
                new Circle(),
                new Rectangle(),
                new Triangle()
        };

        for (Shape s : shapes) {

            System.out.println("Shape: " + s);
            System.out.println("Area: " + s.area());

            System.out.println("----------------");
        }

    }
}
