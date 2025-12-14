//package lesson6;
//
//public class Main {
//    public static void main(String[] args) {
//        //Создать 3 животных, которые имеют параметры рост, вес, имя, цвет, количество лап и любимую еду.
//        //Имя, рост и вес должно задаваться при создании животного.
//        Dog dog = new Dog("Лютик", 28, 8);
//        Dog dogTwin = new Dog("Лютик", 29, 9);
//        dogTwin.setFavoriteFood("Говядина");
//        Dog dogIsNotTwin = new Dog("Лютик", 28, 8);
//
//        Cat cat = new Cat("Лютик", 24, 4);
//        Hamster hamster = new Hamster("Стёпа", 4, 1);
//
//        //Животным должно быть возможно поменять вес, рост и любимую еду в любое время, а другие параметры должны оставаться
//        //неизменными всегда.
//        //Животные говорящие, поэтому должны уметь сообщать о каждом своем параметре (по отдельности),
//        //например, “Меня зовут Лео”.
//
//        dog.sayHeight();
//        dog.setHeight(29);
//        dog.sayHeight();
//
//        dog.sayWeight();
//        dog.setWeight(9);
//        dog.sayWeight();
//
//        dog.sayFavoriteFood();
//        dog.setFavoriteFood("Говядина");
//        dog.sayFavoriteFood();
//        dog.sayName();
//        dog.sayColor();
//        dog.sayNumberOfPaws();
//
//        cat.sayHeight();
//        cat.setHeight(29);
//        cat.sayHeight();
//
//        cat.sayWeight();
//        cat.setWeight(9);
//        cat.sayWeight();
//
//        cat.sayFavoriteFood();
//        cat.setFavoriteFood("Говядина");
//        cat.sayFavoriteFood();
//        cat.sayName();
//        cat.sayColor();
//        cat.sayNumberOfPaws();
//
//        hamster.sayHeight();
//        hamster.setHeight(4);
//        hamster.sayHeight();
//
//        hamster.sayWeight();
//        hamster.setWeight(2);
//        hamster.sayWeight();
//
//        hamster.sayFavoriteFood();
//        hamster.setFavoriteFood("Кукуруза");
//        hamster.sayFavoriteFood();
//        hamster.sayName();
//        hamster.sayColor();
//        hamster.sayNumberOfPaws();
//
//        System.out.println("Животные одинаковые?" + dog.equals(dogTwin));
//        System.out.println("Животные одинаковые?" + dog.equals(dogIsNotTwin));
//    }
//}
