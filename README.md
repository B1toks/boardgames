# boardgames — клієнт документно-орієнтованої бази даних MongoDB мовою Java

Практична робота №4 з дисципліни «Бази даних». Варіант: **пункт прокату настільних ігор** (програма `boardgames`).
Застосунок Spring Boot з Spring Data MongoDB і драйвером MongoDB для Java зберігає рядки таблиці
«Облік бронювання ігор та кількості гравців» як документи колекції `boardgames` бази даних `boardgames-db`.

| Файл | Призначення |
|---|---|
| `src/main/resources/bookings.csv` | задана таблиця: назви колонок англійською, усі значення в подвійних лапках |
| `src/main/resources/application.properties` | `spring.data.mongodb.uri=mongodb://localhost:27017/boardgames-db` |
| `GameBooking.java` | клас документа, `@Document(collection = "boardgames")`, поля = колонки CSV |
| `GameBookingRepository.java` | репозиторій `MongoRepository<GameBooking, String>` |
| `BoardgamesApplication.java` | головний клас Spring Boot з меню команд 1–4 |

Колонки CSV: `bookingNumber` (Номер бронювання), `sessionDate` (Дата сеансу), `visitor` (Відвідувач), `game` (Гра),
`minAge` (Вік від, років), `publisher` (Видавець), `publisherCity` (Місто видавця), `players` (Гравців), `gameMechanics` (Механіки гри).

## Кроки для виконання
1. Встановіть Java Development Kit 17 і Maven 3.9 (`MAVEN_HOME`, `%MAVEN_HOME%\bin` у `Path`).
1. Встановіть СКБД MongoDB Community Server (Complete → "Run service as Network Service user").
1. Встановіть MongoDB Compass (GUI), створіть базу даних `boardgames-db` і колекцію `boardgames`, імпортуйте `bookings.csv` (Import Data).
1. Виправте кодування консолі: `chcp 65001` і `[Console]::OutputEncoding = [System.Text.Encoding]::UTF8`.
1. Зберіть програму: `mvn clean install`.
1. Запустіть програму: `mvn exec:java -D"exec.mainClass=com.boardgames.BoardgamesApplication"` і виконайте команди 1, 2, 3, 1, 4.

## Команди програми
1. Додати бронювання ігор з CSV-файлу — читає `bookings.csv` і зберігає 12 документів (`saveAll`).
2. Подивитись бронювання ігор — виводить усі документи колекції (`findAll`).
3. Видалити бронювання ігор — видаляє всі документи колекції (`deleteAll`).
4. Вихід.

## Результати виконання програми

Програму запущено командою `mvn exec:java -D"exec.mainClass=com.boardgames.BoardgamesApplication"` і послідовно виконано команди 1, 2, 3, 1, 4
(перед запуском у колекції вже було 12 документів, імпортованих з `bookings.csv` через MongoDB Compass; ім'я комп'ютера й користувача в лозі приховано).

```
[INFO] Scanning for projects...
[INFO] Downloading from central: https://repo.maven.apache.org/maven2/org/apache/maven/plugins/maven-metadata.xml
[INFO] Downloading from central: https://repo.maven.apache.org/maven2/org/codehaus/mojo/maven-metadata.xml
[INFO] Downloaded from central: https://repo.maven.apache.org/maven2/org/apache/maven/plugins/maven-metadata.xml (10 kB at 14 kB/s)
[INFO] Downloaded from central: https://repo.maven.apache.org/maven2/org/codehaus/mojo/maven-metadata.xml (20 kB at 28 kB/s)
[INFO] Downloading from central: https://repo.maven.apache.org/maven2/org/codehaus/mojo/exec-maven-plugin/maven-metadata.xml
[INFO] Downloaded from central: https://repo.maven.apache.org/maven2/org/codehaus/mojo/exec-maven-plugin/maven-metadata.xml (1.2 kB at 27 kB/s)
[INFO] 
[INFO] ---------------------< com.boardgames:boardgames >----------------------
[INFO] Building boardgames 1.0-SNAPSHOT
[INFO]   from pom.xml
[INFO] --------------------------------[ jar ]---------------------------------
[INFO] 
[INFO] --- exec:3.8.0:java (default-cli) @ boardgames ---

  .   ____          _            __ _ _
 /\\ / ___'_ __ _ _(_)_ __  __ _ \ \ \ \
( ( )\___ | '_ | '_| | '_ \/ _` | \ \ \ \
 \\/  ___)| |_)| | | | | || (_| |  ) ) ) )
  '  |____| .__|_| |_|_| |_\__, | / / / /
 =========|_|==============|___/=/_/_/_/
 :: Spring Boot ::                (v2.5.4)

