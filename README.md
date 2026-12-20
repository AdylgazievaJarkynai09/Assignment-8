# Java: Classes and Objects

Набор из 11 задач по теме «Классы и объекты» (Java). Каждая задача — отдельный файл `TaskN.java` с публичным классом `TaskN` и методом `main`. Вспомогательные классы (`Student`, `Point`, `Fraction` и т.д.) вложены в него как `static class`, поэтому одинаковые имена в разных задачах не конфликтуют, а пакеты не нужны.

## Структура проекта

```
src/
├── Task1.java    Student Grades
├── Task2.java    Point Distance
├── Task3.java    Rectangle Area
├── Task4.java    Temperature Records
├── Task5.java    Bank Account
├── Task6.java    Circle Properties
├── Task7.java    Student Exam Records
├── Task8.java    Fraction Operations
├── Task9.java    Employee Salary
├── Task10.java   Library Book
└── Task11.java   Date Class
```

## Требования

- JDK 11 или новее (разработано и проверено на JDK 21)
- IntelliJ IDEA или любой терминал

## Как запустить

### В IntelliJ IDEA
1. **File → New → Project** (Java), создайте проект.
2. Перетащите все файлы `Task*.java` в папку `src`.
3. Откройте нужный файл, нажмите зелёный треугольник рядом с `public class TaskN` → **Run**.
4. Ввод данных набирайте в окне **Run** внизу. Для задачи 5 (операции читаются до конца ввода) завершите ввод сочетанием **Ctrl+D** (macOS/Linux) или **Ctrl+Z, Enter** (Windows).

### Из терминала
```bash
javac Task1.java
java Task1
```
Для проверки с готовым вводом:
```bash
java Task1 < input.txt
```
С JDK 11+ можно запускать и без компиляции: `java Task1.java`.

## Описание задач

### Task 1 — Student Grades
Класс `Student` (`name`, `surname`, `grade`). Читаем `n` студентов, выводим тех, у кого оценка строго больше 75.

```
Вход:               Выход:
3                   Alice Grace 80
Alice Grace 80      Charlie Johnson 90
Bob Joe 70
Charlie Johnson 90
```

### Task 2 — Point Distance
Класс `Point` (`x`, `y`) с методом `distance(Point p)` — евклидово расстояние. Результат округляется до 2 знаков (формат с точкой, `Locale.US`).

```
Вход:   Выход:
1 2     5.00
4 6
```

### Task 3 — Rectangle Area
Класс `Rectangle` (`width`, `height`), метод `area()`. Для каждого из `n` прямоугольников выводим площадь.

```
Вход:   Выход:
2       12
3 4     30
5 6
```

### Task 4 — Temperature Records
Класс `Temperature` (`city`, `value`) с методами `getTemperature()` и `toString()`. Объекты хранятся в `List`, находим максимум и выводим **все** города с максимальной температурой.

```
Вход:        Выход:
5            Berlin 25
Paris 20     Madrid 25
London 18
Berlin 25
Rome 22
Madrid 25
```

### Task 5 — Bank Account
Класс `BankAccount` (`accountNumber`, `balance`), методы `deposit(int)` и `withdraw(int)`. Первая строка ввода — начальный баланс, далее операции `deposit X` / `withdraw X` до конца ввода. Выводится итоговый баланс.

Допущения: номер счёта во вводе не задан, поэтому используется фиксированное значение `1`; снятие суммы, большей баланса, игнорируется.

```
Вход:           Выход:
1000            1600
deposit 500
withdraw 200
deposit 300
```

### Task 6 — Circle Properties
Класс `Circle` (`radius`), методы `area()` и `circumference()`. Для каждого круга выводятся площадь и длина окружности с 2 знаками после запятой.

```
Вход:   Выход:
2       3.14 6.28
1       28.27 18.85
3
```

### Task 7 — Student Exam Records
Класс `Student` (`name`, `mathScore`, `physicsScore`, `chemistryScore`), методы:
- `average()` — среднее по трём предметам;
- `hasPassed()` — `true`, если все оценки ≥ 50.

Выводятся имена сдавших и их средний балл.

```
Вход:                Выход:
3                    Alice 80.0
Alice 70 80 90       Charlie 50.0
Bob 40 60 55
Charlie 50 50 50
```

### Task 8 — Fraction Operations
Класс `Fraction` (`numerator`, `denominator`), метод `add(Fraction)` складывает дроби и сокращает результат через НОД (алгоритм Евклида).

```
Вход:   Выход:
1 2     5/4
3 4
```

### Task 9 — Employee Salary
Класс `Employee` (`name`, `salary`). Считаем среднюю зарплату и выводим имена сотрудников с зарплатой строго выше средней.

```
Вход:           Выход:
3               Bob
Alice 1000
Bob 1500
Charlie 500
```

### Task 10 — Library Book
Класс `Book` (`title`, `author`, `year`). Выводятся книги, изданные после 2000 года.

Название может состоять из нескольких слов, поэтому строка разбирается с конца: последний токен — год, предпоследний — автор, всё остальное — название.

```
Вход:                         Выход:
3                             Python Basics Mary 2005
Java Programming John 1999    Algorithms Tom 2010
Python Basics Mary 2005
Algorithms Tom 2010
```

### Task 11 — Date Class
Класс `Date` (`day`, `month`, `year`), реализует `Comparable<Date>`.

| Метод | Что делает |
|---|---|
| конструкторы | по умолчанию (01.01.1970) и с параметрами `(day, month, year)` |
| `isValidDate()` | проверяет диапазоны и количество дней в месяце, учитывает високосные годы (29 февраля) |
| `updateDate(d, m, y)` | меняет дату только если новая дата валидна, иначе печатает ошибку |
| `getDayOfWeek()` | день недели («Monday», …); отсчёт от 01.01.0001 (понедельник) |
| `calculateDifference(other)` | разница в днях (по модулю) с учётом високосных лет |
| `printDate()` | вывод вида `January 1, 2023` |
| `compareTo(other)` | порядок: год → месяц → день, работает с `Collections.sort()` |

Метод `main` демонстрирует: создание валидных и невалидных дат, обновление, день недели, разницу между датами и сортировку `ArrayList<Date>`, а также сообщения об ошибках.

Пример вывода:
```
d1 valid: true
d2 valid: false
d3 valid: true
Error: d2 is not a valid date.
Error: invalid date 31/4/2023, update rejected.
January 1, 2023
Day of week: Sunday
Difference d1-d3: 424 days
Sorted:
December 25, 2022
January 10, 2023
March 1, 2024
March 5, 2024
```

## Примечания

- Для чтения ввода используется `Scanner`; вещественные числа форматируются через `String.format(Locale.US, ...)`, чтобы разделителем всегда была точка.
- Во всех задачах данные каждой записи хранятся в объектах соответствующего класса, как требует условие.
