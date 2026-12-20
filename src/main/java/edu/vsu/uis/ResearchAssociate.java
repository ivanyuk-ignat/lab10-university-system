package edu.vsu.uis;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Научный сотрудник университета.
 */
public class ResearchAssociate extends Employee {
    private String fieldOfStudy;
    private final List<Institute> institutes = new ArrayList<>();
    private final List<Participation> participations = new ArrayList<>();

    public ResearchAssociate(int ssNo, String name, String email, String fieldOfStudy) {
        super(ssNo, name, email);
        setFieldOfStudy(fieldOfStudy);
    }

    public String getFieldOfStudy() {
        return fieldOfStudy;
    }

    public void setFieldOfStudy(String fieldOfStudy) {
        if (fieldOfStudy == null || fieldOfStudy.isBlank()) {
            throw new IllegalArgumentException("Область исследований не может быть пустой.");
        }
        this.fieldOfStudy = fieldOfStudy.trim();
    }

    public List<Institute> getInstitutes() {
        return Collections.unmodifiableList(institutes);
    }

    public boolean addInstitute(Institute institute) {
        Objects.requireNonNull(institute, "Кафедра не может быть null.");
        if (institutes.contains(institute)) {
            return false;
        }
        institutes.add(institute);
        return true;
    }

    public List<Participation> getParticipations() {
        return Collections.unmodifiableList(participations);
    }

    void addParticipation(Participation participation) {
        Objects.requireNonNull(participation, "Участие в проекте не может быть null.");
        if (!participations.contains(participation)) {
            participations.add(participation);
        }
    }

    @Override
    public String getRole() {
        return "Научный сотрудник";
    }

    @Override
    public String toString() {
        return String.format("%s, область исследований: %s", super.toString(), fieldOfStudy);
    }
}
