# Лабораторная 14. Текстовый редактор

Редактор на Swing: `JTextArea` в `JScrollPane`, меню из `JMenuBar`, `JMenu` и
`JMenuItem`. Открытие и сохранение файлов через `JFileChooser`, ошибки и вопрос
о сохранении изменений через `JOptionPane`.

Есть команды «Создать», «Открыть», «Сохранить», «Сохранить как», «Выход».

Запуск:

```
javac -encoding UTF-8 -d out src/lab14/*.java
java -cp out lab14.TextEditorApp
```

Можно сразу открыть файл: `java -cp out lab14.TextEditorApp sample.txt`.
