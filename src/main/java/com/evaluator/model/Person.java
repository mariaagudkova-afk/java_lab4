package com.evaluator.model;

import java.time.LocalDate;
import java.util.Objects;

/**
 * Класс представляет сотрудника организации.
 * Содержит информацию о персональных данных и работе сотрудника.
 */
public class Person {
    private Long id;
    private String name;
    private String gender;
    private Division division;
    private Double salary;
    private LocalDate birthDate;

    /**
     * Конструктор по умолчанию.
     */
    public Person() {
    }

    /**
     * Конструктор с параметрами.
     *
     * @param id         идентификатор сотрудника
     * @param name       имя сотрудника
     * @param gender     пол сотрудника
     * @param division   подразделение сотрудника
     * @param salary     зарплата сотрудника
     * @param birthDate  дата рождения сотрудника
     */
    public Person(Long id, String name, String gender, Division division, Double salary, LocalDate birthDate) {
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.division = division;
        this.salary = salary;
        this.birthDate = birthDate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public Division getDivision() {
        return division;
    }

    public void setDivision(Division division) {
        this.division = division;
    }

    public Double getSalary() {
        return salary;
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Person person = (Person) o;
        return Objects.equals(id, person.id) && Objects.equals(name, person.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name);
    }

    @Override
    public String toString() {
        return "Person{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", gender='" + gender + '\'' +
                ", division=" + division +
                ", salary=" + salary +
                ", birthDate=" + birthDate +
                '}';
    }
}