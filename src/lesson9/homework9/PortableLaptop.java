package lesson9.homework9;

public class PortableLaptop extends Computer {

    public PortableLaptop(String name, String motherboard, String powerUnit, String chip) {
        super(name, motherboard, powerUnit, chip);
    }

    public void openPC() {
        System.out.println("Открываю крышку ноутбука");
    }

    @Override
    public void startComputer() {
        System.out.println("Портативный компьютер включен");
    }
}
