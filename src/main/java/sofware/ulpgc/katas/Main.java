package sofware.ulpgc.katas;

import java.time.LocalDate;

public class Main {
    static void main(String[] args) {
        Person person = new Person("Pablo", LocalDate.of(2004, 9, 29));

        System.out.println(person);
        System.out.println("Nombre: " + person.getName());
        System.out.println("Nacimiento: " + person.getBirthday());
        System.out.println("Edad: " + person.ageInYears());

        Person newborn = new Person("Ejemplo", LocalDate.now());
        System.out.println("Edad de alguien nacido hoy: " + newborn.ageInYears());
    }
}
