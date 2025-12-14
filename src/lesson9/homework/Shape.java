package lesson9.homework;

public abstract class Shape {
    private double radius;
    private double length;
    private double width;
    private double base;
    private double height;

    public abstract Double calculateArea();

    public Shape(double radius, double length, double width, double base, double height) {
        this.radius = radius;
        this.length = length;
        this.width = width;
        this.base = base;
        this.height = height;
    }

    public Shape(double length, double width) {
        this.length = length;
        this.width = width;
    }

    public Shape(double radius) {
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    public double getLength() {
        return length;
    }

    public double getWidth() {
        return width;
    }

    public double getBase() {
        return base;
    }

    public double getHeight() {
        return height;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public void setLength(double length) {
        this.length = length;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public void setBase(double base) {
        this.base = base;
    }

    public void setHeight(double height) {
        this.height = height;
    }
}
