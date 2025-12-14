package lesson9.homework9;

public abstract class Computer {
    private String name;
    private String motherboard;
    private String powerUnit;
    private String chip;

    public abstract void startComputer();

    public Computer(String name, String motherboard, String powerUnit, String chip) {
        this.name = name;
        this.motherboard = motherboard;
        this.powerUnit = powerUnit;
        this.chip = chip;
    }

    public String getName() {
        return name;
    }

    public String getMotherboard() {
        return motherboard;
    }

    public String getPowerUnit() {
        return powerUnit;
    }

    public String getChip() {
        return chip;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setMotherboard(String motherboard) {
        this.motherboard = motherboard;
    }

    public void setPowerUnit(String powerUnit) {
        this.powerUnit = powerUnit;
    }

    public void setChip(String chip) {
        this.chip = chip;
    }
}
