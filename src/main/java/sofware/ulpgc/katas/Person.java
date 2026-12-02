package sofware.ulpgc.katas;

import java.time.LocalDate;

public class Person {
    private final String name;
    private final LocalDate birthday;

    public Person(String name, LocalDate birthday) {
        this.name = name;
        this.birthday = birthday;
    }

    public String getName() {
        return name;
    }

    public LocalDate getBirthday() {
        return birthday;
    }

    public int ageInYears() {
        long days = LocalDate.now().toEpochDay() - birthday.toEpochDay();
        return toYear(days);
    }

    private int toYear(long days) {
        return (int) (days / 365.25);
    }

    @Override
    public String toString() {
        return "Person{name='" + name + "', age=" + ageInYears() + "}";
    }
}

