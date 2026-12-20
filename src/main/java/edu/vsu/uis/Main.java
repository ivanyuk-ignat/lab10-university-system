package edu.vsu.uis;

import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.Scanner;

/**
 * Консольный интерфейс «Университетской информационной системы».
 * Для быстрого демонстрационного прогона запустите с аргументом --demo.
 */
public class Main {
    private final University university;
    private final Scanner scanner;

    public Main(University university, Scanner scanner) {
        this.university = university;
        this.scanner = scanner;
    }

    public static void main(String[] args) {
        University university = new University("Воронежский государственный университет");
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);
        Main app = new Main(university, scanner);

        if (args.length > 0 && "--demo".equalsIgnoreCase(args[0])) {
            app.loadSampleData();
            System.out.println("Демонстрационные данные загружены.");
            System.out.println(university.buildSummary());
            return;
        }

        app.run();
    }

    public void run() {
        while (true) {
            printMenu();
            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1":
                        handleRegisterEmployee();
                        break;
                    case "2":
                        handleAddFaculty();
                        break;
                    case "3":
                        handleAssignDean();
                        break;
                    case "4":
                        handleAddInstitute();
                        break;
                    case "5":
                        handleAttachResearcher();
                        break;
                    case "6":
                        handleCreateCourse();
                        break;
                    case "7":
                        handleAssignCourseToLecturer();
                        break;
                    case "8":
                        handleCreateProject();
                        break;
                    case "9":
                        handleEnrollInProject();
                        break;
                    case "10":
                        handleViewSummary();
                        break;
                    case "11":
                        loadSampleData();
                        System.out.println("Демонстрационные данные добавлены.");
                        break;
                    case "0":
                        System.out.println("Завершение работы.");
                        return;
                    default:
                        System.out.println("Неизвестная команда. Попробуйте снова.");
                }
            } catch (RuntimeException ex) {
                System.out.println("Ошибка: " + ex.getMessage());
            }
            System.out.println();
        }
    }

    private void printMenu() {
        System.out.println("=== Меню УИС ===");
        System.out.println("1.  Зарегистрировать сотрудника (UC01)");
        System.out.println("2.  Добавить факультет (UC02)");
        System.out.println("3.  Назначить декана факультета (UC03)");
        System.out.println("4.  Добавить кафедру (UC04)");
        System.out.println("5.  Прикрепить научного сотрудника к кафедре (UC05)");
        System.out.println("6.  Создать учебный курс (UC06)");
        System.out.println("7.  Назначить курс преподавателю (UC07)");
        System.out.println("8.  Создать научный проект (UC08)");
        System.out.println("9.  Записать научного сотрудника в проект (UC09)");
        System.out.println("10. Просмотреть сводку по университету (UC10)");
        System.out.println("11. Загрузить пример данных");
        System.out.println("0.  Выход");
        System.out.print("Выберите команду: ");
    }

    private void handleRegisterEmployee() {
        System.out.println("Тип сотрудника: 1 - Административный, 2 - Научный, 3 - Преподаватель");
        System.out.print("Ваш выбор: ");
        String type = scanner.nextLine().trim();
        int ssNo = readInt("Социальный номер (ssNo): ");
        String name = readLine("ФИО: ");
        String email = readLine("E-mail: ");

        Employee employee;
        switch (type) {
            case "1":
                employee = new AdministrativeEmployee(ssNo, name, email);
                break;
            case "2":
                employee = new ResearchAssociate(ssNo, name, email, readLine("Область исследований: "));
                break;
            case "3":
                employee = new Lecturer(ssNo, name, email, readLine("Область исследований: "));
                break;
            default:
                throw new IllegalArgumentException("Неверный тип сотрудника.");
        }
        university.registerEmployee(employee);
        System.out.println("Сотрудник зарегистрирован: " + employee);
    }

    private void handleAddFaculty() {
        String name = readLine("Название факультета: ");
        university.addFaculty(new Faculty(name));
        System.out.println("Факультет добавлен: " + name);
    }

    private void handleAssignDean() {
        String facultyName = readLine("Название факультета: ");
        int ssNo = readInt("ssNo сотрудника: ");
        university.assignDean(facultyName, ssNo);
        System.out.println("Декан назначен.");
    }

    private void handleAddInstitute() {
        String facultyName = readLine("Название факультета: ");
        String instituteName = readLine("Название кафедры: ");
        String address = readLine("Адрес кафедры: ");
        university.addInstitute(facultyName, new Institute(instituteName, address));
        System.out.println("Кафедра добавлена.");
    }

    private void handleAttachResearcher() {
        int ssNo = readInt("ssNo научного сотрудника: ");
        String facultyName = readLine("Название факультета: ");
        String instituteName = readLine("Название кафедры: ");
        university.attachResearcherToInstitute(ssNo, facultyName, instituteName);
        System.out.println("Сотрудник прикреплён к кафедре.");
    }

    private void handleCreateCourse() {
        int id = readInt("Уникальный ID курса: ");
        String name = readLine("Название курса: ");
        float hours = readFloat("Количество часов в неделю: ");
        Course course = new Course(id, name, hours);
        university.createCourse(course);
        System.out.println("Курс создан: " + course);
    }

    private void handleAssignCourseToLecturer() {
        int courseId = readInt("ID курса: ");
        int lecturerSsNo = readInt("ssNo преподавателя: ");
        boolean added = university.assignCourseToLecturer(courseId, lecturerSsNo);
        if (added) {
            System.out.println("Курс успешно назначен преподавателю.");
        } else {
            System.out.println("Этот курс уже назначен выбранному преподавателю.");
        }
    }

    private void handleCreateProject() {
        String name = readLine("Название проекта: ");
        LocalDate start = LocalDate.parse(readLine("Дата начала (ГГГГ-ММ-ДД): "));
        LocalDate end = LocalDate.parse(readLine("Дата окончания (ГГГГ-ММ-ДД): "));
        Project project = new Project(name, start, end);
        university.createProject(project);
        System.out.println("Проект создан: " + project);
    }

    private void handleEnrollInProject() {
        String projectName = readLine("Название проекта: ");
        int ssNo = readInt("ssNo научного сотрудника: ");
        int hours = readInt("Количество часов участия: ");
        Participation participation = university.enrollInProject(projectName, ssNo, hours);
        System.out.println("Участие добавлено: " + participation);
    }

    private void handleViewSummary() {
        System.out.println(university.buildSummary());
    }

    private void loadSampleData() {
        Faculty fkn = new Faculty("ФКН");
        university.addFaculty(fkn);

        Institute isit = new Institute("ИСиТ", "Университетская пл., 1");
        Institute pi = new Institute("Программной инженерии", "Университетская пл., 1");
        university.addInstitute("ФКН", isit);
        university.addInstitute("ФКН", pi);

        AdministrativeEmployee dean = new AdministrativeEmployee(1001, "Иванов И.И.", "ivanov@example.org");
        ResearchAssociate researcher = new ResearchAssociate(2001, "Петрова А.С.", "petrova@example.org", "Машинное обучение");
        Lecturer lecturer = new Lecturer(3001, "Сидоров В.П.", "sidorov@example.org", "Проектирование ИС");

        university.registerEmployee(dean);
        university.registerEmployee(researcher);
        university.registerEmployee(lecturer);

        university.assignDean("ФКН", 1001);
        university.attachResearcherToInstitute(2001, "ФКН", "ИСиТ");
        university.attachResearcherToInstitute(3001, "ФКН", "Программной инженерии");

        Course umlCourse = new Course(101, "UML и проектирование систем", 4.0f);
        university.createCourse(umlCourse);
        university.assignCourseToLecturer(101, 3001);

        Project aiProject = new Project("Интеллектуальный анализ данных",
                LocalDate.of(2026, 9, 1), LocalDate.of(2027, 6, 30));
        university.createProject(aiProject);
        university.enrollInProject("Интеллектуальный анализ данных", 2001, 120);
        university.enrollInProject("Интеллектуальный анализ данных", 3001, 60);
    }

    private String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private int readInt(String prompt) {
        return Integer.parseInt(readLine(prompt));
    }

    private float readFloat(String prompt) {
        return Float.parseFloat(readLine(prompt).replace(',', '.'));
    }
}
