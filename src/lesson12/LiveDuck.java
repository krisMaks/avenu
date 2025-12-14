package lesson12;

import lesson12.Interfaces.Flyable;
import lesson12.Interfaces.Quackble;

public class LiveDuck extends Duck implements Flyable, Quackble {

    public LiveDuck(String gender, String name) {
        super(gender, name);
    }

    @Override
    public void swim() {
        System.out.println("Утка " + super.getGender() + " по имени " + super.getName() + " умеет плавать");
    }

    @Override
    public void fly() {
        System.out.println("Утка " + super.getGender() + " по имени " + super.getName() + " умеет летать");
    }

    @Override
    public void quack() {
        System.out.println("Утка " + super.getGender() + " по имени " + super.getName() + " умеет крякать");
    }
}
