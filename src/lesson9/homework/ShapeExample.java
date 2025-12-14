//package lesson9.homework;
//
//public class ShapeExample {
//    public static void main(String[] args) {
//        Shape shapeCircle = new Circle(12);
//        Circle circle = new Circle(15);
//        Rectangle rectangle = new Rectangle(12, 9);
//        Triangle triangle = new Triangle(10, 8);
//
//        System.out.println("Посмотрим на circle в shape");
//        System.out.println("Площадь круга: " + shapeCircle.calculateArea());
//        System.out.println(shapeCircle.getRadius());
//        System.out.println("Остальные параметры по нулям, так как у круга есть только радиус, НО геттеры работают, " +
//                "так как circle в shape");
//        System.out.println(shapeCircle.getBase());
//        System.out.println(shapeCircle.getHeight());
//        System.out.println(shapeCircle.getLength());
//        System.out.println(shapeCircle.getWidth());
////        shapeCircle.infoCircle()  // не работает, так как circle в shape
//
//        System.out.println();
//        System.out.println("Посмотрим на circle");
//        System.out.println("Площадь круга: " + circle.calculateArea());
//        System.out.println(circle.getRadius());
//        System.out.println("Остальные параметры по нулям, так как у круга есть только радиус, НО геттеры работают, " +
//                "так как circle в shape");
//        System.out.println(circle.getBase());
//        System.out.println(circle.getHeight());
//        System.out.println(circle.getLength());
//        System.out.println(circle.getWidth());
//        circle.infoCircle();
//
//        System.out.println("Установим ширину:");
//        circle.setWidth(13);
//        System.out.println("Ширина теперь равна: " + circle.getWidth());
//
//        Shape[] shapes = {shapeCircle, circle, triangle, rectangle};
//        for (Shape shape : shapes) {
//            //Определяем какому типу относится фигура
//            if (shape instanceof Circle) {
//                Circle circleFromArray = (Circle) shape;
//                circleFromArray.infoCircle();
//                System.out.println("Площадь равна: " + circleFromArray.calculateArea());
//            } else if (shape instanceof Rectangle) {
//                Rectangle rectangleFromArray = (Rectangle) shape;
//                rectangleFromArray.infoRectangle();
//                System.out.println("Площадь равна: " + rectangleFromArray.calculateArea());
//            } else if (shape instanceof Triangle) {
//                Triangle triangleFromArray = (Triangle) shape;
//                triangleFromArray.infoTriangle();
//                System.out.println("Площадь равна: " + triangleFromArray.calculateArea());
//            } else {
//                System.out.println("Такого типа не предусмотрено.");
//            }
//        }
//    }
//}
