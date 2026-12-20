package edu.vsu.uis;

import java.util.Objects;

/**
 * Учебный курс.
 */
public class Course {
    private final int id;
    private String name;
    private float hours;

    public Course(int id, String name, float hours) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID курса должен быть положительным числом.");
        }
        this.id = id;
        setName(name);
        setHours(hours);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название курса не может быть пустым.");
        }
        this.name = name.trim();
    }

    public float getHours() {
        return hours;
    }

    public void setHours(float hours) {
        if (hours <= 0) {
            throw new IllegalArgumentException("Количество часов в неделю должно быть больше 0.");
        }
        this.hours = hours;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Course)) return false;
        Course course = (Course) o;
        return id == course.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return String.format("Курс #%d \"%s\" (%.1f ч/нед.)", id, name, hours);
    }
}
