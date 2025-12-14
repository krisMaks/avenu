package lesson9.homework;

public class Rectangle extends Shape {

    public Rectangle(double length, double width) {
        super(length, width);
    }

    public void infoRectangle() {
        System.out.println("Привет я прямоугольник!");
    }

    @Override
    public Double calculateArea() {
        return super.getLength() * super.getWidth();
    }
}
