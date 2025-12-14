package lesson5;

import java.util.Scanner;

public class FigurePerimeterCalculator {
    public static void main(String[] args) {
        System.out.println("Добрый день! Я калькулятор периметров фигур");
        System.out.println("Выберите фигуру, по которой вы хотите посчитать периметр");
        System.out.println("1 - треугольник");
        System.out.println("2 - квадрат");
        System.out.println("3 - круг");
        System.out.println("4 - трапеция");
        System.out.println("5 - овал");

        //Scanner - java класс, который имеет функционал работы с консолью на чтение
        //при создании выбираем режим in - на вход, читаем с консоли; out - на выход, пишем в консоль
        Scanner scanner = new Scanner(System.in);
        int userChoice = scanner.nextInt();

        if (userChoice == 1) {
            System.out.println("Введите длину стороны a:");
            int a = scanner.nextInt();
            System.out.println("Введите длину стороны b:");
            int b = scanner.nextInt();
            System.out.println("Введите длину стороны c:");
            int c = scanner.nextInt();

            int perimeter = MathUtils.calculateTrianglePerimeterAndReturn(a, b, c);
            System.out.println("Периметр треугольника равен: " + perimeter);
        } else if (userChoice == 2) {
            System.out.println("Введите длину стороны квадрата:");
            int a = scanner.nextInt();

            int perimeter = MathUtils.calculateSquarePerimeter(a);
            System.out.println("Периметр квадрата равен: " + perimeter);
        } else if (userChoice == 3) {
            System.out.println("Введите длину радиус круга:");
            double r = scanner.nextDouble();

            double perimeter = MathUtils.calculateCirclePerimeter(r);
            System.out.println("Периметр круга равен: " + perimeter);
        } else if (userChoice == 4) {
            System.out.println("Введите длину стороны a:");
            int a = scanner.nextInt();
            System.out.println("Введите длину стороны b:");
            int b = scanner.nextInt();
            System.out.println("Введите длину стороны c:");
            int c = scanner.nextInt();
            System.out.println("Введите длину стороны d:");
            int d = scanner.nextInt();

            int perimeter = MathUtils.calculateTrapezoidPerimeter(a, b, c, d);
            System.out.println("Периметр трапеции равен: " + perimeter);
        } else if (userChoice == 5) {
            System.out.println("Введите длину оси a овала:");
            double a = scanner.nextDouble();
            System.out.println("Введите длину оси b овала:");
            double b = scanner.nextDouble();

            double perimeter = MathUtils.calculateEllipsePerimeter(a, b);
            System.out.println("Периметр овала равен: " + perimeter);
        } else {
            System.out.println("Такой функции еще нет, выберите фигуру из списка.");
        }
    }

    //Домашнее задание
    //Реализовать по аналогии для фигур 2-5
    //использовать методы, которые возвращают значение, чтобы методы отвечали только за 1 функцию (посчитать площадь)
}
