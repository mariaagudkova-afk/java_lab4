package com.evaluator.model;

import java.util.Objects;

/**
 * Represents a division/department entity.
 */
public class Division {

    private final Long id;
    private final String name;

    /**
     * Creates a new Division instance.
     * @param id unique identifier (auto-generated)
     * @param name division name
     */
    public Division(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Division division = (Division) o;
        return Objects.equals(id, division.id) &&
                Objects.equals(name, division.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name);
    }

    @Override
    public String toString() {
        return "Division{id=" + id + ", name='" + name + "'}";
    }
}