package lesson3;

import java.util.Arrays;

public class ClassHomework3 {
    public static void main(String[] args) {
        System.out.println("Задача 1. Есть массив чисел от 1 до 30.");
        System.out.println("Выводить в консоль все четные числа, кроме 6, 10, 14.");
        System.out.println("Как только цикл дойдет до 23, остановить вывод и написать в консоль \"достигнуто целевое число!\"");

        int amount = 30;
        int[] numbersArray = new int[amount];

        for (int index = 0; index < amount; index++) {
            numbersArray[index] = index + 1;
        }
        System.out.println("Массив чисел: " + Arrays.toString(numbersArray));

        for (int index = 0; index < numbersArray.length; index++) {
            if (numbersArray[index] == 23) {
                System.out.println("достигнуто целевое число!");
                break;
            }
            if (numbersArray[index] % 2 == 0) {
                if (numbersArray[index] == 6 || numbersArray[index] == 10 || numbersArray[index] == 14) {
                    continue;
                }
                System.out.println("Вывод четных чисел: " + numbersArray[index]);
            }
        }

        System.out.println("Задача 2. Вывести предложение “Я Java разработчик\" наоборот (задом наперед)\" в одну строку");
        String line = "Я Java разработчик";
        StringBuilder lineReversed = new StringBuilder(line).reverse();
        line = lineReversed.toString();
        System.out.println(line);
    }
}
