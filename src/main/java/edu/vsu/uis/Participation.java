package edu.vsu.uis;

import java.util.Objects;

/**
 * Класс-ассоциация участия научного сотрудника в научном проекте.
 */
public class Participation {
    private final ResearchAssociate researchAssociate;
    private final Project project;
    private final int hours;

    public Participation(ResearchAssociate researchAssociate, Project project, int hours) {
        this.researchAssociate = Objects.requireNonNull(researchAssociate, "Научный сотрудник не может быть null.");
        this.project = Objects.requireNonNull(project, "Проект не может быть null.");
        if (hours <= 0) {
            throw new IllegalArgumentException("Количество часов участия должно быть положительным.");
        }
        this.hours = hours;
    }

    public ResearchAssociate getResearchAssociate() {
        return researchAssociate;
    }

    public Project getProject() {
        return project;
    }

    public int getHours() {
        return hours;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Participation)) return false;
        Participation that = (Participation) o;
        return researchAssociate.equals(that.researchAssociate) && project.equals(that.project);
    }

    @Override
    public int hashCode() {
        return Objects.hash(researchAssociate, project);
    }

    @Override
    public String toString() {
        return String.format("%s -> проект \"%s\" (%d ч.)",
                researchAssociate.getName(), project.getName(), hours);
    }
}
