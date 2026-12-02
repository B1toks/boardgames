# boardgames — клієнт бази даних PostgreSQL мовою Java

Практична робота №3 з дисципліни «Бази даних». Варіант: **пункт прокату настільних ігор** (база даних `boardgames`).
Програма на Java (JDK 17) через JDBC-драйвер PostgreSQL і Hibernate 5.6 (реалізація Java Persistence API)
створює структуру бази даних, додає записи початкової таблиці «Облік бронювання ігор та кількості гравців»
і виводить її рядки в першій нормальній формі.

## Таблиці бази даних і Entity-класи

| Таблиця | Entity-клас | Первинний ключ | Зв'язки (зовнішні ключі) |
|---|---|---|---|
| `publisher` | `Publisher` | `publisher_id` | 1:N → `game` |
| `visitor` | `Visitor` | `visitor_id` | 1:N → `booking` |
| `mechanic` | `Mechanic` | `mechanic_id` | 1:N → `game_mechanic` |
| `game` | `Game` | `game_id` | N:1 `publisher` (`publisher_id`) |
| `game_mechanic` | `GameMechanic` (+ `GameMechanicId`) | (`game_id`, `mechanic_id`) | N:1 `game`, N:1 `mechanic` — M:N гра ↔ механіка |
| `booking` | `Booking` | `booking_number` | N:1 `visitor` (`visitor_id`) |
| `booking_game` | `BookingGame` (+ `BookingGameId`) | (`booking_number`, `game_id`) | N:1 `booking`, N:1 `game` — M:N бронювання ↔ гра |

`BookingInfoDTO` — рядок початкової таблиці в 1НФ (одна механіка гри в рядку), `MainApp` — створення, наповнення й вибірка.

