//Shape class
class Shape {
    void area() {
        System.out.println("Area calculation method (to be overridden)");
    }
}

class Circle extends Shape {
    double r;

    Circle(double rad) {
        r = rad;
    }

    void area() {
        double a = Math.PI * r * r;
        System.out.println("Area of Circle = " + a);
    }
}

class Rectangle extends Shape {
    double l;
    double w;

    Rectangle(double len, double wid) {
        l = len;
        w = wid;
    }

    void area() {
        double a = l * w;
        System.out.println("Area of Rectangle = " + a);
    }
}

public class Main {
    public static void main(String args[]) {
        Shape sh;

        sh = new Circle(5);
        sh.area();

        sh = new Rectangle(4, 6);
        sh.area();
    }
}
