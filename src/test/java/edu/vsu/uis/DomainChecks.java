package edu.vsu.uis;

import java.time.LocalDate;

/**
 * Простые проверки предметных ограничений без сторонних библиотек.
 * Запуск:
 *   javac -encoding UTF-8 -d out src/main/java/edu/vsu/uis/*.java src/test/java/edu/vsu/uis/DomainChecks.java
 *   java -Dfile.encoding=UTF-8 -cp out edu.vsu.uis.DomainChecks
 */
public class DomainChecks {
    public static void main(String[] args) {
        Employee.resetCounter();
        University uni = new University("Тестовый университет");

        Faculty fkn = new Faculty("ФКН");
        uni.addFaculty(fkn);
        uni.addInstitute("ФКН", new Institute("ИСиТ", "Университетская пл., 1"));

        AdministrativeEmployee dean = new AdministrativeEmployee(1, "Иванов И.И.", "dean@example.org");
        ResearchAssociate ra = new ResearchAssociate(2, "Петрова А.С.", "petrova@example.org", "AI");
        Lecturer lec = new Lecturer(3, "Сидоров В.П.", "sidorov@example.org", "UML");

        uni.registerEmployee(dean);
        uni.registerEmployee(ra);
        uni.registerEmployee(lec);

        check(uni.getNumberOfEmployees() == 3, "Ожидалось 3 сотрудника");
        check(Employee.getCounter() == 3, "Статический счётчик должен быть 3");

        uni.assignDean("ФКН", 1);
        check(fkn.getDean().equals(dean), "Декан должен быть назначен");

        uni.attachResearcherToInstitute(2, "ФКН", "ИСиТ");
        Course course = new Course(101, "UML", 4.0f);
        uni.createCourse(course);

        check(uni.assignCourseToLecturer(101, 3), "Первое назначение курса должно вернуть true");
        check(!uni.assignCourseToLecturer(101, 3), "Повторное назначение курса должно вернуть false");

        boolean rejectedNonLecturer = false;
        try {
            uni.assignCourseToLecturer(101, 2);
        } catch (IllegalArgumentException ex) {
            rejectedNonLecturer = true;
        }
        check(rejectedNonLecturer, "Нельзя назначить курс сотруднику без роли Lecturer");

        Project proj = new Project("Анализ данных", LocalDate.of(2026, 9, 1), LocalDate.of(2027, 6, 30));
        uni.createProject(proj);
        uni.enrollInProject("Анализ данных", 2, 100);

        boolean duplicateParticipationRejected = false;
        try {
            uni.enrollInProject("Анализ данных", 2, 50);
        } catch (IllegalStateException ex) {
            duplicateParticipationRejected = true;
        }
        check(duplicateParticipationRejected, "Повторное участие в проекте должно отклоняться");

        System.out.println("Все проверки DomainChecks успешно пройдены!");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError("Проверка не пройдена: " + message);
        }
    }
}
