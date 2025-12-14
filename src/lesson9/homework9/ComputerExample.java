//package lesson9.homework9;
//
//public class ComputerExample {
//    public static void main(String[] args) {
//        Computer computerLaptop = new PortableLaptop("Acer", "Хорошая материнская плата", "SpaceX", "1234");
//        PortableLaptop portableLaptop = new PortableLaptop("Pixel", "Хорошая материнская плата", "Next", "1342");
//        DesktopComputer desktopComputer = new DesktopComputer("Dexp", "Хорошая материнская плата", "UNit", "4321");
//
//        System.out.println("Посмотрим на portableLaptop в computerLaptop");
//        computerLaptop.startComputer();
////        computerLaptop.openPC(); - недоступно
//
//        portableLaptop.openPC();
//        portableLaptop.startComputer();
//
//        desktopComputer.startComputer();
//        desktopComputer.openWindows();
//
//        Computer[] computers = {computerLaptop, portableLaptop, desktopComputer};
//        for (Computer computer : computers) {
//            //Определяем какому типу относится компьютер
//            if (computer instanceof PortableLaptop) {
//                PortableLaptop laptopFromArray = (PortableLaptop) computer;
//                laptopFromArray.startComputer();
//                laptopFromArray.openPC();
//            } else if (computer instanceof DesktopComputer) {
//                DesktopComputer desktopFromArray = (DesktopComputer) computer;
//                desktopFromArray.startComputer();
//                desktopFromArray.openWindows();
//            } else {
//                System.out.println("Такого типа не предусмотрено.");
//            }
//        }
//    }
//}