2026-12-03 09:55:54.117  INFO 92212 --- [lication.main()] com.boardgames.BoardgamesApplication     : Starting BoardgamesApplication using Java 17.0.12 on <host> with PID 92212 (C:\Projects\boardgames\target\classes started by <user> in C:\Projects\boardgames)
2026-12-03 09:55:54.120  INFO 92212 --- [lication.main()] com.boardgames.BoardgamesApplication     : No active profile set, falling back to default profiles: default
2026-12-03 09:55:54.765  INFO 92212 --- [lication.main()] .s.d.r.c.RepositoryConfigurationDelegate : Bootstrapping Spring Data MongoDB repositories in DEFAULT mode.
2026-12-03 09:55:54.852  INFO 92212 --- [lication.main()] .s.d.r.c.RepositoryConfigurationDelegate : Finished Spring Data repository scanning in 79 ms. Found 1 MongoDB repository interfaces.
2026-12-03 09:55:55.385  INFO 92212 --- [lication.main()] org.mongodb.driver.cluster               : Cluster created with settings {hosts=[localhost:27017], mode=SINGLE, requiredClusterType=UNKNOWN, serverSelectionTimeout='30000 ms'}
2026-12-03 09:55:55.495  INFO 92212 --- [localhost:27017] org.mongodb.driver.connection            : Opened connection [connectionId{localValue:2, serverValue:10}] to localhost:27017
2026-12-03 09:55:55.495  INFO 92212 --- [localhost:27017] org.mongodb.driver.connection            : Opened connection [connectionId{localValue:1, serverValue:11}] to localhost:27017
2026-12-03 09:55:55.497  INFO 92212 --- [localhost:27017] org.mongodb.driver.cluster               : Monitor thread successfully connected to server with description ServerDescription{address=localhost:27017, type=STANDALONE, state=CONNECTED, ok=true, minWireVersion=0, maxWireVersion=29, maxDocumentSize=16777216, logicalSessionTimeoutMinutes=30, roundTripTimeNanos=33775000}
2026-12-03 09:55:56.029  INFO 92212 --- [lication.main()] com.boardgames.BoardgamesApplication     : Started BoardgamesApplication in 2.584 seconds (JVM running for 15.442)
1. Додати бронювання ігор з CSV-файлу
2. Подивитись бронювання ігор
3. Видалити бронювання ігор
4. Вихід
Введіть номер команди (1-4): >>> Виконується команда 1
2026-12-03 09:55:56.182  INFO 92212 --- [lication.main()] org.mongodb.driver.connection            : Opened connection [connectionId{localValue:3, serverValue:12}] to localhost:27017
12 документів з рядками бронювання ігор завантажено з CSV.
1. Додати бронювання ігор з CSV-файлу
2. Подивитись бронювання ігор
3. Видалити бронювання ігор
4. Вихід
Введіть номер команди (1-4): >>> Виконується команда 2
Знайдено 24 документів бронювання ігор:
GameBooking { id="6b112e7667b5fbacc95afdd0"
 bookingNumber="501"
 sessionDate="02.09.2026"
 visitor="Дарина Коваль"
 game="Каркассон"
 minAge="7"
 publisher="Міська гра"
 publisherCity="Львів"
 players="4"
 gameMechanics="Викладання плиток; Контроль території"
}
GameBooking { id="6b112e7667b5fbacc95afdd1"
 bookingNumber="501"
 sessionDate="02.09.2026"
 visitor="Дарина Коваль"
 game="Кодові імена"
 minAge="10"
 publisher="Дім настільних ігор"
 publisherCity="Київ"
 players="6"
 gameMechanics="Асоціації; Командна гра"
}
GameBooking { id="6b112e7667b5fbacc95afdd2"
 bookingNumber="502"
 sessionDate="03.09.2026"
 visitor="Остап Левченко"
 game="Кодові імена"
 minAge="10"
 publisher="Дім настільних ігор"
 publisherCity="Київ"
 players="3"
 gameMechanics="Асоціації; Командна гра"
}
GameBooking { id="6b112e7667b5fbacc95afdd3"
 bookingNumber="502"
 sessionDate="03.09.2026"
 visitor="Остап Левченко"
 game="Квиток на потяг"
 minAge="8"
 publisher="Міська гра"
 publisherCity="Львів"
 players="4"
 gameMechanics="Побудова маршрутів; Збирання наборів"
}
GameBooking { id="6b112e7667b5fbacc95afdd4"
 bookingNumber="503"
 sessionDate="05.09.2026"
 visitor="Дарина Коваль"
 game="Каркассон"
 minAge="7"
 publisher="Міська гра"
 publisherCity="Львів"
 players="5"
 gameMechanics="Викладання плиток; Контроль території"
}
GameBooking { id="6b112e7667b5fbacc95afdd5"
 bookingNumber="503"
 sessionDate="05.09.2026"
 visitor="Дарина Коваль"
 game="Острів скарбів"
 minAge="8"
 publisher="Дім настільних ігор"
 publisherCity="Київ"
 players="4"
 gameMechanics="Дедукція; Пошук скарбів"
}
GameBooking { id="6b112e7667b5fbacc95afdd6"
 bookingNumber="504"
 sessionDate="07.09.2026"
 visitor="Марія Руденко"
 game="Квиток на потяг"
 minAge="8"
 publisher="Міська гра"
 publisherCity="Львів"
 players="6"
 gameMechanics="Побудова маршрутів; Збирання наборів"
}
GameBooking { id="6b112e7667b5fbacc95afdd7"
 bookingNumber="504"
 sessionDate="07.09.2026"
 visitor="Марія Руденко"
 game="Острів скарбів"
 minAge="8"
 publisher="Дім настільних ігор"
 publisherCity="Київ"
 players="3"
 gameMechanics="Дедукція; Пошук скарбів"
}
GameBooking { id="6b112e7667b5fbacc95afdd8"
 bookingNumber="505"
 sessionDate="09.09.2026"
 visitor="Остап Левченко"
 game="Каркассон"
 minAge="7"
 publisher="Міська гра"
 publisherCity="Львів"
 players="4"
 gameMechanics="Викладання плиток; Контроль території"
}
GameBooking { id="6b112e7667b5fbacc95afdd9"
 bookingNumber="505"
 sessionDate="09.09.2026"
 visitor="Остап Левченко"
 game="Квиток на потяг"
 minAge="8"
 publisher="Міська гра"
 publisherCity="Львів"
 players="5"
 gameMechanics="Побудова маршрутів; Збирання наборів"
}
GameBooking { id="6b112e7667b5fbacc95afdda"
 bookingNumber="501"
 sessionDate="02.09.2026"
 visitor="Дарина Коваль"
 game="Острів скарбів"
 minAge="8"
 publisher="Дім настільних ігор"
 publisherCity="Київ"
 players="3"
 gameMechanics="Дедукція; Пошук скарбів"
}
GameBooking { id="6b112e7667b5fbacc95afddb"
 bookingNumber="503"
 sessionDate="05.09.2026"
 visitor="Дарина Коваль"
 game="Кодові імена"
 minAge="10"
 publisher="Дім настільних ігор"
 publisherCity="Київ"
 players="4"
 gameMechanics="Асоціації; Командна гра"
}
GameBooking { id="6b112e9c3c7c7a337f256a2a"
 bookingNumber="501"
 sessionDate="02.09.2026"
 visitor="Дарина Коваль"
 game="Каркассон"
 minAge="7"
 publisher="Міська гра"
 publisherCity="Львів"
 players="4"
 gameMechanics="Викладання плиток; Контроль території"
}
GameBooking { id="6b112e9c3c7c7a337f256a2b"
 bookingNumber="501"
 sessionDate="02.09.2026"
 visitor="Дарина Коваль"
 game="Кодові імена"
 minAge="10"
 publisher="Дім настільних ігор"
 publisherCity="Київ"
 players="6"
 gameMechanics="Асоціації; Командна гра"
}
GameBooking { id="6b112e9c3c7c7a337f256a2c"
 bookingNumber="502"
 sessionDate="03.09.2026"
 visitor="Остап Левченко"
 game="Кодові імена"
 minAge="10"
 publisher="Дім настільних ігор"
 publisherCity="Київ"
 players="3"
 gameMechanics="Асоціації; Командна гра"
}
GameBooking { id="6b112e9c3c7c7a337f256a2d"
 bookingNumber="502"
 sessionDate="03.09.2026"
 visitor="Остап Левченко"
 game="Квиток на потяг"
 minAge="8"
 publisher="Міська гра"
 publisherCity="Львів"
 players="4"
 gameMechanics="Побудова маршрутів; Збирання наборів"
}
GameBooking { id="6b112e9c3c7c7a337f256a2e"
 bookingNumber="503"
 sessionDate="05.09.2026"
 visitor="Дарина Коваль"
 game="Каркассон"
 minAge="7"
 publisher="Міська гра"
 publisherCity="Львів"
 players="5"
 gameMechanics="Викладання плиток; Контроль території"
}
GameBooking { id="6b112e9c3c7c7a337f256a2f"
 bookingNumber="503"
 sessionDate="05.09.2026"
 visitor="Дарина Коваль"
 game="Острів скарбів"
 minAge="8"
 publisher="Дім настільних ігор"
 publisherCity="Київ"
 players="4"
 gameMechanics="Дедукція; Пошук скарбів"
}
GameBooking { id="6b112e9c3c7c7a337f256a30"
 bookingNumber="504"
 sessionDate="07.09.2026"
 visitor="Марія Руденко"
 game="Квиток на потяг"
 minAge="8"
 publisher="Міська гра"
 publisherCity="Львів"
 players="6"
 gameMechanics="Побудова маршрутів; Збирання наборів"
}
GameBooking { id="6b112e9c3c7c7a337f256a31"
 bookingNumber="504"
 sessionDate="07.09.2026"
 visitor="Марія Руденко"
 game="Острів скарбів"
 minAge="8"
 publisher="Дім настільних ігор"
 publisherCity="Київ"
 players="3"
 gameMechanics="Дедукція; Пошук скарбів"
}
GameBooking { id="6b112e9c3c7c7a337f256a32"
 bookingNumber="505"
 sessionDate="09.09.2026"
 visitor="Остап Левченко"
 game="Каркассон"
 minAge="7"
 publisher="Міська гра"
 publisherCity="Львів"
 players="4"
 gameMechanics="Викладання плиток; Контроль території"
}
GameBooking { id="6b112e9c3c7c7a337f256a33"
 bookingNumber="505"
 sessionDate="09.09.2026"
 visitor="Остап Левченко"
 game="Квиток на потяг"
 minAge="8"
 publisher="Міська гра"
 publisherCity="Львів"
 players="5"
 gameMechanics="Побудова маршрутів; Збирання наборів"
}
GameBooking { id="6b112e9c3c7c7a337f256a34"
 bookingNumber="501"
 sessionDate="02.09.2026"
 visitor="Дарина Коваль"
 game="Острів скарбів"
 minAge="8"
 publisher="Дім настільних ігор"
 publisherCity="Київ"
 players="3"
 gameMechanics="Дедукція; Пошук скарбів"
}
GameBooking { id="6b112e9c3c7c7a337f256a35"
 bookingNumber="503"
 sessionDate="05.09.2026"
 visitor="Дарина Коваль"
 game="Кодові імена"
 minAge="10"
 publisher="Дім настільних ігор"
 publisherCity="Київ"
 players="4"
 gameMechanics="Асоціації; Командна гра"
}
1. Додати бронювання ігор з CSV-файлу
2. Подивитись бронювання ігор
3. Видалити бронювання ігор
4. Вихід
Введіть номер команди (1-4): >>> Виконується команда 3
Бронювання ігор видалено.
1. Додати бронювання ігор з CSV-файлу
2. Подивитись бронювання ігор
3. Видалити бронювання ігор
4. Вихід
Введіть номер команди (1-4): >>> Виконується команда 1
12 документів з рядками бронювання ігор завантажено з CSV.
1. Додати бронювання ігор з CSV-файлу
2. Подивитись бронювання ігор
3. Видалити бронювання ігор
4. Вихід
Введіть номер команди (1-4): >>> Виконується команда 4
2026-12-03 09:55:56.357  INFO 92212 --- [ionShutdownHook] org.mongodb.driver.connection            : Closed connection [connectionId{localValue:3, serverValue:12}] to localhost:27017 because the pool has been closed.
```
