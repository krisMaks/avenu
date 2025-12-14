package lesson9.homework;

public class Circle extends Shape {
    public Circle(double radius) {
        super(radius);
    }

    public void infoCircle() {
        System.out.println("Привет я кружок!");
    }

    @Override
    public Double calculateArea() {
        return (super.getRadius() * super.getRadius()) * Math.PI;
    }
}
