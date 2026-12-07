# Практика 8. Кинофестиваль: правила рейтинга и рефакторинг

Продолжение своей практики 7 (festival05) + классы рейтинга. JDK 21, без Maven.

## Запуск (из папки festival06)

```
javac -encoding UTF-8 --release 21 -d out src/festival/*.java
java -cp out festival.Main
```

Проверки (по одной):

```
javac -encoding UTF-8 --release 21 -d out src/festival/*.java checks/festival/Step01.java
java -cp out festival.Step01
```

Аналогично для `Step02` и `Step03`.

## Что сделано

- `BestRatingStrategy.score` — максимум оценок без сортировки списка фильма.
- `RankingService.rank` — фильмы без оценок пропускаются до вызова `score`, сортировка: балл ↓, ID ↑.
- Вывод рейтинга перенесён из `FestivalConsole.printRanking` в `FestivalReport.print`, в консоли осталось делегирование.
- Меню: 5 — средний рейтинг, 6 — лучший рейтинг, 7 — шорт-лист из практики 7.

## Результаты

- Средняя оценка: 1, 3, 4, 2, 5
- Лучшая оценка: 2, 5, 1, 4, 3
- Каталог после рейтингов: 3, 1, 6, 2, 5, 4
- Step01 OK, Step02 OK, Step03 OK
- Вывод пунктов 5 и 6 до переноса и после переноса совпадает построчно.
