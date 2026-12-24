# Лабораторная 12. Сжатие текстового файла

Программа читает файл и убирает повторяющиеся строки. В сжатом файле сначала идёт
заголовок: сколько строк удалено, сколько уникальных строк и номера строк по порядку.
Дальше записаны сами уникальные строки. По этим данным исходный файл полностью
восстанавливается.

Команды:

```
javac -encoding UTF-8 -d out src/lab12/*.java
java -cp out lab12.TextFileCompressor compress sample.txt compressed.txt
java -cp out lab12.TextFileCompressor restore compressed.txt restored.txt
```
