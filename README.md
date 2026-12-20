# Университетская информационная система (Лабораторная работа № 10)

UML-моделирование, реализация на Java и обратный инжиниринг для предметной области **«Университетская информационная система»** (только научно-педагогический и административный состав университета, без студентов и авторизации).

## Структура репозитория

| Путь | Содержание |
|---|---|
| `src/main/java/edu/vsu/uis/` | Исходный код на Java (10 предметных классов + консольный интерфейс `Main`) |
| `src/test/java/edu/vsu/uis/DomainChecks.java` | Проверки ограничений предметной области без сторонних библиотек |
| `docs/diagrams/` | Готовые PNG-диаграммы (Use Case, Class, Sequence UC07, Activity UC07) |
| `docs/plantuml/` | Исходники диаграмм в формате PlantUML (`.puml`) |
| `docs/screenshots/` | Папка для скриншота локального запуска (`execution.png`) |
| `model/` | Папка для редактируемых проектов Visual Paradigm (`.vpp`) |
| `evidence/input-example.txt` | Пример последовательности команд для интерактивного меню |
| `docs/VP_GUIDE.md` | Пошаговая инструкция по Visual Paradigm и публикации на GitHub |

## Запуск

Требуется JDK 17 или новее. Сторонних библиотек нет.

### Windows (PowerShell)
```powershell
.\run.ps1 -Demo    # демонстрационный запуск
.\run.ps1 -Check   # компиляция и проверки DomainChecks
.\run.ps1          # интерактивное меню
```

### Linux / macOS
```bash
chmod +x run.sh
./run.sh --demo
./run.sh --check
./run.sh
```

### Вручную через терминал
```bash
javac -encoding UTF-8 -d out src/main/java/edu/vsu/uis/*.java
java -Dfile.encoding=UTF-8 -cp out edu.vsu.uis.Main --demo
```

## Прецеденты (Use Cases) и соответствие коду

| Прецедент | Команда меню | Метод `Main` | Метод предметной области |
|---|---|---|---|
| UC01: Зарегистрировать сотрудника | 1 | `handleRegisterEmployee()` | `University.registerEmployee()` |
| UC02: Добавить факультет | 2 | `handleAddFaculty()` | `University.addFaculty()` |
| UC03: Назначить декана факультета | 3 | `handleAssignDean()` | `University.assignDean()` |
| UC04: Добавить кафедру | 4 | `handleAddInstitute()` | `University.addInstitute()` |
| UC05: Прикрепить научного сотрудника к кафедре | 5 | `handleAttachResearcher()` | `University.attachResearcherToInstitute()` |
| UC06: Создать учебный курс | 6 | `handleCreateCourse()` | `University.createCourse()` |
| **UC07: Назначить курс преподавателю** | **7** | **`handleAssignCourseToLecturer()`** | **`University.assignCourseToLecturer()` → `Lecturer.assignCourse()`** |
| UC08: Создать научный проект | 8 | `handleCreateProject()` | `University.createProject()` |
| UC09: Записать научного сотрудника в проект | 9 | `handleEnrollInProject()` | `University.enrollInProject()` → `Project.addParticipant()` |
| UC10: Просмотреть сводку по университету | 10 | `handleViewSummary()` | `University.buildSummary()` |

## Диаграммы

### Диаграмма прецедентов (Use Case Diagram)
![Use Case Diagram](docs/diagrams/use-case-diagram.png)

### Диаграмма классов (Class Diagram)
![Class Diagram](docs/diagrams/class-diagram.png)

### Диаграмма последовательностей — UC07: Назначить курс преподавателю
![Sequence Diagram UC07](docs/diagrams/sequence-uc07.png)

### Диаграмма активностей — UC07: Назначить курс преподавателю
![Activity Diagram UC07](docs/diagrams/activity-uc07.png)
