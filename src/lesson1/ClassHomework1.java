package lesson1;

public class ClassHomework1 {
    public static void main(String[] args) {
        //У нас есть 1000 рублей. Мы идем в магазин. Нам нужно купить по максимуму сникерсов, и на сдачу купить конфет.
        // Сникерс стоит 35 руб. Конфета - 3,5 руб.
        //Вывести на консоль сколько мы купим сникерсов? Сколько конфет? И сколько останется сдачи?

        double myMoney = 1000;
        double costOfSnickers = 35;
        double costOfCandy = 3.5;
        double change;

        int amountOfSnickers = (int)(myMoney / costOfSnickers);
        double sumOfSnickers = (double)(amountOfSnickers) * costOfSnickers;
        int amountOfCandy = (int) (((myMoney) - sumOfSnickers) / costOfCandy);
        double sumOfCandy = (double) (amountOfCandy) * costOfCandy;
        change = myMoney - sumOfSnickers - sumOfCandy;

        System.out.println("Задача 3. ДЗ 1.");
        System.out.println("Количество купленных сникерсов: " + amountOfSnickers);
        System.out.println("Количество купленных конфет: " + amountOfCandy);
        System.out.println("Количество сдачи после покупки: " + change);
    }
}
