package lesson2;

public class ClassHomework2 {
    public static void main(String[] args) {
        //Домашнее задание
        //Вы хотите разместить вклад в банке на сумму 1 миллион 200 тысяч рублей
        //Срок вклада 1 год
        //Вам предложено 2 варианта
        //Вариант 1 - с ежемесячной капитализацией по ставке 22%
        //Вариант 2 - с начислением процентов в конце срока по ставке 22,5%
        //1) Определить, какая сумма у вас накопится к концу сроку вклада по обоим вариантам
        //2) Выбрать наиболее выгодный
        //3) Вывести результаты в консоль

        double contribution = 1_200_000;
        int period = 12;
        //Вариант 1
        double contributionWithCapitalization = contribution;
        for (int date = 1; date <= period; date += 1) {
            contributionWithCapitalization = (contributionWithCapitalization / period * 0.22) +
                    contributionWithCapitalization;
        }
        System.out.println("Сумма с ежемесячной капитализацией по ставке 22% равна: " + contributionWithCapitalization);
        //Вариант 2
        double contributionWithPercent = (contribution * 0.225) + contribution;
        System.out.println("Сумма с начислением процентов в конце срока по ставке 22,5% равна: " +
                contributionWithPercent);
        if (contributionWithCapitalization>contributionWithPercent) {
            System.out.println("Наиболее выгодным вкладом является Вариант 1");
        } else {
            System.out.println("Наиболее выгодным вкладом является Вариант 2");
        }
    }
}
