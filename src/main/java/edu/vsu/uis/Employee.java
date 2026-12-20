package edu.vsu.uis;

import java.util.Objects;

/**
 * Абстрактный базовый класс для всех сотрудников университета.
 */
public abstract class Employee {
    private static int counter = 0;

    private final int ssNo;
    private String name;
    private String email;

    protected Employee(int ssNo, String name, String email) {
        if (ssNo <= 0) {
            throw new IllegalArgumentException("Социальный номер (ssNo) должен быть положительным.");
        }
        this.ssNo = ssNo;
        setName(name);
        setEmail(email);
        counter++;
    }

    public int getSsNo() {
        return ssNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Имя сотрудника не может быть пустым.");
        }
        this.name = name.trim();
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null || email.isBlank() || !email.contains("@")) {
            throw new IllegalArgumentException("Некорректный адрес электронной почты.");
        }
        this.email = email.trim();
    }

    public static int getCounter() {
        return counter;
    }

    public static void resetCounter() {
        counter = 0;
    }

    public abstract String getRole();

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Employee)) return false;
        Employee employee = (Employee) o;
        return ssNo == employee.ssNo;
    }

    @Override
    public int hashCode() {
        return Objects.hash(ssNo);
    }

    @Override
    public String toString() {
        return String.format("%s [ssNo=%d, name=%s, email=%s]", getRole(), ssNo, name, email);
    }
}
