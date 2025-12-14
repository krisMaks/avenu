//package lesson11;
//
//import java.util.ArrayList;
//import java.util.Arrays;
//
//public class Main {
//    public static void main(String[] args) {
//        /*
//        Задание 1: Определение типов данных
//        Для каждого из приведенных ниже выражений определите, к какому типу данных оно относится
//        (примитивному или ссылочному):
//        int x = 10;
//        String str = "Hello";
//        boolean isTrue = true;
//        double d = 3.14;
//        Integer i = new Integer(20);
//        ArrayList<Integer> list = new ArrayList<>();
//        char c = 'a';
//        float f = 2.718f;
//        */
//
//        System.out.println("Ответы на 1 задание:");
//        System.out.println("int x = 10 - примитивный тип данных");
//        System.out.println("String str = \"Hello\" - ссылочный тип данных");
//        System.out.println("boolean isTrue = true - примитивный тип данных");
//        System.out.println("double d = 3.14 - примитивный тип данных");
//        System.out.println("Integer i = new Integer(20) - ссылочный тип данных");
//        System.out.println("ArrayList<Integer> list = new ArrayList<>() - ссылочный тип данных");
//        System.out.println("char c = 'a' - примитивный тип данных");
//        System.out.println("float f = 2.718f - примитивный тип данных");
//
//        /*
//        Задание 2: Преобразования типов
//        Напишите код, который выполняет следующие преобразования:
//
//        Преобразуйте целое число int в строку String.
//        Преобразуйте строку String, содержащую числовое значение, в целочисленный тип int.
//        Преобразуйте вещественное число double в целое число int с потерей дробной части.
//        *Преобразуйте массив целых чисел int[] в список ArrayList<Integer> с использованием автоупаковки.
//         */
//
//        String string = String.valueOf(12);
//        System.out.println(string instanceof String ? "Тип переменной String" : "Error");
//        int integer = Integer.valueOf(string);
//        System.out.println(integer);
//        int doubleInt = new Double(3.12).intValue();
//        System.out.println(doubleInt);
//        int[] arrayInt = new int [10]; //создание массива с целочисленными числами
//        Integer[] arrayInteger = Arrays.stream(arrayInt).boxed().toArray(Integer[]::new); //приводим массив к Integer[]
//        ArrayList<Integer> arrayList = new ArrayList<>(Arrays.asList(arrayInteger)); //создаем уже массив ArrayList<Integer>
//        System.out.println(arrayList instanceof ArrayList<Integer> ? "Тип переменной ArrayList<Integer>" : "Error");
//
//        /*
//        Задание 3: Работа с классами-обёртками
//        Создайте программу, которая демонстрирует работу с классами-обёртками. Программа должна выполнять следующее:
//
//        Создать объект класса Integer с помощью конструктора и методом valueOf().
//        Использовать метод equals() для сравнения двух объектов Integer.
//        Применить метод parseInt() для преобразования строки в целое число.
//         */
//
//        String stringForValue = "1234";
//        Integer integerInConstructor = new Integer(14);
//        System.out.println(integerInConstructor);
//        Integer integerInValueOf = Integer.valueOf("356");
//        System.out.println(integerInValueOf);
//        System.out.println(integerInConstructor.equals(integerInValueOf)  ? "Равны" : "Не равны");
//        int parse = Integer.parseInt(stringForValue);
//        System.out.println(parse);
//    }
//}
