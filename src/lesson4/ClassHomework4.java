package lesson4;

public class ClassHomework4 {
    public static void main(String[] args) {
        //Домашнее задание
        System.out.println("1) Создать массив 6 на 6 сразу с числами (сразу с числами)");
        int[][] arrayNumbers = {
                {1, 2, 3, 4, 5, 6},
                {7, 8, 9, 10, 11, 12},
                {11, 22, 31, 41, 51, 61},
                {12, 23, 33, 44, 56, 66},
                {11, 22, 35, 45, 55, 65},
                {17, 28, 38, 84, 58, 60}
        };
        System.out.println("Вывод массива 6 на 6 сразу с числами:");
        for (int verticalIndex = 0; verticalIndex < arrayNumbers.length; verticalIndex++) {
            for (int horizontalIndex = 0; horizontalIndex < arrayNumbers[verticalIndex].length; horizontalIndex++) {
                System.out.print(arrayNumbers[verticalIndex][horizontalIndex] + " ");
            }
            System.out.println();
        }
        System.out.println("Перезаписать во все ячейки нули (0)");
        arrayNumbers = new int[6][6];
        System.out.println("Вывод нулевого массива 6 на 6:");
        for (int verticalIndex = 0; verticalIndex < arrayNumbers.length; verticalIndex++) {
            for (int horizontalIndex = 0; horizontalIndex < arrayNumbers[verticalIndex].length; horizontalIndex++) {
                System.out.print(arrayNumbers[verticalIndex][horizontalIndex] + " ");
            }
            System.out.println();
        }
        System.out.println("Вывод в диагональ нулевого массива сверху вниз:");
        for (int verticalIndex = 0; verticalIndex < arrayNumbers.length; verticalIndex++) {
            for (int horizontalIndex = 0; horizontalIndex < arrayNumbers[verticalIndex].length; horizontalIndex++) {
                if (verticalIndex == horizontalIndex) {
                    System.out.print(arrayNumbers[verticalIndex][horizontalIndex] + " ");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }

        System.out.println("Вывод в шахматном порядке нулевого массива:");
        for (int verticalIndex = 0; verticalIndex < arrayNumbers.length; verticalIndex++) {
            for (int horizontalIndex = 0; horizontalIndex < arrayNumbers[verticalIndex].length; horizontalIndex++) {
                if ((verticalIndex + horizontalIndex) % 2 == 0) {
                    System.out.print(arrayNumbers[horizontalIndex][verticalIndex]);
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
