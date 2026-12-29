public class TestShapes {
    public static void main(String[] args) {

        //random
        Shape shape = new Shape("Generic Shape");
        System.out.println(shape.getArea());
        System.out.println(shape.getPerimeter());
        System.out.println(shape);

        //rectangle
        Rectangle rectangle = new Rectangle(5, 10);
        System.out.println(rectangle.getArea());
        System.out.println(rectangle.getPerimeter());
        System.out.println(rectangle);

        //hexagon
        Hexagon hexagon = new Hexagon(6);
        System.out.println(hexagon.getArea());
        System.out.println(hexagon.getPerimeter());
        System.out.println(hexagon);

        //square
        Square square = new Square(4);
        System.out.println(square.getArea());
        System.out.println(square.getPerimeter());
        System.out.println(square);
        // Test your work here...
    }
}

class Shape {
    String name;

    Shape(String name) {
        System.out.println("Creating shape: " + name);
        this.name = name;
    }

    double getPerimeter() {
        // we have no information about the shape, so let's just return zero here.
        return 0;
    }

    double getArea() {
        // Similarly, we return zero here.
        return 0;
    }
}


class Rectangle extends Shape {
    double width, length;
    Rectangle( double width, double length) {
        super("Rectangle");
        this.width = width;
        this.length = length;
    }

    @Override
    double getPerimeter() {
        return 2 * (width + length);
    }

    @Override
    double getArea() {
        return width * length;
    }

    @Override
    public String toString() {
        return  this.name + " [width=" + width + ", length=" + length + "]";
    }



}

class Hexagon extends Shape {
    double side;
    Hexagon(double side) {
        super("Hexagon");
        this.side = side;
    }

    @Override
    double getPerimeter() {
        return 6 * side;
    }

    @Override
    double getArea() {
        return (3 * Math.sqrt(3) / 2) * side * side;
    }

    @Override
    public String toString() {
        return this.name + " [side=" + side + "]";
    }
}


class Square extends Rectangle {
    Square(double side) {
        super(side, side);
    }

    @Override
    public String toString() {
        return this.name + " [side=" + length + "]";
    }
}