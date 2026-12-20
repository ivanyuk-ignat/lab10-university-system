# Как собрать `.vpp` модели в Visual Paradigm и сдать работу

## 1. Подготовка
1. Скачай и установи пробную версию **Visual Paradigm** (Desktop, не Online — в Desktop есть генерация кода и Reverse Engineering).
2. Создай папку проекта и распакуй в неё этот архив.

## 2. Исходная модель и Reverse Engineering (Java)
1. В Visual Paradigm: **Project → New** → сохрани как `model/InitialDesign.vpp`.
2. Перейди на вкладку **Tools → Code → Instant Reverse**.
3. Выбери язык **Java**, укажи папку `src/main/java/edu/vsu/uis` и нажми **OK**.
4. Открой сгенерированную **Class Diagram** — она будет точно соответствовать твоему Java-коду.
5. Убедись, что связи и кратности видны корректно (при необходимости поправь расположение блоков и подпиши роли, например `+dean`).
6. Экспортируй диаграмму: **Project → Export → Active Diagram as Image** → `docs/diagrams/class-diagram.png`.

## 3. Поведенческие диаграммы
Сохрани копию проекта как `model/UniversityInfoSystem.vpp` и добавь три диаграммы (опирайся на файлы в `docs/plantuml/` — их можно открыть на https://www.plantuml.com/plantuml или в плагине PlantUML, чтобы удобно срисовать):
1. **Use Case Diagram** (`docs/diagrams/use-case-diagram.png`) — актор `Оператор университета` и прецеденты `UC01`–`UC10`.
2. **Sequence Diagram** (`docs/diagrams/sequence-uc07.png`) — для **UC07: Назначить курс преподавателю**. Объекты `Main`, `University`, `Lecturer` перетаскивай прямо из **Model Explorer**, а методы (`assignCourseToLecturer`, `findCourseById`, `findEmployeeBySsNo`, `assignCourse`) выбирай из существующих операций классов!
3. **Activity Diagram** (`docs/diagrams/activity-uc07.png`) — поток проверок и действий для **UC07**.

## 4. Компиляция, запуск и скриншот
В терминале в корне проекта выполни:
```bash
javac -encoding UTF-8 -d out src/main/java/edu/vsu/uis/*.java
java -Dfile.encoding=UTF-8 -cp out edu.vsu.uis.Main --demo
```
Сделай скриншот окна терминала с компиляцией и выводом и сохрани его в `docs/screenshots/execution.png`.

## 5. Публикация на GitHub
1. Создай новый публичный репозиторий на GitHub (например, `university-info-system-java`).
2. Залей файлы через терминал:
```bash
git init
git add .
git commit -m "Лабораторная работа №10: УИС (UML + Java)"
git branch -M main
git remote add origin https://github.com/<ТВОЙ_ЛОГИН>/<ИМЯ_РЕПОЗИТОРИЯ>.git
git push -u origin main
```
3. В качестве ответа на лабораторную работу №10 отправь ссылку на свой репозиторий.
