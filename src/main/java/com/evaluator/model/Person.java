package com.evaluator.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

/**
 * Represents a person entity with personal and employment data.
 */
public class Person {

    private static final DateTimeFormatter DATE_FORMATTER =
            DateTimeFormatter.ofPattern("dd.MM.yyyy");

    private final Long id;
    private final String name;
    private final String gender;
    private final LocalDate birthDate;
    private final Division division;
    private final Integer salary;

    /**
     * Creates a new Person instance.
     * @param id unique identifier
     * @param name person's name
     * @param gender person's gender
     * @param birthDate birth date in dd.MM.yyyy format
     * @param division division entity
     * @param salary monthly salary
     */
    public Person(Long id, String name, String gender,
                  String birthDate, Division division, Integer salary) {
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.birthDate = LocalDate.parse(birthDate, DATE_FORMATTER);
        this.division = division;
        this.salary = salary;
    }

    // Getters
    public Long getId() { return id; }
    public String getName() { return name; }
    public String getGender() { return gender; }
    public LocalDate getBirthDate() { return birthDate; }
    public Division getDivision() { return division; }
    public Integer getSalary() { return salary; }

    /**
     * Calculates person's age based on birth date.
     * @return age in years
     */
    public int getAge() {
        return birthDate.until(LocalDate.now()).getYears();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Person person = (Person) o;
        return Objects.equals(id, person.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Person{id=" + id + ", name='" + name + "', age=" + getAge() + "}";
    }
}