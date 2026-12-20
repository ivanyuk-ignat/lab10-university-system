package edu.vsu.uis;

import java.util.Objects;

/**
 * Кафедра (institute), входящая в состав факультета.
 */
public class Institute {
    private String name;
    private String address;

    public Institute(String name, String address) {
        setName(name);
        setAddress(address);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название кафедры не может быть пустым.");
        }
        this.name = name.trim();
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        if (address == null || address.isBlank()) {
            throw new IllegalArgumentException("Адрес кафедры не может быть пустым.");
        }
        this.address = address.trim();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Institute)) return false;
        Institute institute = (Institute) o;
        return name.equalsIgnoreCase(institute.name) && address.equalsIgnoreCase(institute.address);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name.toLowerCase(), address.toLowerCase());
    }

    @Override
    public String toString() {
        return String.format("%s (%s)", name, address);
    }
}
