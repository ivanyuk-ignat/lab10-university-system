package edu.vsu.uis;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Факультет университета.
 */
public class Faculty {
    private String name;
    private Employee dean;
    private final List<Institute> institutes = new ArrayList<>();

    public Faculty(String name) {
        setName(name);
    }

    public Faculty(String name, Employee dean) {
        this(name);
        this.dean = dean;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название факультета не может быть пустым.");
        }
        this.name = name.trim();
    }

    public Employee getDean() {
        return dean;
    }

    public void setDean(Employee dean) {
        this.dean = Objects.requireNonNull(dean, "Декан не может быть null.");
    }

    public List<Institute> getInstitutes() {
        return Collections.unmodifiableList(institutes);
    }

    public boolean addInstitute(Institute institute) {
        Objects.requireNonNull(institute, "Кафедра не может быть null.");
        if (findInstituteByName(institute.getName()) != null) {
            return false;
        }
        institutes.add(institute);
        return true;
    }

    public Institute findInstituteByName(String instituteName) {
        if (instituteName == null) {
            return null;
        }
        for (Institute institute : institutes) {
            if (institute.getName().equalsIgnoreCase(instituteName.trim())) {
                return institute;
            }
        }
        return null;
    }

    @Override
    public String toString() {
        String deanInfo = (dean == null) ? "не назначен" : dean.getName();
        return String.format("Факультет \"%s\" (декан: %s, кафедр: %d)", name, deanInfo, institutes.size());
    }
}
