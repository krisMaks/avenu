package lesson9.homework9;

public class DesktopComputer extends Computer {

    public DesktopComputer(String name, String motherboard, String powerUnit, String chip) {
        super(name, motherboard, powerUnit, chip);
    }

    public void openWindows() {
        System.out.println("Кнопка Пуск сработана");
    }

    @Override
    public void startComputer() {
        System.out.println("Стационарный компьютер включен");
    }

}
