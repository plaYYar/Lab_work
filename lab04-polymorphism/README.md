# Лабораторная 4. Полиморфизм

Абстрактный класс `Shape`, от него `Circle`, `Rectangle`, `Triangle`. У каждой фигуры
свой `area()` и `perimeter()`. В `main` фигуры лежат в одном массиве `Shape[]`,
и для каждой вызывается один и тот же метод.

Польза: не нужны проверки типов и отдельные циклы для каждой фигуры, новую фигуру
можно добавить без изменения этого кода.

Минус: не всегда очевидно, какой именно метод сработает; вызов идёт через
динамическую привязку.

Файлы: `src/lab04/Shape.java`, `Circle.java`, `Rectangle.java`, `Triangle.java`,
`PolymorphismDemo.java`.

Запуск:

```
javac -encoding UTF-8 -d out src/lab04/*.java
java -cp out lab04.PolymorphismDemo
```
