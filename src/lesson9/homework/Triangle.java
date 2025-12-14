package lesson9.homework;

public class Triangle extends Shape {

    public Triangle(double base, double height) {
        super(base, height);
    }

    public void infoTriangle() {
        System.out.println("Привет я треугольник!");
    }

    @Override
    public Double calculateArea() {
        return (super.getBase() / 2) * super.getHeight();
    }
}
