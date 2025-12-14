package lesson7;

import java.util.Scanner;

/**
 * Класс контроллер
 */
public class CheapTripController {
    private CheapTripDB cheapTripDB = new CheapTripDB();

    /**
     * Запуск общения с пользователем
     */
    public void start() {
        System.out.println("Добрый день! Я ваш персональный гид.");
        System.out.println("Выберите фильтр, по которому вы хотите искать туры.");
        System.out.println("1 - поиск туров по стране.");
        System.out.println("2 - поиск туров по цене.");
        System.out.println("3 - поиск туров по городу.");
        System.out.println("4 - поиск туров по звездам и цене одновременно.");
        System.out.println("5 - посмотреть все существующие туры.");

        Scanner scanner = new Scanner(System.in);
        int choice = scanner.nextInt();

        switch (choice) {
            case 1: {
                System.out.println("Введите страну, куда вы хотите поехать:");
                scanner.nextLine();
                String country = scanner.nextLine();
                cheapTripDB.searchByCountry(country);
                break;
            }

            case 2: {
                System.out.println("Введите ваш бюджет:");
                int price = scanner.nextInt();
                cheapTripDB.searchByPrice(price);
                break;
            }

            case 3: {
                System.out.println("Введите город, в который хотете поехать:");
                scanner.nextLine();
                String city = scanner.nextLine();
                cheapTripDB.searchByCity(city);
                break;
            }

            case 4: {
                System.out.println("Введите ваш бюджет:");
                scanner.nextLine();
                int price = scanner.nextInt();
                scanner.nextLine();
                System.out.println("Введите количество звезд отеля:");
                int stars = scanner.nextInt();
                cheapTripDB.searchByPriceAndStars(price, stars);
                break;
            }

            case 5: {
                System.out.println("Доступны следующие туры:");
                cheapTripDB.getAllTours();
                break;
            }

            default:
                System.out.println("Такой функции еще нет, выберите функцию из списка");
        }
    }
}
