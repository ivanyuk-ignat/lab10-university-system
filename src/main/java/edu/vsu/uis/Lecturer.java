package edu.vsu.uis;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Преподаватель — научный сотрудник, ведущий учебные курсы.
 */
public class Lecturer extends ResearchAssociate {
    private final List<Course> courses = new ArrayList<>();

    public Lecturer(int ssNo, String name, String email, String fieldOfStudy) {
        super(ssNo, name, email, fieldOfStudy);
    }

    public List<Course> getCourses() {
        return Collections.unmodifiableList(courses);
    }

    public boolean assignCourse(Course course) {
        Objects.requireNonNull(course, "Курс не может быть null.");
        if (courses.contains(course)) {
            return false;
        }
        courses.add(course);
        return true;
    }

    public boolean removeCourse(Course course) {
        return courses.remove(course);
    }

    @Override
    public String getRole() {
        return "Преподаватель";
    }
}
