//package lesson12;
//
//import lesson12.Interfaces.Flyable;
//import lesson12.Interfaces.Quackble;
//
//import java.util.ArrayList;
//
//public class Main {
//    public static void main(String[] args) {
//        LiveDuck liveDuck = new LiveDuck("мальчик", "Жора");
//        PlushDuck plushDuck = new PlushDuck("девочка", "Орхидея");
//        RubberDuck rubberDuck = new RubberDuck("девочка", "Люся");
//
//        ArrayList<Duck> ducks = new ArrayList<Duck>();
//        ducks.add(liveDuck);
//        ducks.add(plushDuck);
//        ducks.add(rubberDuck);
//
//        for (Duck duck : ducks) {
//            duck.swim();
//            if (duck instanceof Flyable flyable) {
//                flyable.fly();
//            }
//            if (duck instanceof Quackble quackble) {
//                quackble.quack();
//            }
//            System.out.println();
//        }
//    }
//}
