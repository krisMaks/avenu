package lesson12;

import lesson12.Interfaces.Quackble;

public class PlushDuck extends Duck implements Quackble {

    public PlushDuck(String gender, String name) {
        super(gender, name);
    }

    @Override
    public void swim() {
        System.out.println("Утка " + super.getGender() + " по имени " + super.getName() + " умеет плавать");
    }

    @Override
    public void quack() {
        System.out.println("Утка " + super.getGender() + " по имени " + super.getName() + " умеет крякать");
    }
}
