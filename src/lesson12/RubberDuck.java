package lesson12;

public class RubberDuck extends Duck {

    public RubberDuck(String gender, String name) {
        super(gender, name);
    }

    @Override
    public void swim() {
        System.out.println("Утка " + super.getGender() + " по имени " + super.getName() + " умеет плавать");
    }
}
