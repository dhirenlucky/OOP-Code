package Principles.Polymorphism;

public class Main {
    public static void main(String[] args) {
        Shape shape = new Shape();
        Shape circle = new Circle();
        Shape square = new Square();

        circle.area();
        square.area();
        shape.area();
    }
}
