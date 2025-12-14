package lesson12;

import java.util.Objects;

public abstract class Duck {
    private String gender;
    private String name;

    public Duck(String gender, String name) {
        this.gender = gender;
        this.name = name;
    }

    public abstract void swim();

    public String getGender() {
        return gender;
    }

    public String getName() {
        return name;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Duck duck = (Duck) o;
        return Objects.equals(gender, duck.gender) && Objects.equals(name, duck.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(gender, name);
    }

    @Override
    public String toString() {
        return "Duck{" +
                "gender='" + gender + '\'' +
                ", name='" + name + '\'' +
                '}';
    }
}
