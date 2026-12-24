# Лабораторная 3. Наследование

`Employee` - общий класс сотрудника (имя, оклад, методы `work` и `calculateSalary`).
От него наследуются `Manager` (добавляет надбавку) и `Developer` (добавляет язык
программирования).

Польза: общий код описан один раз, наследников можно хранить в массиве `Employee[]`
и обрабатывать одинаково.

Минусы: наследник зависит от родителя, изменение `Employee` может сломать `Manager`
и `Developer`. Наследование стоит применять только для отношения «является».

Файлы: `src/lab03/Employee.java`, `Manager.java`, `Developer.java`, `InheritanceDemo.java`.

Запуск:

```
javac -encoding UTF-8 -d out src/lab03/*.java
java -cp out lab03.InheritanceDemo
```
