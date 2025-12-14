package lesson6;

import java.util.Objects;

public class Hamster {
    private int height;
    private int weight;
    private int numberOfPaws;
    private String name;
    private String color;
    private String favoriteFood;

    public Hamster(String name, int height, int weight) {
        this.name = name;
        this.height = height;
        this.weight = weight;
        this.color = "Коричневый";
        this.numberOfPaws = 4;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public void setFavoriteFood(String favoriteFood) {
        this.favoriteFood = favoriteFood;
    }

    //Также, должен быть доступ на чтение всех данных животного извне(из других классов).

    public int getHeight() {
        return height;
    }

    public int getWeight() {
        return weight;
    }

    public int getNumberOfPaws() {
        return numberOfPaws;
    }

    public String getName() {
        return name;
    }

    public String getColor() {
        return color;
    }

    public String getFavoriteFood() {
        return favoriteFood;
    }

    public void sayName() {
        System.out.println("Меня зовут " + name);
    }

    public void sayHeight() {
        System.out.println("Мой рост " + height);
    }

    public void sayWeight() {
        System.out.println("Мой вес " + weight);
    }

    public void sayNumberOfPaws() {
        System.out.println("У меня " + numberOfPaws + " лап");
    }

    public void sayColor() {
        System.out.println("Цвет моей шерсти: " + color);
    }

    public void sayFavoriteFood() {
        System.out.println("Я очень люблю кушать " + favoriteFood);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Hamster hamster = (Hamster) o;
        return height == hamster.height && weight == hamster.weight && numberOfPaws == hamster.numberOfPaws && name.equals(hamster.name) && color.equals(hamster.color) && favoriteFood.equals(hamster.favoriteFood);
    }

    @Override
    public int hashCode() {
        return Objects.hash(height, weight, numberOfPaws, name, color, favoriteFood);
    }
}
