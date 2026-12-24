# Лабораторная 16. Менеджеры компоновки

В `JFrame` установлен `BorderLayout` (NORTH, WEST, EAST, CENTER, SOUTH). В центре
лежит `JPanel` с `FlowLayout`, внизу ещё один `JPanel` с `GridLayout(2, 4)`.

Если менять размер окна, видно, как `BorderLayout` тянет центральную часть,
`FlowLayout` переносит кнопки на новую строку, а `GridLayout` делит панель на
одинаковые ячейки.

Запуск:

```
javac -encoding UTF-8 -d out src/lab16/*.java
java -cp out lab16.LayoutManagersDemo
```
