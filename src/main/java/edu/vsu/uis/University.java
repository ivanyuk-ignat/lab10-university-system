package edu.vsu.uis;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Корневой класс системы «Университетская информационная система».
 * Координирует работу с факультетами, кафедрами, сотрудниками, курсами и проектами.
 */
public class University {
    private final String name;
    private final List<Faculty> faculties = new ArrayList<>();
    private final List<Employee> employees = new ArrayList<>();
    private final List<Course> courses = new ArrayList<>();
    private final List<Project> projects = new ArrayList<>();

    public University(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название университета не может быть пустым.");
        }
        this.name = name.trim();
    }

    public String getName() {
        return name;
    }

    public List<Faculty> getFaculties() {
        return Collections.unmodifiableList(faculties);
    }

    public List<Employee> getEmployees() {
        return Collections.unmodifiableList(employees);
    }

    public List<Course> getCourses() {
        return Collections.unmodifiableList(courses);
    }

    public List<Project> getProjects() {
        return Collections.unmodifiableList(projects);
    }

    public int getNumberOfEmployees() {
        return employees.size();
    }

    // UC01: Зарегистрировать сотрудника
    public void registerEmployee(Employee employee) {
        Objects.requireNonNull(employee, "Сотрудник не может быть null.");
        if (findEmployeeBySsNo(employee.getSsNo()) != null) {
            throw new IllegalStateException("Сотрудник с ssNo=" + employee.getSsNo() + " уже зарегистрирован.");
        }
        employees.add(employee);
    }

    // UC02: Добавить факультет
    public void addFaculty(Faculty faculty) {
        Objects.requireNonNull(faculty, "Факультет не может быть null.");
        if (findFacultyByName(faculty.getName()) != null) {
            throw new IllegalStateException("Факультет \"" + faculty.getName() + "\" уже существует.");
        }
        faculties.add(faculty);
    }

    // UC03: Назначить декана факультета
    public void assignDean(String facultyName, int employeeSsNo) {
        Faculty faculty = findFacultyByName(facultyName);
        if (faculty == null) {
            throw new IllegalArgumentException("Факультет не найден: " + facultyName);
        }
        Employee employee = findEmployeeBySsNo(employeeSsNo);
        if (employee == null) {
            throw new IllegalArgumentException("Сотрудник с ssNo=" + employeeSsNo + " не найден.");
        }
        faculty.setDean(employee);
    }

    // UC04: Добавить кафедру
    public void addInstitute(String facultyName, Institute institute) {
        Faculty faculty = findFacultyByName(facultyName);
        if (faculty == null) {
            throw new IllegalArgumentException("Факультет не найден: " + facultyName);
        }
        if (!faculty.addInstitute(institute)) {
            throw new IllegalStateException("Кафедра \"" + institute.getName() + "\" уже существует на факультете.");
        }
    }

    // UC05: Прикрепить научного сотрудника к кафедре
    public void attachResearcherToInstitute(int ssNo, String facultyName, String instituteName) {
        Employee employee = findEmployeeBySsNo(ssNo);
        if (!(employee instanceof ResearchAssociate)) {
            throw new IllegalArgumentException("Научный сотрудник с ssNo=" + ssNo + " не найден.");
        }
        Faculty faculty = findFacultyByName(facultyName);
        if (faculty == null) {
            throw new IllegalArgumentException("Факультет не найден: " + facultyName);
        }
        Institute institute = faculty.findInstituteByName(instituteName);
        if (institute == null) {
            throw new IllegalArgumentException("Кафедра не найдена: " + instituteName);
        }
        ResearchAssociate associate = (ResearchAssociate) employee;
        if (!associate.addInstitute(institute)) {
            throw new IllegalStateException("Сотрудник уже прикреплён к этой кафедре.");
        }
    }

    // UC06: Создать учебный курс
    public void createCourse(Course course) {
        Objects.requireNonNull(course, "Курс не может быть null.");
        if (findCourseById(course.getId()) != null) {
            throw new IllegalStateException("Курс с ID=" + course.getId() + " уже существует.");
        }
        courses.add(course);
    }

    // UC07: Назначить курс преподавателю
    public boolean assignCourseToLecturer(int courseId, int lecturerSsNo) {
        Course course = findCourseById(courseId);
        if (course == null) {
            throw new IllegalArgumentException("Курс с ID=" + courseId + " не найден.");
        }
        Employee employee = findEmployeeBySsNo(lecturerSsNo);
        if (!(employee instanceof Lecturer)) {
            throw new IllegalArgumentException("Преподаватель с ssNo=" + lecturerSsNo + " не найден.");
        }
        Lecturer lecturer = (Lecturer) employee;
        return lecturer.assignCourse(course);
    }

    // UC08: Создать научный проект
    public void createProject(Project project) {
        Objects.requireNonNull(project, "Проект не может быть null.");
        if (findProjectByName(project.getName()) != null) {
            throw new IllegalStateException("Проект \"" + project.getName() + "\" уже существует.");
        }
        projects.add(project);
    }

    // UC09: Записать научного сотрудника в проект
    public Participation enrollInProject(String projectName, int associateSsNo, int hours) {
        Project project = findProjectByName(projectName);
        if (project == null) {
            throw new IllegalArgumentException("Проект не найден: " + projectName);
        }
        Employee employee = findEmployeeBySsNo(associateSsNo);
        if (!(employee instanceof ResearchAssociate)) {
            throw new IllegalArgumentException("Научный сотрудник с ssNo=" + associateSsNo + " не найден.");
        }
        return project.addParticipant((ResearchAssociate) employee, hours);
    }

    public Employee findEmployeeBySsNo(int ssNo) {
        for (Employee employee : employees) {
            if (employee.getSsNo() == ssNo) {
                return employee;
            }
        }
        return null;
    }

    public Faculty findFacultyByName(String facultyName) {
        if (facultyName == null) {
            return null;
        }
        for (Faculty faculty : faculties) {
            if (faculty.getName().equalsIgnoreCase(facultyName.trim())) {
                return faculty;
            }
        }
        return null;
    }

    public Course findCourseById(int courseId) {
        for (Course course : courses) {
            if (course.getId() == courseId) {
                return course;
            }
        }
        return null;
    }

    public Project findProjectByName(String projectName) {
        if (projectName == null) {
            return null;
        }
        for (Project project : projects) {
            if (project.getName().equalsIgnoreCase(projectName.trim())) {
                return project;
            }
        }
        return null;
    }

    // UC10: Просмотреть сводку по университету
    public String buildSummary() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== ").append(name).append(" ===\n");
        sb.append("Всего сотрудников (getNumberOfEmployees): ").append(getNumberOfEmployees()).append('\n');
        sb.append("Статический счётчик Employee.counter: ").append(Employee.getCounter()).append("\n\n");

        sb.append("Факультеты и кафедры:\n");
        if (faculties.isEmpty()) {
            sb.append("  (нет данных)\n");
        } else {
            for (Faculty f : faculties) {
                sb.append("  - ").append(f).append('\n');
                for (Institute inst : f.getInstitutes()) {
                    sb.append("      * Кафедра: ").append(inst).append('\n');
                }
            }
        }

        sb.append("\nСотрудники:\n");
        if (employees.isEmpty()) {
            sb.append("  (нет данных)\n");
        } else {
            for (Employee e : employees) {
                sb.append("  - ").append(e).append('\n');
                if (e instanceof ResearchAssociate) {
                    ResearchAssociate ra = (ResearchAssociate) e;
                    if (!ra.getInstitutes().isEmpty()) {
                        sb.append("      Кафедры: ").append(ra.getInstitutes()).append('\n');
                    }
                    if (!ra.getParticipations().isEmpty()) {
                        sb.append("      Проекты:\n");
                        for (Participation p : ra.getParticipations()) {
                            sb.append("        * ").append(p.getProject().getName())
                              .append(" (").append(p.getHours()).append(" ч.)\n");
                        }
                    }
                }
                if (e instanceof Lecturer) {
                    Lecturer l = (Lecturer) e;
                    if (!l.getCourses().isEmpty()) {
                        sb.append("      Курсы:\n");
                        for (Course c : l.getCourses()) {
                            sb.append("        * ").append(c).append('\n');
                        }
                    }
                }
            }
        }

        sb.append("\nУчебные курсы:\n");
        if (courses.isEmpty()) {
            sb.append("  (нет данных)\n");
        } else {
            for (Course c : courses) {
                sb.append("  - ").append(c).append('\n');
            }
        }

        sb.append("\nНаучные проекты:\n");
        if (projects.isEmpty()) {
            sb.append("  (нет данных)\n");
        } else {
            for (Project p : projects) {
                sb.append("  - ").append(p).append('\n');
                for (Participation part : p.getParticipations()) {
                    sb.append("      * ").append(part.getResearchAssociate().getName())
                      .append(" — ").append(part.getHours()).append(" ч.\n");
                }
            }
        }
        return sb.toString();
    }
}
