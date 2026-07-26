# Sports Tournament Management System

## Как запустить

1. Установи MySQL (или используй существующий сервер).
2. Выполни `schema.sql` в MySQL (создаст базу `tournament_db` и все таблицы).
3. В IntelliJ IDEA: File → New → Project from Existing Sources → укажи папку `src`.
4. Подключи MySQL Connector/J (JDBC-драйвер):
   - File → Project Structure → Libraries → + → добавь mysql-connector-j-x.x.x.jar
   - Скачать: https://dev.mysql.com/downloads/connector/j/
5. В `db/DatabaseConnection.java` пропиши свой пароль от MySQL (переменная PASSWORD).
6. Запусти `Main.java` — появится консольное меню.

## Структура проекта

```
com.tournament
 ├── Person.java (abstract)
 ├── Player.java (abstract, extends Person, implements Rankable)
 ├── IndividualPlayer.java (extends Player)
 ├── TeamPlayer.java (extends Player)
 ├── Organizer.java (extends Person)
 ├── Sport.java (abstract)
 ├── FootballSport.java / ChessSport.java / TennisSport.java (extends Sport)
 ├── Rankable.java (interface)
 ├── Payable.java (interface)
 ├── Team.java (implements Rankable)
 ├── Match.java
 ├── Tournament.java (implements Payable)
 ├── Main.java (console menu, switch-based)
 ├── exceptions/
 │    ├── DuplicateRegistrationException.java
 │    ├── TeamFullException.java
 │    └── InvalidScoreException.java
 └── db/
      ├── DatabaseConnection.java
      ├── PlayerDAO.java
      ├── TeamDAO.java
      ├── TournamentDAO.java
      └── MatchDAO.java
```

## Важно перед защитой

Обязательно проверь, что сам можешь объяснить (спросят на защите):
- Зачем Person/Player/Sport - abstract, а не просто class?
- Где используется overriding, где overloading?
- Где именно "parent reference to child object" (см. Match.java: playerA/playerB
  объявлены как Player, но хранят TeamPlayer/IndividualPlayer)?
- Как работает polymorphism в Sport.calculatePoints() при вызове из Match.setResult()?
- Как выглядит try/catch вокруг DAO-вызовов в Main.java?