# Кроки для виконання
1. Встановіть локально PostgreSQL, Maven та Java 17.
1. Створіть базу даних `boardgames` (або використайте базу з практичної роботи №2).
1. Задайте пароль користувача бази даних у змінній середовища `DB_PASSWORD` (ім'я користувача за замовчуванням — `boardgames_app`, його можна змінити змінною `DB_USER`):
   ```powershell
   $env:DB_USER = "postgres"          # якщо підключаєтеся користувачем postgres
   $env:DB_PASSWORD = "<ваш пароль>"
   ```
   Пароль у файлі `src/main/resources/hibernate.cfg.xml` у репозиторії не зберігається.
1. Зберіть програму за допомогою команди: `mvn clean install`.
1. Запустіть програму за допомогою команди: `mvn exec:java -D"exec.mainClass=com.boardgames.MainApp"`.
1. Якщо термінал відображає знаки питання "?" замість українських символів, виконайте `chcp 65001` і `[Console]::OutputEncoding = [System.Text.Encoding]::UTF8`.

# Результати виконання програми
```
[INFO] Scanning for projects...
[INFO] 
[INFO] ---------------------< com.boardgames:boardgames >----------------------
[INFO] Building boardgames 1.0-SNAPSHOT
[INFO]   from pom.xml
[INFO] --------------------------------[ jar ]---------------------------------
[INFO] 
[INFO] --- exec:3.8.0:java (default-cli) @ boardgames ---
Dec 02, 2026 5:05:17 PM org.hibernate.Version logVersion
INFO: HHH000412: Hibernate ORM core version 5.6.14.Final
Dec 02, 2026 5:05:18 PM org.hibernate.annotations.common.reflection.java.JavaReflectionManager <clinit>
INFO: HCANN000001: Hibernate Commons Annotations {5.1.2.Final}
Dec 02, 2026 5:05:18 PM org.hibernate.engine.jdbc.connections.internal.DriverManagerConnectionProviderImpl configure
WARN: HHH10001002: Using Hibernate built-in connection pool (not for production use!)
Dec 02, 2026 5:05:18 PM org.hibernate.engine.jdbc.connections.internal.DriverManagerConnectionProviderImpl buildCreator
INFO: HHH10001005: using driver [org.postgresql.Driver] at URL [jdbc:postgresql://localhost:5432/boardgames]
Dec 02, 2026 5:05:18 PM org.hibernate.engine.jdbc.connections.internal.DriverManagerConnectionProviderImpl buildCreator
INFO: HHH10001001: Connection properties: {password=****, user=boardgames_app}
Dec 02, 2026 5:05:18 PM org.hibernate.engine.jdbc.connections.internal.DriverManagerConnectionProviderImpl buildCreator
INFO: HHH10001003: Autocommit mode: false
Dec 02, 2026 5:05:18 PM org.hibernate.engine.jdbc.connections.internal.DriverManagerConnectionProviderImpl$PooledConnections <init>
INFO: HHH000115: Hibernate connection pool size: 20 (min=1)
Dec 02, 2026 5:05:18 PM org.hibernate.dialect.Dialect <init>
INFO: HHH000400: Using dialect: org.hibernate.dialect.PostgreSQL10Dialect
Hibernate: 
    
    alter table if exists booking 
       drop constraint if exists booking_visitor_id_fkey
Dec 02, 2026 5:05:20 PM org.hibernate.resource.transaction.backend.jdbc.internal.DdlTransactionIsolatorNonJtaImpl getIsolatedConnection
INFO: HHH10001501: Connection obtained from JdbcConnectionAccess [org.hibernate.engine.jdbc.env.internal.JdbcEnvironmentInitiator$ConnectionProviderJdbcConnectionAccess@8e8ad44] for (non-JTA) DDL execution was not in auto-commit mode; the Connection 'local transaction' will be committed and the Connection will be set into auto-commit mode.
Hibernate: 
    
    alter table if exists booking_game 
       drop constraint if exists booking_game_booking_number_fkey
Hibernate: 
    
    alter table if exists booking_game 
       drop constraint if exists booking_game_game_id_fkey
Hibernate: 
    
    alter table if exists game 
       drop constraint if exists game_publisher_id_fkey
Hibernate: 
    
    alter table if exists game_mechanic 
       drop constraint if exists game_mechanic_game_id_fkey
Hibernate: 
    
    alter table if exists game_mechanic 
       drop constraint if exists game_mechanic_mechanic_id_fkey
Hibernate: 
    
    drop table if exists booking cascade
Hibernate: 
    
    drop table if exists booking_game cascade
Hibernate: 
    
    drop table if exists game cascade
Hibernate: 
    
    drop table if exists game_mechanic cascade
Hibernate: 
    
    drop table if exists mechanic cascade
Hibernate: 
    
    drop table if exists publisher cascade
Hibernate: 
    
    drop table if exists visitor cascade
Hibernate: 
    
    create table booking (
       booking_number int4 not null,
        session_date date not null,
        visitor_id int4 not null,
        primary key (booking_number)
    )
Dec 02, 2026 5:05:20 PM org.hibernate.resource.transaction.backend.jdbc.internal.DdlTransactionIsolatorNonJtaImpl getIsolatedConnection
INFO: HHH10001501: Connection obtained from JdbcConnectionAccess [org.hibernate.engine.jdbc.env.internal.JdbcEnvironmentInitiator$ConnectionProviderJdbcConnectionAccess@74eedbd3] for (non-JTA) DDL execution was not in auto-commit mode; the Connection 'local transaction' will be committed and the Connection will be set into auto-commit mode.
Hibernate: 
    
    create table booking_game (
       booking_number int4 not null,
        game_id int4 not null,
        players_count int4 not null,
        primary key (booking_number, game_id),
        check (players_count > 0)
    )
Hibernate: 
    
    create table game (
       game_id int4 not null,
        min_age int4 not null,
        title varchar(100) not null,
        publisher_id int4 not null,
        primary key (game_id),
        check (min_age >= 0)
    )
Hibernate: 
    
    create table game_mechanic (
       game_id int4 not null,
        mechanic_id int4 not null,
        primary key (game_id, mechanic_id)
    )
Hibernate: 
    
    create table mechanic (
       mechanic_id int4 not null,
        mechanic_name varchar(100) not null,
        primary key (mechanic_id)
    )
Hibernate: 
    
    create table publisher (
       publisher_id int4 not null,
        city varchar(100) not null,
        publisher_name varchar(100) not null,
        primary key (publisher_id)
    )
Hibernate: 
    
    create table visitor (
       visitor_id int4 not null,
        full_name varchar(100) not null,
        primary key (visitor_id)
    )
Hibernate: 
    
    alter table if exists game 
       add constraint game_title_key unique (title)
Hibernate: 
    
    alter table if exists mechanic 
       add constraint mechanic_mechanic_name_key unique (mechanic_name)
Hibernate: 
    
    alter table if exists publisher 
       add constraint publisher_publisher_name_key unique (publisher_name)
Hibernate: 
    
    alter table if exists visitor 
       add constraint visitor_full_name_key unique (full_name)
Hibernate: 
    
    alter table if exists booking 
       add constraint booking_visitor_id_fkey 
       foreign key (visitor_id) 
       references visitor
Hibernate: 
    
    alter table if exists booking_game 
       add constraint booking_game_booking_number_fkey 
       foreign key (booking_number) 
       references booking
Hibernate: 
    
    alter table if exists booking_game 
       add constraint booking_game_game_id_fkey 
       foreign key (game_id) 
       references game
Hibernate: 
    
    alter table if exists game 
       add constraint game_publisher_id_fkey 
       foreign key (publisher_id) 
       references publisher
Hibernate: 
    
    alter table if exists game_mechanic 
       add constraint game_mechanic_game_id_fkey 
       foreign key (game_id) 
       references game
Hibernate: 
    
    alter table if exists game_mechanic 
       add constraint game_mechanic_mechanic_id_fkey 
       foreign key (mechanic_id) 
       references mechanic
Hibernate: 
    insert 
    into
        publisher
        (city, publisher_name, publisher_id) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        publisher
        (city, publisher_name, publisher_id) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        visitor
        (full_name, visitor_id) 
    values
        (?, ?)
Hibernate: 
    insert 
    into
        visitor
        (full_name, visitor_id) 
    values
        (?, ?)
Hibernate: 
    insert 
    into
        visitor
        (full_name, visitor_id) 
    values
        (?, ?)
Hibernate: 
    insert 
    into
        mechanic
        (mechanic_name, mechanic_id) 
    values
        (?, ?)
Hibernate: 
    insert 
    into
        mechanic
        (mechanic_name, mechanic_id) 
    values
        (?, ?)
Hibernate: 
    insert 
    into
        mechanic
        (mechanic_name, mechanic_id) 
    values
        (?, ?)
Hibernate: 
    insert 
    into
        mechanic
        (mechanic_name, mechanic_id) 
    values
        (?, ?)
Hibernate: 
    insert 
    into
        mechanic
        (mechanic_name, mechanic_id) 
    values
        (?, ?)
Hibernate: 
    insert 
    into
        mechanic
        (mechanic_name, mechanic_id) 
    values
        (?, ?)
Hibernate: 
    insert 
    into
        mechanic
        (mechanic_name, mechanic_id) 
    values
        (?, ?)
Hibernate: 
    insert 
    into
        mechanic
        (mechanic_name, mechanic_id) 
    values
        (?, ?)
Hibernate: 
    insert 
    into
        game
        (min_age, publisher_id, title, game_id) 
    values
        (?, ?, ?, ?)
Hibernate: 
    insert 
    into
        game
        (min_age, publisher_id, title, game_id) 
    values
        (?, ?, ?, ?)
Hibernate: 
    insert 
    into
        game
        (min_age, publisher_id, title, game_id) 
    values
        (?, ?, ?, ?)
Hibernate: 
    insert 
    into
        game
        (min_age, publisher_id, title, game_id) 
    values
        (?, ?, ?, ?)
Hibernate: 
    insert 
    into
        game_mechanic
        (game_id, mechanic_id) 
    values
        (?, ?)
Hibernate: 
    insert 
    into
        game_mechanic
        (game_id, mechanic_id) 
    values
        (?, ?)
Hibernate: 
    insert 
    into
        game_mechanic
        (game_id, mechanic_id) 
    values
        (?, ?)
Hibernate: 
    insert 
    into
        game_mechanic
        (game_id, mechanic_id) 
    values
        (?, ?)
Hibernate: 
    insert 
    into
        game_mechanic
        (game_id, mechanic_id) 
    values
        (?, ?)
Hibernate: 
    insert 
    into
        game_mechanic
        (game_id, mechanic_id) 
    values
        (?, ?)
Hibernate: 
    insert 
    into
        game_mechanic
        (game_id, mechanic_id) 
    values
        (?, ?)
Hibernate: 
    insert 
    into
        game_mechanic
        (game_id, mechanic_id) 
    values
        (?, ?)
Hibernate: 
    insert 
    into
        booking
        (session_date, visitor_id, booking_number) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        booking
        (session_date, visitor_id, booking_number) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        booking
        (session_date, visitor_id, booking_number) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        booking
        (session_date, visitor_id, booking_number) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        booking
        (session_date, visitor_id, booking_number) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        booking_game
        (players_count, booking_number, game_id) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        booking_game
        (players_count, booking_number, game_id) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        booking_game
        (players_count, booking_number, game_id) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        booking_game
        (players_count, booking_number, game_id) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        booking_game
        (players_count, booking_number, game_id) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        booking_game
        (players_count, booking_number, game_id) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        booking_game
        (players_count, booking_number, game_id) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        booking_game
        (players_count, booking_number, game_id) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        booking_game
        (players_count, booking_number, game_id) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        booking_game
        (players_count, booking_number, game_id) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        booking_game
        (players_count, booking_number, game_id) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        booking_game
        (players_count, booking_number, game_id) 
    values
        (?, ?, ?)
Дані успішно збережено!
Hibernate: 
    select
        booking1_.booking_number as col_0_0_,
        booking1_.session_date as col_1_0_,
        visitor2_.full_name as col_2_0_,
        game3_.title as col_3_0_,
        game3_.min_age as col_4_0_,
        publisher4_.publisher_name as col_5_0_,
        publisher4_.city as col_6_0_,
        bookinggam0_.players_count as col_7_0_,
        mechanic6_.mechanic_name as col_8_0_ 
    from
        booking_game bookinggam0_ 
    inner join
        booking booking1_ 
            on bookinggam0_.booking_number=booking1_.booking_number 
    inner join
        visitor visitor2_ 
            on booking1_.visitor_id=visitor2_.visitor_id 
    inner join
        game game3_ 
            on bookinggam0_.game_id=game3_.game_id 
    inner join
        publisher publisher4_ 
            on game3_.publisher_id=publisher4_.publisher_id 
    inner join
        game_mechanic gamemechan5_ 
            on game3_.game_id=gamemechan5_.game_id 
    inner join
        mechanic mechanic6_ 
            on gamemechan5_.mechanic_id=mechanic6_.mechanic_id 
    order by
        booking1_.booking_number,
        game3_.title,
        mechanic6_.mechanic_id
Номер бронювання: 501
Дата сеансу: 02.09.2026
Відвідувач: Дарина Коваль
Гра: Каркассон
Вік від, років: 7
Видавець: Міська гра
Місто видавця: Львів
Гравців: 4
Механіка гри: Викладання плиток
--------------------------------------------------
Номер бронювання: 501
Дата сеансу: 02.09.2026
Відвідувач: Дарина Коваль
Гра: Каркассон
Вік від, років: 7
Видавець: Міська гра
Місто видавця: Львів
Гравців: 4
Механіка гри: Контроль території
--------------------------------------------------
Номер бронювання: 501
Дата сеансу: 02.09.2026
Відвідувач: Дарина Коваль
Гра: Кодові імена
Вік від, років: 10
Видавець: Дім настільних ігор
Місто видавця: Київ
Гравців: 6
Механіка гри: Асоціації
--------------------------------------------------
Номер бронювання: 501
Дата сеансу: 02.09.2026
Відвідувач: Дарина Коваль
Гра: Кодові імена
Вік від, років: 10
Видавець: Дім настільних ігор
Місто видавця: Київ
Гравців: 6
Механіка гри: Командна гра
--------------------------------------------------
Номер бронювання: 501
Дата сеансу: 02.09.2026
Відвідувач: Дарина Коваль
Гра: Острів скарбів
Вік від, років: 8
Видавець: Дім настільних ігор
Місто видавця: Київ
Гравців: 3
Механіка гри: Дедукція
--------------------------------------------------
Номер бронювання: 501
Дата сеансу: 02.09.2026
Відвідувач: Дарина Коваль
Гра: Острів скарбів
Вік від, років: 8
Видавець: Дім настільних ігор
Місто видавця: Київ
Гравців: 3
Механіка гри: Пошук скарбів
--------------------------------------------------
Номер бронювання: 502
Дата сеансу: 03.09.2026
Відвідувач: Остап Левченко
Гра: Квиток на потяг
Вік від, років: 8
Видавець: Міська гра
Місто видавця: Львів
Гравців: 4
Механіка гри: Побудова маршрутів
--------------------------------------------------
Номер бронювання: 502
Дата сеансу: 03.09.2026
Відвідувач: Остап Левченко
Гра: Квиток на потяг
Вік від, років: 8
Видавець: Міська гра
Місто видавця: Львів
Гравців: 4
Механіка гри: Збирання наборів
--------------------------------------------------
Номер бронювання: 502
Дата сеансу: 03.09.2026
Відвідувач: Остап Левченко
Гра: Кодові імена
Вік від, років: 10
Видавець: Дім настільних ігор
Місто видавця: Київ
Гравців: 3
Механіка гри: Асоціації
--------------------------------------------------
Номер бронювання: 502
Дата сеансу: 03.09.2026
Відвідувач: Остап Левченко
Гра: Кодові імена
Вік від, років: 10
Видавець: Дім настільних ігор
Місто видавця: Київ
Гравців: 3
Механіка гри: Командна гра
--------------------------------------------------
Номер бронювання: 503
Дата сеансу: 05.09.2026
Відвідувач: Дарина Коваль
Гра: Каркассон
Вік від, років: 7
Видавець: Міська гра
Місто видавця: Львів
Гравців: 5
Механіка гри: Викладання плиток
--------------------------------------------------
Номер бронювання: 503
Дата сеансу: 05.09.2026
Відвідувач: Дарина Коваль
Гра: Каркассон
Вік від, років: 7
Видавець: Міська гра
Місто видавця: Львів
Гравців: 5
Механіка гри: Контроль території
--------------------------------------------------
Номер бронювання: 503
Дата сеансу: 05.09.2026
Відвідувач: Дарина Коваль
Гра: Кодові імена
Вік від, років: 10
Видавець: Дім настільних ігор
Місто видавця: Київ
Гравців: 4
Механіка гри: Асоціації
--------------------------------------------------
Номер бронювання: 503
Дата сеансу: 05.09.2026
Відвідувач: Дарина Коваль
Гра: Кодові імена
Вік від, років: 10
Видавець: Дім настільних ігор
Місто видавця: Київ
Гравців: 4
Механіка гри: Командна гра
--------------------------------------------------
Номер бронювання: 503
Дата сеансу: 05.09.2026
Відвідувач: Дарина Коваль
Гра: Острів скарбів
Вік від, років: 8
Видавець: Дім настільних ігор
Місто видавця: Київ
Гравців: 4
Механіка гри: Дедукція
--------------------------------------------------
Номер бронювання: 503
Дата сеансу: 05.09.2026
Відвідувач: Дарина Коваль
Гра: Острів скарбів
Вік від, років: 8
Видавець: Дім настільних ігор
Місто видавця: Київ
Гравців: 4
Механіка гри: Пошук скарбів
--------------------------------------------------
Номер бронювання: 504
Дата сеансу: 07.09.2026
Відвідувач: Марія Руденко
Гра: Квиток на потяг
Вік від, років: 8
Видавець: Міська гра
Місто видавця: Львів
Гравців: 6
Механіка гри: Побудова маршрутів
--------------------------------------------------
Номер бронювання: 504
Дата сеансу: 07.09.2026
Відвідувач: Марія Руденко
Гра: Квиток на потяг
Вік від, років: 8
Видавець: Міська гра
Місто видавця: Львів
Гравців: 6
Механіка гри: Збирання наборів
--------------------------------------------------
Номер бронювання: 504
Дата сеансу: 07.09.2026
Відвідувач: Марія Руденко
Гра: Острів скарбів
Вік від, років: 8
Видавець: Дім настільних ігор
Місто видавця: Київ
Гравців: 3
Механіка гри: Дедукція
--------------------------------------------------
Номер бронювання: 504
Дата сеансу: 07.09.2026
Відвідувач: Марія Руденко
Гра: Острів скарбів
Вік від, років: 8
Видавець: Дім настільних ігор
Місто видавця: Київ
Гравців: 3
Механіка гри: Пошук скарбів
--------------------------------------------------
Номер бронювання: 505
Дата сеансу: 09.09.2026
Відвідувач: Остап Левченко
Гра: Каркассон
Вік від, років: 7
Видавець: Міська гра
Місто видавця: Львів
Гравців: 4
Механіка гри: Викладання плиток
--------------------------------------------------
Номер бронювання: 505
Дата сеансу: 09.09.2026
Відвідувач: Остап Левченко
Гра: Каркассон
Вік від, років: 7
Видавець: Міська гра
Місто видавця: Львів
Гравців: 4
Механіка гри: Контроль території
--------------------------------------------------
Номер бронювання: 505
Дата сеансу: 09.09.2026
Відвідувач: Остап Левченко
Гра: Квиток на потяг
Вік від, років: 8
Видавець: Міська гра
Місто видавця: Львів
Гравців: 5
Механіка гри: Побудова маршрутів
--------------------------------------------------
Номер бронювання: 505
Дата сеансу: 09.09.2026
Відвідувач: Остап Левченко
Гра: Квиток на потяг
Вік від, років: 8
Видавець: Міська гра
Місто видавця: Львів
Гравців: 5
Механіка гри: Збирання наборів
--------------------------------------------------
Отримано рядків початкової таблиці в 1НФ: 24
Dec 02, 2026 5:05:20 PM org.hibernate.engine.jdbc.connections.internal.DriverManagerConnectionProviderImpl$PoolState stop
INFO: HHH10001008: Cleaning up connection pool [jdbc:postgresql://localhost:5432/boardgames]
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  5.204 s
[INFO] Finished at: 2026-12-02T17:05:20+01:00
[INFO] ------------------------------------------------------------------------
```
