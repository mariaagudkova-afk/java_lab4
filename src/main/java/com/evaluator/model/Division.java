package com.evaluator.model;

import java.util.Objects;

/**
 * Класс представляет подразделение организации.
 * Содержит информацию об идентификаторе и названии подразделения.
 */
public class Division {
    private Long id;
    private String name;

    /**
     * Конструктор по умолчанию.
     */
    public Division() {
    }

    /**
     * Конструктор с параметрами.
     *
     * @param id   идентификатор подразделения
     * @param name название подразделения
     */
    public Division(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    /**
     * Gets the division ID.
     *
     * @return the division ID
     */
    public Long getId() {
        return id;
    }

    /**
     * Sets the division ID.
     *
     * @param id the division ID to set
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Gets the division name.
     *
     * @return the division name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the division name.
     *
     * @param name the division name to set
     */
    public void setName(String name) {
        this.name = name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Division division = (Division) o;
        return Objects.equals(id, division.id) && Objects.equals(name, division.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name);
    }

    @Override
    public String toString() {
        return "Division{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}