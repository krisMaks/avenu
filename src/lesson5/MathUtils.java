package lesson5;

/**
 * Создание метода
 * 1 - модификатор доступа
 * public - публичный, доступен внутри всего проекта
 * protected - доступен только внутри пакета или наследников(???)
 * (package) - по умолчанию, доступен только внутри текущего пакета
 * private - доступен только внутри текущего класса
 * <p>
 * Где можно ставить модификаторы доступа?
 * - перед классом
 * - перед полями класса (???)
 * - перед методом
 * <p>
 * 2 - static - (необязательный) - обозначает статичность метода
 * 3 - возвращаемый тип (void - ничего не возвращает, либо boolean, int, char и так далее...)
 * 4 - название метода (строится в глагольной форме - calculate, print и так далее)
 * 5 - входящие параметры - (Передаются внутри () через , и с указанием типа и названием переменной (String name, int age)
 * 6 - тело метода (тот код, который выполняется в рамках данного метода)
 */
public class MathUtils {

    //Переменная ПИ (Pi)
    public static double Pi = 3.14159;

    //Сделаем метод, который посчитает периметр треугольника по 3м сторонам (которые ввел пользователь)
    public static void calculateTrianglePerimeter(int a, int b, int c) {
        int perimeter = a + b + c;
        System.out.println("Периметр треугольника равен: " + perimeter);
    }

    //AndReturn - добавил так как мы делаем два одинаковых метода для примера void и возращения значения, в домашней работе так не надо
    public static int calculateTrianglePerimeterAndReturn(int a, int b, int c) {
        int perimeter = a + b + c;
        return perimeter;
    }

    //Сделаем метод, который посчитает периметр квадрата (которые ввел пользователь):
    public static int calculateSquarePerimeter(int a) {
        int perimeter = a * 4;
        return perimeter;
    }

    //Сделаем метод, который посчитает периметр круга (которые ввел пользователь):
    public static double calculateCirclePerimeter(double r) {
        double perimeter = r * Pi * 2;
        return perimeter;
    }

    //Сделаем метод, который посчитает периметр трапеции (которые ввел пользователь):
    public static int calculateTrapezoidPerimeter(int a, int b, int c, int d) {
        int perimeter = a + b + c + d;
        return perimeter;
    }

    //Сделаем метод, который посчитает периметр овала (которые ввел пользователь):
    public static double calculateEllipsePerimeter(double a, double b) {
        double perimeterAxis = (a - b) * (a - b);
        double perimeter = (Pi * (a + b)) + (perimeterAxis / (a + b));
        return perimeter;
    }
}
