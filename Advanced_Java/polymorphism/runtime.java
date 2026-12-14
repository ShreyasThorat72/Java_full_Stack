class Shape {
    void draw() {
        System.out.println("Drawing a shape");
    }
}

class Circle extends Shape {
    @Override
    void draw() {
        System.out.println("Drawing a circle");
    }
}

class Rectangle extends Shape {
    @Override
    void draw() {
        System.out.println("Drawing a rectangle");
    }
}

public class runtime {
    public static void main(String[] args) {
        Shape s;
        s = new Circle();
        s.draw(); // Resolved at runtime

        s = new Rectangle();
        s.draw(); // Resolved at runtime
    }
}