package edu.vsu.uis;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Научный проект.
 */
public class Project {
    private String name;
    private LocalDate start;
    private LocalDate end;
    private final List<Participation> participations = new ArrayList<>();

    public Project(String name, LocalDate start, LocalDate end) {
        setName(name);
        this.start = Objects.requireNonNull(start, "Дата начала проекта не может быть null.");
        this.end = Objects.requireNonNull(end, "Дата окончания проекта не может быть null.");
        if (end.isBefore(start)) {
            throw new IllegalArgumentException("Дата окончания проекта не может быть раньше даты начала.");
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название проекта не может быть пустым.");
        }
        this.name = name.trim();
    }

    public LocalDate getStart() {
        return start;
    }

    public LocalDate getEnd() {
        return end;
    }

    public List<Participation> getParticipations() {
        return Collections.unmodifiableList(participations);
    }

    public Participation addParticipant(ResearchAssociate associate, int hours) {
        Objects.requireNonNull(associate, "Научный сотрудник не может быть null.");
        for (Participation p : participations) {
            if (p.getResearchAssociate().equals(associate)) {
                throw new IllegalStateException("Сотрудник уже участвует в этом проекте.");
            }
        }
        Participation participation = new Participation(associate, this, hours);
        participations.add(participation);
        associate.addParticipation(participation);
        return participation;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Project)) return false;
        Project project = (Project) o;
        return name.equalsIgnoreCase(project.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name.toLowerCase());
    }

    @Override
    public String toString() {
        return String.format("Проект \"%s\" (%s — %s, участников: %d)",
                name, start, end, participations.size());
    }
}
