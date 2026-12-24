# Лабораторная 15. XML-парсер и JTree

XML разбирается стандартным DOM-парсером (`DocumentBuilder`). Из документа строится
дерево `JTree`: теги это узлы `<имя>`, текст внутри тега выводится отдельным узлом.
Атрибуты не выводятся, в задании их нет. Файл выбирается кнопкой через `JFileChooser`.

Для проверки без окна есть консольный режим:

```
java -cp out lab15.XmlTreeViewer --dump sample.xml
```

Запуск окна:

```
javac -encoding UTF-8 -d out src/lab15/*.java
java -cp out lab15.XmlTreeViewer
```
